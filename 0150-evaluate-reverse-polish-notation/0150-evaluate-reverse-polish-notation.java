class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for(String token:tokens){
            if(!"+-*/".contains(token)){
                stack.push(Integer.parseInt(token));
            }else{
                int number2 = stack.pop();
                int number1 = stack.pop();

                if(token.equals("+")){
                    stack.push(number1+number2);
                }else if(token.equals("-")){
                    stack.push(number1-number2);
                }else if(token.equals("/")){
                    stack.push(number1/number2);
                }else{
                    stack.push(number1*number2);
                }
            }
        }

        return stack.pop();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna