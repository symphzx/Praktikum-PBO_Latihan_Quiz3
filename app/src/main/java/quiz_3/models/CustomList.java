package quiz_3.models;

import java.util.ArrayList;
import java.util.List;

public class CustomList<T extends Number> {
    private List<T> list;

    public CustomList() {
        this.list = new ArrayList<>();
    }

    public List<T> getList() {
        return list;
    }

    public void add(T value) throws NegativeNumberException {
        if(value.doubleValue() < 0){
            throw new NegativeNumberException("Negative Number");
        }
        list.add(value);
    }
}
