class Solution {
    public int reverseBits(int n) {

        int sum = 0;
        int position = 31;
        while(position >= 0) {
            sum = sum + ((n & 1) * (1 << position));
            n >>= 1;
            position--;
        }

        System.out.println(sum);
        return sum;
    }
}
