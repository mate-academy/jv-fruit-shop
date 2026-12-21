package core.basesyntax.strategy;

import core.basesyntax.db.Storage;
import core.basesyntax.model.FruitTransactional;

public class PurchaseOperation implements OperationHandler {

    @Override
    public void handle(FruitTransactional transactional) {
        validate(transactional);
        int currentQuantity = Storage.getQuantity(transactional.getFruit())
                - transactional.getQuantity();
        Storage.setQuantity(transactional.getFruit(), currentQuantity);
    }
}
