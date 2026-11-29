class Solution {

    List<String> possibilities = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        generateParenthesis(2 * n, "", 0,0);
//        return new ArrayList<>(possibilities);
        return possibilities;
    }

    private void generateParenthesis(int n, String current, int open, int close) {

        if(n == 0) {
//            if(!possibilities.contains(current)) {
            if(open == close) {
                possibilities.add(current);
            }
//            }
            return;
        }

        if(close > open) {
            return;
        }

        if( ((current.length() + n) / 2) - 1 == n && open == ((current.length() + n) / 2) + 1) {
            return;
        }

        generateParenthesis(n - 1, current + "(", open + 1, close);
        generateParenthesis(n - 1, current + ")", open, close + 1);

    }


}
