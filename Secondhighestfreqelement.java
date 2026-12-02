import java.util.*;
class Secondhighestfreqelement
{
    public static int secondHighestOccurringElement(int[] arr) 
    {

        if(arr.length == 0)
        {
            return -1;
        }

        Map <Integer , Integer> frequancy = new HashMap<>();
        for(int value : arr)
        {
            if(!frequancy.containsKey(value))
            {
                frequancy.put(value,1);
            }
            else
            {
                frequancy.put(value , frequancy.get(value)+1);
            }
        }

        boolean hashighest = false;
        boolean hassecond = false;

        int higestfrequancy = 0;
        int secondfrequancy = 0;

        int highestelemnt = 0;
        int secondelemnt = 0;

        for(Map.Entry<Integer, Integer> entry : frequancy.entrySet())
        {
            int currentElement = entry.getKey();
            int currentFrequancy = entry.getValue();
            
            if(!hashighest)
            {
                higestfrequancy = currentFrequancy;
                highestelemnt = currentElement;

                hashighest = true;
            }

            else if (currentFrequancy > higestfrequancy)
            {
                secondfrequancy = higestfrequancy;
                secondelemnt = highestelemnt;

                hassecond = true;

                higestfrequancy = currentFrequancy;
                highestelemnt = currentElement;
            }

            else if(currentFrequancy == higestfrequancy)
            {
                if(currentElement < highestelemnt)
                {
                    highestelemnt = currentElement;
                }
            }

            else 
            {
                if(!hassecond || currentFrequancy > secondfrequancy ||
                (currentFrequancy == secondfrequancy && currentElement < secondelemnt))
                {
                    secondfrequancy = currentFrequancy;
                    secondelemnt = currentElement;
                    hassecond = true ;
                }
            }
        }

        if(!hassecond)
        {
            return -1;
        }

        return secondelemnt;
    }

    public static void main(String [] args)
    {
        int[] arr = {1, 1, 2, 2, 2, 3, 3, 4};

        int answer = secondHighestOccurringElement(arr);

        System.out.println(answer);


    }
}