class Solution {
    public boolean isHappy(int n) {
        Set<Integer> visited = new HashSet<>();

        while (n != 1) {
            if (visited.contains(n))
                return false; // cycle detected

            visited.add(n);

            // cal square of each digits
            int sum = 0;

            while (n > 0) {
                int digit = n % 10; // get the last digit
                sum += digit * digit;
                n = n / 10; // remove the last digit
            }

            n = sum; 
        }

        return true;
    }
}
