class Solution {
    public String multiply(String num1, String num2) {
        if ("0".equals(num1) || "0".equals(num2)) {
            return "0";
        }

        boolean flag = num1.length() < num2.length();

        String small = flag ? num1 : num2;
        String big = flag ? num2 : num1;

        int carry;

        StringBuilder previous = new StringBuilder();
        String zeroAppend = "";
        for (int i = small.length() - 1; i >= 0; i--) {
            carry = 0;
            int first = small.charAt(i) - '0';

            int sumCarry = 0;
            int index = previous.length() - 1 - (small.length() - 1 - i);
            for (int j = big.length() - 1; j >= 0; j--) {
                int second = big.charAt(j) - '0';
                int multiply = first * second + carry;
                carry = multiply / 10;

                if (index >= 0) {
                    int sum = sumCarry + (multiply % 10) + (previous.charAt(index) - '0');
                    previous.setCharAt(index, (char) ((sum % 10) + '0'));
                    sumCarry = sum / 10;

                } else {
                    int sum = sumCarry + (multiply % 10);
                    index = 0;
                    previous.insert(index, (char) ((sum % 10) + '0'));
                    sumCarry = sum / 10;

/*                    if (sumCarry > 0) {
                        previous.insert(0, (char) (sumCarry + '0'));
                        sumCarry = 0;
                        index = 1;
                    }*/
                }
                index--;
            }
            if (sumCarry > 0 || carry > 0) {
                int sum = sumCarry + carry;
                previous.insert(0, (char) ((sum % 10) + '0'));
                if (sum / 10 > 0) {
                    previous.insert(0, (char) ((sum / 10) + '0'));
                }
            }
            // System.out.println(previous.toString());
        }

        return previous.toString();
    }
}
