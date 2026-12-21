package core.basesyntax.service;

import core.basesyntax.model.FruitTransactional;
import core.basesyntax.model.FruitTransactional.Operation;
import core.basesyntax.service.handler.OperationHandler;
import java.util.List;
import java.util.Map;

public class ShopServiceImpl implements ShopService {
    private final Map<Operation, OperationHandler> handlers;

    public ShopServiceImpl(Map<Operation, OperationHandler> handlers) {
        this.handlers = handlers;
    }

    @Override
    public void process(List<FruitTransactional> transactional) {
        transactional.forEach(t -> handlers.get(t.getOperation()).handle(t));
    }
}
