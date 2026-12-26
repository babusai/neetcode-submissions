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

        int rem;
        while (n > 0) {
            rem = n % 10;
            sum += (rem * rem);
            n = n / 10;
        }

        return sum;
    }
}
