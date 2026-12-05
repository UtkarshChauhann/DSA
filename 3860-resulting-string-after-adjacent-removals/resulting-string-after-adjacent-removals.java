class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for(char ch: s.toCharArray()){
            if(st.isEmpty()) st.push(ch);
            else{
                int diff = Math.abs(st.peek() - ch);

                if(diff == 1 || diff == 25) st.pop();
                else st.push(ch);
            }
        }

        StringBuilder sb = new StringBuilder();

        for (char ch : st) {
            sb.append(ch);
        }

        return sb.toString();
    }
}