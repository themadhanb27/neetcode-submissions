class Solution{
    public boolean isValid(String s){
        Stack<Character> stack= new Stack<>();
        for(char c: s.toCharArray()){
            if(c=='(' ){
                stack.push(')');
            }
            else if(c=='['){
                stack.push(']');
            }
            else if(c=='{'){
                stack.push('}');
            }
            else {
                // If it's a closing bracket, stack can't be empty and top must match
                if (stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
        }
    }return stack.isEmpty();}}
