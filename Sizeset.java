import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Sizeset {
    public static void main(String args[]){
         Set<Integer> set = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        int size = set.size();
        System.out.println(size);
    }
}
