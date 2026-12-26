class Solution {
    public int hammingWeight(int n) {
        int numberOf1Bits = 0;
        while(n > 0) {
            if((n & 1) == 1) {
                numberOf1Bits++;
            }
            n >>= 1;
        }
        return numberOf1Bits;        
    }
}
