class MaxConsecutiveOnes
{
    public static int findMaxConsecutiveOnes(int [] nums)
    {
        int currentcount = 0 ;
        int maxcount = 0;

        for(int n : nums)
        {
            if(n == 1)
            {
                currentcount++;

                maxcount = Math.max(currentcount , maxcount);
            }

            else
            {
                currentcount = 0;
            }
        }

        return maxcount;
    }

    public static void main(String[] args) 
    {
        int [] nums = {1,1,1,0,0,0,1,1,0};

        System.out.println("Count of consecutive one : "+ findMaxConsecutiveOnes(nums));
        
    }
}