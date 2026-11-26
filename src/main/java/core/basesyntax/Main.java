
package core.basesyntax;

import core.basesyntax.model.FruitTransaction;
import core.basesyntax.service.DataConverter;
import core.basesyntax.service.FileReader;
import core.basesyntax.service.FileWriter;
import core.basesyntax.service.ReportGenerator;
import core.basesyntax.service.ShopService;
import core.basesyntax.service.impl.DataConverterImpl;
import core.basesyntax.service.impl.FileReaderImpl;
import core.basesyntax.service.impl.FileWriterImpl;
import core.basesyntax.service.impl.ReportGeneratorImpl;
import core.basesyntax.service.impl.ShopServiceImpl;
import core.basesyntax.strategy.BalanceOperation;
import core.basesyntax.strategy.OperationHandler;
import core.basesyntax.strategy.OperationStrategy;
import core.basesyntax.strategy.OperationStrategyImpl;
import core.basesyntax.strategy.PurchaseOperation;
import core.basesyntax.strategy.ReturnOperation;
import core.basesyntax.strategy.SupplyOperation;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    private static final String INPUT_FILE_PATH =
            "src/main/resources/reportToRead.csv";
    private static final String OUTPUT_FILE_PATH =
            "src/main/resources/finalReport.csv";

    public static void main(String[] args) {
        final FileReader fileReader = new FileReaderImpl();
        final List<String> inputReport =
                fileReader.read(INPUT_FILE_PATH);

        final DataConverter dataConverter = new DataConverterImpl();
        final List<FruitTransaction> transactions =
                dataConverter.convertToTransaction(inputReport);

        final Map<FruitTransaction.Operation, OperationHandler> handlers =
                new HashMap<>();

        handlers.put(FruitTransaction.Operation.BALANCE,
                new BalanceOperation());
        handlers.put(FruitTransaction.Operation.PURCHASE,
                new PurchaseOperation());
        handlers.put(FruitTransaction.Operation.RETURN,
                new ReturnOperation());
        handlers.put(FruitTransaction.Operation.SUPPLY,
                new SupplyOperation());

        final OperationStrategy operationStrategy =
                new OperationStrategyImpl(handlers);

        final ShopService shopService =
                new ShopServiceImpl(operationStrategy);
        shopService.process(transactions);

        final ReportGenerator reportGenerator =
                new ReportGeneratorImpl();
        final String resultingReport = reportGenerator.getReport();

        final FileWriter fileWriter = new FileWriterImpl();
        fileWriter.write(resultingReport, OUTPUT_FILE_PATH);
    }
}
