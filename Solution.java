class Solution
{
    public static String longestCommonPrefix(String[] strs) 
    {
        if(strs.length == 0)
        {
            return "";
        }  
        
        String first = strs[0];

        for(int i = 0 ; i < first.length() ; i++)
        {
            for(int row = 1 ; row < strs.length ; row++)
            {
                if(i >= strs[row].length() || strs[row].charAt(i) != first.charAt(i))
                {
                    return first.substring(0,i);
                }
            }
        }

        return first;
    }

    public static void main(String[] args) 
    {
        String [] str = {"track" , "train" , "trace"};
        
        String sol = longestCommonPrefix(str);

        System.out.println(sol);
    }
}