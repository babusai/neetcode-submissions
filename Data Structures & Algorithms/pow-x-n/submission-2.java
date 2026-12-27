class Solution {
    public double myPow(double x, int n) {
        int exponent = n;
        
        if(n == Integer.MIN_VALUE) {
            exponent = Integer.MAX_VALUE;
        }else if (n < 0) {
            exponent = -n;
        }

        double pow = 1;
        double current = x;

        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                pow = pow * current;
            }
            exponent >>= 1;
            current = current * current;
        }

        if(n == Integer.MIN_VALUE) {
            pow = pow * x;
        }

        return n > 0 ? pow : 1 / pow;
    }
}
