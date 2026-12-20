class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] prices = new int[n];

        for (int index = 0; index < n; index++) {
            prices[index] = Integer.MAX_VALUE;
        }

        prices[src] = 0;

        int[] temp = new int[n];
        for (int index = 0; index < k + 1; index++) {
            temp = Arrays.copyOf(prices, n);
            // System.out.println(Arrays.toString(temp));
            for (int[] flight : flights) {
                if (prices[flight[0]] != Integer.MAX_VALUE
                    && prices[flight[0]] + flight[2] < temp[flight[1]]) {
                    temp[flight[1]] = prices[flight[0]] + flight[2];
                }
            }
            prices = temp;
            // System.out.println(Arrays.toString(prices));
        }

        return prices[dst] != Integer.MAX_VALUE ? prices[dst] : -1;
    }
}
