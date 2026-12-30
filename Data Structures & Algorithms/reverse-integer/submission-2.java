class Solution {
    public int reverse(int x) {
        if(x == Integer.MIN_VALUE){
            return 0;
        }
        int abs = Math.abs(x);

        int exponent = (int)Math.log10(abs);

        long pow = (int)Math.pow(10, exponent);

        long reverse = 0;
        while(abs != 0) {
            if((abs%10)*pow > Integer.MAX_VALUE - reverse){
                return 0;
            }
            reverse += ((abs%10)*pow);
            pow/=10;
            abs/=10;
        }

        if(x < 0) {
            reverse=-reverse;
        }

        if(reverse < Integer.MIN_VALUE || reverse > Integer.MAX_VALUE) {
            return 0;
        }

        return (int)reverse;
    }
}
