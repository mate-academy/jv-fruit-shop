package core.basesyntax;

import core.basesyntax.converter.DataConverter;
import core.basesyntax.converter.DataConverterImpl;
import core.basesyntax.model.FruitTransactional;
import core.basesyntax.model.FruitTransactional.Operation;
import core.basesyntax.service.ShopService;
import core.basesyntax.service.ShopServiceImpl;
import core.basesyntax.service.files.Reading;
import core.basesyntax.service.files.Writing;
import core.basesyntax.service.files.impl.FileReaderImpl;
import core.basesyntax.service.files.impl.FileWriterImpl;
import core.basesyntax.service.handler.BalanceOperation;
import core.basesyntax.service.handler.OperationHandler;
import core.basesyntax.service.handler.PurchaseOperation;
import core.basesyntax.service.handler.ReturnOperation;
import core.basesyntax.service.handler.SupplyOperation;
import core.basesyntax.storage.Storage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Feel free to remove this class and create your own.
 */
public class HelloWorld {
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
        String resultData = dataConverter.convertToString(Storage.FRUITS);

        Writing writing = new FileWriterImpl();
        writing.write("src/main/resources/output.csv", resultData);
    }
}
