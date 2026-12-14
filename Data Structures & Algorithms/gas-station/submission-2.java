class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalTank = 0; 
        int currGas = 0; 
        int start = 0; 

        for( int i = 0; i < gas.length; i++){

            int netGas = gas[i] - cost[i]; 
            totalTank += netGas; 
            currGas += netGas; 

            if(currGas < 0)
            {
                start = i + 1; 
                currGas = 0; 
            }

        }
        return totalTank < 0 ? -1 : start; 
    }
}
