class Largestoddnumber {

    public static String largestOddNumber(String s) {

        for (int i = s.length() - 1; i >= 0; i--) {

            int digit = s.charAt(i) - '0';

            if (digit % 2 != 0) {

                String ans = s.substring(0, i + 1);

                int j = 0;

                while (j < ans.length() && ans.charAt(j) == '0') {
                    j++;
                }

                return ans.substring(j);
            }
        }

        return "";
    }

    public static void main(String[] args) {

        String s = "0214638";

        String result = largestOddNumber(s);

        System.out.println("Largest Odd Number: " + result);
    }
    
}
