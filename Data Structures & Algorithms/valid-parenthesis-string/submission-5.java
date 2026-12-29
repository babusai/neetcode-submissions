class Solution {
    public boolean checkValidString(String s) {
        Deque<Integer> open = new ArrayDeque<>();
        Deque<Integer> star = new ArrayDeque<>();

        char ch;
        for(int index = 0; index < s.length(); index++) {
            ch = s.charAt(index);
            if(ch == '(') {
                open.push(index);
            } else if(ch == '*') {
                star.push(index);
            } else if(!open.isEmpty()) {
                open.pop();
            } else if(!star.isEmpty()) {
                star.pop();
            } else {
                return false;
            }
        }

        while(!open.isEmpty() && !star.isEmpty() && open.peek() < star.peek()) {
            open.pop();
            star.pop();
        }

        return open.isEmpty();        
    }
}
