class Solution {
    public boolean isHappy(int n) {
        int slow = n;
        int fast = n;

        do {
            slow = sumOfSquaresOfDigits(slow);
            fast = sumOfSquaresOfDigits(sumOfSquaresOfDigits(fast));
        } while (slow != 1 && slow != fast);

        return slow == 1;
    }

    private int sumOfSquaresOfDigits(int n) {
        int sum = 0;

        while (n > 0) {
            sum += ((n % 10) * (n % 10));
            n = n / 10;
        }

        return sum;
    }
}
