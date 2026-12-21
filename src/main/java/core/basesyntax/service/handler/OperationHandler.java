package core.basesyntax.service.handler;

import core.basesyntax.model.FruitTransactional;

public interface OperationHandler {
    void handle(FruitTransactional transactional);
}
