import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

class Main1 {
    static void main() {
        List<Integer> list = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);
        List<Integer> newList = new ArrayList<>();
        for (Integer el : list) {
            if (el > 0 && el % 2 == 0) newList.add(el);
        }
        newList.sort((a,b)-> a.compareTo(b));
        for (Integer el : newList) {
            System.out.println(el);;
        }
    }
}