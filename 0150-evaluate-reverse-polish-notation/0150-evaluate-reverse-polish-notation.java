class Solution {
    public int calculate(int a, char op, int b) {

        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> a / b;
            default -> throw new IllegalArgumentException("Invalid operator: " + op);
        };
    }

    public boolean isOperator(String ch) {
        return ch.equals("+") || ch.equals("-") || ch.equals("*") || ch.equals("/");
    }

    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(String token : tokens) {
            System.out.println("is operator : " + token + " : "  + isOperator(token));
            if(!isOperator(token)) {
                int num = Integer.parseInt(token);
                st.push(num);
            } else {
                int num2 = st.pop();
                int num1 = st.pop();
                st.push(calculate(num1, token.charAt(0), num2));
            }
        }

        return st.pop();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna