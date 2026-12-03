import java.util.HashMap;
import java.util.Map;
public class SumOfHighestandLowestFreq 
{
    public static int sumfreq(int [] num)
    {
        if(num.length == 0)
        {
            return -1;
        }

        Map <Integer , Integer> frequancy = new HashMap<>() ;


        for(int value : num)
        {
            if(!frequancy.containsKey(value))
            {
                frequancy.put(value ,  1);
            }

            else
            {
                frequancy.put(value , frequancy.get(value)+1) ;
            }
        }



        boolean hashighest = false;
        boolean haslowest = false;

        int highestfreq = 0;
        int lowestfreq = 0;

        for(Map.Entry<Integer , Integer> entry : frequancy.entrySet())
        {
            int currentfreq = entry.getValue();

            if(!hashighest)
            {
                highestfreq = currentfreq ;
                hashighest = true;
            }

            else if (currentfreq > highestfreq)
                {
                    if(!haslowest || highestfreq < lowestfreq)
                    {
                        lowestfreq = highestfreq;
                        haslowest = true;
                    }

                    highestfreq = currentfreq;                }
            
            else
            {
                if(!haslowest || currentfreq < lowestfreq  )

                {
                    lowestfreq = currentfreq;
                    haslowest  = true;

                }
            }
            
        }




        return lowestfreq + highestfreq ;

    }

        public static void main(String [] args)
    {
        int[] arr = {1, 1, 2, 2, 2, 3, 3, 4};

        int answer = sumfreq(arr);

        System.out.println(answer);


    }
    
}
