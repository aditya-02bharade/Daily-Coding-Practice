class CheckValidRotation
{
    public static boolean check(String s , String goal)
    {
        if(s.length() != goal.length())
        {
            return false;
        }

        String doubled = s + s;


        return doubled.contains(goal);

    }

    public static void main(String[] args)
    {
        String s = "water";
        String goal = "terwa";

        System.out.println(check(s, goal));
        
    }
}