class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack= new Stack<>();
        for(String s: tokens){
            if(s.equals("+")||s.equals("-")||s.equals("*") ||s.equals("/")){
                int a= stack.pop();
                int b= stack.pop();
                if(s.equals("+")) stack.push(a+b);
                else if(s.equals("-")) stack.push(b-a);
                else if(s.equals("*")) stack.push(a*b);
                else  stack.push(b/a);
            }
            else{
                // stack.push(Integer.parseInt(s));
                stack.push(Integer.parseInt(s));
            }
        } return stack.pop();
    }
}