import java.util.HashMap;

class IsomorphicString
{
    public static boolean isIsomorphic(String s , String t)
    {
        if(s.length() != t.length())
        {
            return false;
        }

        HashMap<Character , Character> map1 = new HashMap<>();
        HashMap<Character , Character> map2 = new HashMap<>();

        for(int i = 0 ; i < s.length() ; i++)
        {
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(i);

            if(map1.containsKey(ch1))
            {
                if(map1.get(ch1) != ch2)
                {
                    return false;
                }
            }
            else
            {
                map1.put(ch1 , ch2);
            }

            if(map2.containsKey(ch2))
            {
                if(map2.get(ch2) != ch1)
                {
                    return false;
                }
            }
            else
            {
                map2.put(ch2 , ch1);
            }
        }

        return true;


    }

    public static void main(String [] args)
    {
        String s = "noon";
        String t = "peep";

        boolean rs = isIsomorphic(s, t);

        System.out.println("String is Isomorphic : "+ rs);
    }
}