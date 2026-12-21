package core.basesyntax;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransactional;
import core.basesyntax.model.FruitTransactional.Operation;
import core.basesyntax.service.DataConverter;
import core.basesyntax.service.Reading;
import core.basesyntax.service.ShopService;
import core.basesyntax.service.Writing;
import core.basesyntax.service.impl.DataConverterImpl;
import core.basesyntax.service.impl.FileReaderImpl;
import core.basesyntax.service.impl.FileWriterImpl;
import core.basesyntax.service.impl.ShopServiceImpl;
import core.basesyntax.strategy.BalanceOperation;
import core.basesyntax.strategy.OperationHandler;
import core.basesyntax.strategy.PurchaseOperation;
import core.basesyntax.strategy.ReturnOperation;
import core.basesyntax.strategy.SupplyOperation;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Feel free to remove this class and create your own.
 */
public class Main {
    // HINT: In the `public static void main(String[] args)` it is better to create instances of
    // your classes,
    // and call their methods, but do not write any business logic in the `main` method!
    public static void main(String[] args) {
        Reading reading = new FileReaderImpl();
        List<String> dataString = reading.read("src/main/resources/input.csv");

        Map<Operation, OperationHandler> handlers = new HashMap<>();
        handlers.put(Operation.BALANCE, new BalanceOperation());
        handlers.put(Operation.SUPPLY, new SupplyOperation());
        handlers.put(Operation.PURCHASE, new PurchaseOperation());
        handlers.put(Operation.RETURN, new ReturnOperation());

        DataConverter dataConverter = new DataConverterImpl();
        List<FruitTransactional> transactional = dataConverter.convertToTransaction(dataString);

        ShopService shopService = new ShopServiceImpl(handlers);
        shopService.process(transactional);
        String resultData = dataConverter.convertToString(Storage.getFruits());

        Writing writing = new FileWriterImpl();
        writing.write("src/main/resources/output.csv", resultData);
    }
}
