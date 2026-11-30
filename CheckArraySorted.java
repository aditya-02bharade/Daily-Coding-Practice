class CheckArraySorted
{
    public static boolean isSorted(int [] num)
    {
        //chaking adjacent element: 
        // for(int i = 0 ; i < num.length; i++)
        // {
        //     for(int j = i+1 ; j < num.length; j++)
        //     {
        //         if(num[i] > num[j] )
        //         {
        //             return false;
        //         }
        //     }
        // }
        // return  true;
        //above code require : O(n^2) time complexity

        //optimal Solution :
        for(int i = 1 ; i < num.length ; i++ )
        {
            if(num[i] < num[i-1])
            {
                return false;
            }
        }

        return true;

        //it require : O(n) time complexity


    }

    public static void main(String[] args) 
    {
        int[] nums = {1, 2, 2, 4};
 
        
        boolean answer = isSorted(nums);
 
        System.out.println(answer);
    }
}