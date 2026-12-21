package core.basesyntax.service.handler;

import core.basesyntax.model.FruitTransactional;
import core.basesyntax.storage.Storage;

public class ReturnOperation implements OperationHandler {

    @Override
    public void handle(FruitTransactional transactional) {
        Storage.FRUITS.merge(transactional.getFruit(), transactional.getQuantity(), Integer::sum);
    }
}
