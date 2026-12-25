public class SecondLargestArrayEle
{
    public static int  secondLargest(int[] nums) {
        int n = nums.length;
 
        /*
         * At least two values are needed
         * to have a distinct second largest.
         */
        if (n < 2) {
            return -1;
        }
 
        int largest = nums[0];
        int secondLargest = 0;
        boolean hasSecond = false;
 
        for (int index = 1; index < n; index++) {
            int current = nums[index];
 
            if (current > largest) {
                secondLargest = largest;
                largest = current;
                hasSecond = true;
            }
            else if (current < largest) {
 
                if (!hasSecond || current > secondLargest) {
                    secondLargest = current;
                    hasSecond = true;
                }
            }
        }
 
        // No valid candidate was found.
        if (!hasSecond) {
            return -1;
        }
 
        return secondLargest;
    }

    public static void main(String[] args) {
        int[] nums = {8, 8, 5, 3, 5};

        System.out.println("Second Largest Element in an arrray : "+ secondLargest(nums));
    }
}
