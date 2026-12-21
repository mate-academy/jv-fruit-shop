package core.basesyntax.service.impl;

import core.basesyntax.model.FruitTransactional;
import core.basesyntax.model.FruitTransactional.Operation;
import core.basesyntax.service.ShopService;
import core.basesyntax.strategy.OperationHandler;
import java.util.List;
import java.util.Map;

public class ShopServiceImpl implements ShopService {
    private final Map<Operation, OperationHandler> handlers;

    public ShopServiceImpl(Map<Operation, OperationHandler> handlers) {
        if (handlers == null) {
            throw new RuntimeException("Handlers map can't be null");
        }
        this.handlers = handlers;
    }

    @Override
    public void process(List<FruitTransactional> transactional) {
        if (transactional == null) {
            throw new RuntimeException("Transaction list can't be null");
        }
        transactional.forEach(t -> {
            if (t == null) {
                throw new RuntimeException("Transaction can't be null");
            }
            if (t.getQuantity() < 0) {
                throw new RuntimeException("Quantity can't be negative");
            }
            if (t.getOperation() == null) {
                throw new RuntimeException("Operation can't be null");
            }
            OperationHandler handler = handlers.get(t.getOperation());
            if (handler == null) {
                throw new RuntimeException(
                        "Handler not found for operation: " + t.getOperation());
            }
            handler.handle(t);
        });
    }
}
