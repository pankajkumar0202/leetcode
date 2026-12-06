class Solution {
    public int calPoints(String[] ops) {

        Stack<Integer>st = new Stack<>();

        for(int i = 0; i<ops.length; i++) {
            
            String s = ops[i];
            if(s.equals("C")) {
                st.pop();

            }
            else if(s.equals("D")) {
                st.push(st.peek()*2);

            }
            else if(s.equals("+")) {

               int top = st.pop();
               int second = st.peek();
               st.push(top);
               st.push(top + second);

            }
            else{
                st.push(Integer.parseInt(s));
            }
        }

        int sum = 0;
        while(!st.empty()) {
            sum += st.pop();
        }

        return sum;
        
    }
}