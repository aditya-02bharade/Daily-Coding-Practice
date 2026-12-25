public class LargestElement 
{
    public static int large(int [] nums)
    {
        int max = nums[0];

        for(int i = 0 ; i<nums.length ; i++)
        {
            if(nums[i] > max)
            {
                max = nums[i];
            }
        }

        return max;
    }
    
    public static void main(String[] args) {
        int[] nums = {5, 2, 9, 1};

        System.out.println("Largest Element in Given Array : "+ large(nums));

        int [] negative = {-4, -1, -9, -2};

        System.out.println("Largest Element in Negative Array : "+ large(negative));
    }
}
