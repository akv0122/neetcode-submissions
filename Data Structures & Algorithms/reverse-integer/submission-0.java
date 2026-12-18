class Solution {
    public int reverse(int x) {

        long result  = 0; 

        while( x != 0){

            int digit = x % 10; //extracting the last digit

            result = result * 10 + digit;  // shifting one bit left and adding digit

            x = x / 10; //removing the last digit from x

            if(result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) return 0; 


            
        }

        return (int)result; 
            
        
    }
}
