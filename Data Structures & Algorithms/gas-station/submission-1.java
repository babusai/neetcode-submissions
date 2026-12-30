class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int currentGas = 0;
        int potentialStart = 0;
        
        int remainingGas = 0;
        for(int index = 0; index < gas.length; index++) {
            // if(potentialStart == -1) {
            //     potentialStart = index;
            // }
            currentGas = currentGas + (gas[index] - cost[index]);
            if(currentGas < 0) {
                currentGas = 0;
                potentialStart = index + 1;
            }
            remainingGas = remainingGas + (gas[index] - cost[index]);
        }

        if(remainingGas < 0) {
            return -1;
        }

        return potentialStart;
    }
}
