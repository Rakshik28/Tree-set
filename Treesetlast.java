import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class Treesetlast {
    public static void main(String[] args) {
        Set<Integer> set = new TreeSet<>(Arrays.asList(30, 10, 20));
        int last = ((TreeSet<Integer>) set).last();
        System.out.println(last);
    }
}
