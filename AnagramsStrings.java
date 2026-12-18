class AnagramsStrings
{

    public static boolean check(String s , String t)
    {
        if(s.length() != t.length())
        {
            return false;
        }

        int [] freq = new int[26];

        for(int i = 0 ; i < s.length() ; i++)
        {
            freq[s.charAt(i) - 'a']++;
        }

        for(int i = 0 ; i < t.length() ; i++)
        {
            freq[s.charAt(i) - 'a']--;
        }

        for(int count : freq)
        {
            if(count != 0 )
            {
                return false;
            }
        }

        return true;


    }
        public static void main(String[] args) 
        {
        // Driver code
        String s = "listen";
        String t = "silent";
 
        
        System.out.println(check(s, t));
    }
}