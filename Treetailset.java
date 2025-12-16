import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class Treetailset {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));
        int x = 25;
        Integer next = set.higher(x);
        Set<Integer> result = set.tailSet(next);
        System.out.println(result);
    }
}
