import java.util.*;

class Solution {

    // Returns the most frequent element in the array.
    public int mostFrequentElement(int[] arr) {

        // If the array is empty, there is no answer.
        if (arr.length == 0) {
            return -1;
        }

        // Sort the array so that duplicate values become adjacent.
        Arrays.sort(arr);

        int answer = arr[0];
        int maxFrequency = 0;
        int start = 0;

        // Process one group of equal elements at a time.
        while (start < arr.length) {
            int end = start;

            // Extend the current group while the values remain the same.
            while (end < arr.length &&
                   arr[end] == arr[start]) {
                end++;
            }

            // Calculate the size of the current group.
            int currentFrequency = end - start;
            int currentValue = arr[start];

            /*
                Update the answer if the current
                element has a higher frequency
                or wins the tie-break.
            */
            if (currentFrequency > maxFrequency ||
                (currentFrequency == maxFrequency && currentValue < answer)) {
                maxFrequency = currentFrequency;
                answer = currentValue;
            }

            // Move to the beginning of the next group.
            start = end;
        }

        return answer;
    }
}

public class Highestfreqelement {

    // Driver Code starts
    public static void main(String[] args) {
        int[] arr = {4, 1, 4, 2, 1};

        Solution solution = new Solution();

        // Call the function to find the most frequent element.
        int answer = solution.mostFrequentElement(arr);

        System.out.println(answer);
    }
}