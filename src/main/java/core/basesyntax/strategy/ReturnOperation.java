package core.basesyntax.strategy;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransactional;

public class ReturnOperation implements OperationHandler {

    @Override
    public void handle(FruitTransactional transactional) {
        validate(transactional);
        Storage.setQuantity(transactional.getFruit(),
                Storage.getQuantity(transactional.getFruit()) + transactional.getQuantity());
    }
}
