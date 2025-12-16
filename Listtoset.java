import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Listtoset {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("a", "b", "c", "a", "b");
        Set<String> set = new HashSet<>(list);
        System.out.println(set);
    }
}
