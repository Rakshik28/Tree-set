import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Settolist {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>(Arrays.asList(10, 20, 30));
        List<Integer> list = new ArrayList<>(set);
        System.out.println(list);
    }
}
