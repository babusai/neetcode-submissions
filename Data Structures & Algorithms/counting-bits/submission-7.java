class Solution {
    public int[] countBits(int n) {
        // int[] countBits = new int[n + 1];
        // for (int index = 0; index < countBits.length; index++) {
        //     countBits[index] = countSetBits(index);
        // }
        // return countBits;

        int[] countBits = new int[n + 1];
        for (int index = 1; index < countBits.length; index++) {
            // if((index & 1) == 1) {
                // countBits[index] = countBits[index - 1] + 1;
            // } else {
                countBits[index] = countBits[index - 1] - ((((index - 1) & 1) * (int)(Math.log(index^(index-1))/Math.log(2))) - 1);
            // }
             
        }
        return countBits;        
    }

    // private int countSetBits(int n) {
    //     int count = 0;
    //     while (n > 0) {
    //         count += (n & 1);
    //         n >>= 1;
    //     }
    //     return count;
    // }
}
