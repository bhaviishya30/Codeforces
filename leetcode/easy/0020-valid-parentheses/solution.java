class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(st.isEmpty()){
                    return false;
                }

            if(ch=='(' || ch=='{' || ch=='['){
                st.push(ch);
            }
            else{

                char top=st.pop();
                if(ch==')' && top!='(' || ch=='}'&&top!='{' || ch==']' && top!='['){
                    return false;
                }
            }
        }
        return st.isEmpty();
        
    }
}