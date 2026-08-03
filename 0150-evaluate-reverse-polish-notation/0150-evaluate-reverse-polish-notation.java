class Solution {
    public int evalRPN(String[] token) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<token.length;i++){
            if (!token[i].equals("+") &&
                !token[i].equals("-") &&
                !token[i].equals("*") &&
                !token[i].equals("/")){
                st.add(Integer.parseInt(token[i]));
            }else{
                if(token[i].equals("+")){
                    int a=st.pop();
                    int b=st.pop();
                    st.add(a+b);
                }
                else if(token[i].equals("-")){
                    int a=st.pop();
                    int b=st.pop();
                    st.add(b-a);
                }
                else if(token[i].equals("*")){
                    int a=st.pop();
                    int b=st.pop();
                    st.add(a*b);
                }
                else if(token[i].equals("/")){
                    int a=st.pop();
                    int b=st.pop();
                    st.add(b/a);
                }
            }
        }
        return st.peek();
    }
}