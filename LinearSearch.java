import java.util.*;
class LinearSearch
{
    public static int searching(int [] nums , int target )
    {
        for(int i = 0 ; i < nums.length ; i++)
        {
            if(nums[i] == target)
            {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args)
    {
        Scanner sc  = new Scanner(System.in);

        System.out.println("Eneter a Targeted Element: ");

        int target = sc.nextInt();

        int [] arr = {45,78,79,46,23,42,74};

        int result = searching(arr , target);
        
        System.out.println("Element Found at : "+ result + " position");

        
    }
}