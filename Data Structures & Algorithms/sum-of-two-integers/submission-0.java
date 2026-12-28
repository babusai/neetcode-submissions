class Solution {
    public int getSum(int a, int b) {
        int ans = 0;
        int carry = 0;
        int aFlag;
        int bFlag;
        for(int i = 0; i < 32; i++) {
            int powerOf2 = 1 << i;
            aFlag = a & 1;
            bFlag = b & 1;
            if((aFlag & bFlag & carry) == 1) {
                ans = ans ^ powerOf2;
                carry = 1;
            } else if((aFlag ^ bFlag ^ carry) == 1) {
                ans = ans ^ powerOf2;
                carry = 0;
            } else if( (carry == 0 && aFlag == 1 && bFlag == 1) ||
                    (carry == 1 && ((aFlag == 1 && bFlag == 0) || ((aFlag == 0 && bFlag == 1))) )) {
                carry = 1;
            } else {
                carry = 0;
            }
            a>>=1;
            b>>=1;
        }
        return ans;
    }
}
