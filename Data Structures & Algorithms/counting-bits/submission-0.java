class Solution {
    public int[] countBits(int n) {
        int[] countBits = new int[n + 1];
        for (int index = 0; index < countBits.length; index++) {
            countBits[index] = countSetBits(index);
        }
        return countBits;
    }

    private int countSetBits(int n) {
        int count = 0;
        while (n > 0) {
            count = count + (n & 1);
            n = n >> 1;
        }
        return count;
    }
}
