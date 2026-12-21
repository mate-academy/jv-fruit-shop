package core.basesyntax.converter;

import core.basesyntax.model.FruitTransactional;
import java.util.List;
import java.util.Map;

public interface DataConverter {
    List<FruitTransactional> convertToTransaction(List<String> data);

    String convertToString(Map<String, Integer> data);
}
