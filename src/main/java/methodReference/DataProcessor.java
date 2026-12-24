package methodReference;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class DataProcessor {

    public static <T, R> List<R> process(List<T> data, Function<T, R> processor) {

        List<R> result = new ArrayList<>();

        for (T item : data) {
            result.add(processor.apply(item));
        }

        return result;
    }

}