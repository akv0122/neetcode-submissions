class Solution {
    public int reverseBits(int n) {
        int result = 0;

        for (int i = 0; i < 32; i++) {
            int bit = n & 1; // will give us the rightmost bit

            result = result << 1; //shift result to the left

            result = result | bit; //add the extracetd bit to the result

            n = n >> 1; // move to the next bit
        }

        return result; 
    }
}
