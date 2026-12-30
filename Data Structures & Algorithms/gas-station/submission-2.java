class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int currentGas = 0;
        int potentialStart = 0;
        
        int remainingGas = 0;

        int current;
        for(int index = 0; index < gas.length; index++) {
            current = gas[index] - cost[index];
            currentGas += current;
            if(currentGas < 0) {
                currentGas = 0;
                potentialStart = index + 1;
            }
            remainingGas += current;
        }

        if(remainingGas < 0) {
            return -1;
        }

        return potentialStart;
    }
}
