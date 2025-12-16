import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class Treeheadset {
    public static void main(String[] args) {
         TreeSet<Integer> set = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));
        int x = 35;
        Set<Integer> result = set.headSet(x);
        System.out.println(result);
    }
}
