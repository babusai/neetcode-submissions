class Solution {
    public int climbStairs(int n) {
        // f(n) = f(n - 1) + f(n - 2);

        int n1 = 1;
        int n2 = 0;

        int numberOfWays = 0;
        
        while(n > 0) {
            numberOfWays = n1 + n2;
            n2 = n1;
            n1 = numberOfWays;
            n--;
        }

        return numberOfWays;
    }
}
