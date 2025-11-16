package quiz_3.controllers;

import java.util.Comparator;

import quiz_3.models.CustomList;
import quiz_3.models.NegativeNumberException;

public class CustomListController {
    CustomList customList;

    public CustomListController() {
        customList = new CustomList<>();
    }

    public void addNumberToList(Number num) {
        try{
            customList.add(num);
            customList.getList().sort(Comparator.comparingDouble(Number :: doubleValue));
        } catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        }
    }

    public int getTenPercentIndex(){
        int index = (int) (customList.getList().size() * 0.1) - 1;
        return (int) customList.getList().get(index);
    }

    public CustomList getCustomList() {
        return customList;
    }
}
