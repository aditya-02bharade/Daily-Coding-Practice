
import java.util.*;

class ReverseString {

    public void strreverse(List<Character> s) {

        int i = 0;
        int j = s.size() - 1;

        while (i < j) {

            char temp = s.get(i);

            s.set(i, s.get(j));
            s.set(j, temp);

            i++;
            j--;
        }
    }

    public static void main(String[] args) {

        List<Character> str = new ArrayList<>(
            Arrays.asList('h', 'e', 'l', 'l', 'o')
        );

        ReverseString obj = new ReverseString();

        obj.strreverse(str);

        System.out.println(str);
    }
}
