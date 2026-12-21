package core.basesyntax.service;

import core.basesyntax.model.FruitTransactional;
import java.util.List;

public interface ShopService {
    void process(List<FruitTransactional> transactional);
}
