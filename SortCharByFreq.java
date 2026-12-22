import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SortCharByFreq

{

    public static String sortfreq(String s)
    {
        int n = s.length();

        Map<Character , Integer> freq = new HashMap<>();

        List<Character> uniquechar = new ArrayList<>();

        for(char ch : s.toCharArray())
        {
            if(!freq.containsKey(ch))
            {
                uniquechar.add(ch);
            }

            freq.put(ch , freq.getOrDefault(ch, 0)+1);
        }

        List<List<Character>> bucket = new ArrayList<>(n+1);

        for(int count = 0 ; count <= n ; count++)
        {
            bucket.add(new ArrayList<>());
        }

        for(char ch : uniquechar)
        {
            int count = freq.get(ch);

            bucket.get(count).add(ch);
        }

        StringBuilder result = new StringBuilder(n);

        for(int count = n ; count >= 1 ; count--)
        {
            for(char ch : bucket.get(count))
            {
                for (int occurance = 0 ; occurance < count ; occurance++)
                {
                    result.append(ch);
                }
            }
        }

        return result.toString();




    }
    
    public static void main(String[] args)
    
    {
          String s = "tree";

          String sort = sortfreq(s);

          System.out.println("Sorting String by Frquancy " + sort);

    }
}
