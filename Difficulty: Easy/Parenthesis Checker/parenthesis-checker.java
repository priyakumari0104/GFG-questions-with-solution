class Solution {
    public static boolean check(char a,char b){
        if(a=='('&&b==')'){
            return true;
        }else if(a=='{'&&b=='}'){
            return true;
        }else if(a=='['&&b==']'){
            return true;
        }
        return false;
    }
    public boolean isBalanced(String s) {
        Stack<Character>st=new Stack<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(st.size()!=0){
                if(ch=='{'||ch=='['||ch=='('){
                    st.push(ch);
                }else{
                    char top=st.peek();
                    if(check(top,ch)){
                        st.pop();
                    }else{
                        return false;
                    }
                }
            }else{
                if(ch=='}'||ch==']'||ch==')'){
                    return false;
                }
                st.push(ch);
            }
        }
        if(st.size()!=0){
            return false;
        }else{
            return true;
        }
    }
}