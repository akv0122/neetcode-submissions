class Solution {
    public String multiply(String num1, String num2) {
        
        if (num1.equals("0") || num2.equals("0"))
            return "0";
        
        if( num1.equals("1")){
            return num2; 
        }

        if(num2.equals("1")){
            return num1; 
        }
        //above all are base cases

        
        
        int n = num1.length();
        int m = num2.length();

        int[] result = new int[m + n]; // max possible output length(len1 + len2)

        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                int digit1 = num1.charAt(i) - '0';
                int digit2 = num2.charAt(j) - '0';

                int product = digit1 * digit2;

                // positions in result array
                int p1 = i + j;
                int p2 = i + j + 1;

                int sum = product + result[p2]; // existing value+product

                result[p2] = sum % 10;

                result[p1] += sum / 10; // add carry to the prev position
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int digit : result) {
            if (sb.length() == 0 && digit == 0)
                continue;

            sb.append(digit);
        }

        return sb.toString();
    }
}
