class Solution {
    public int evalRPN(String[] tokens) {
        HashSet<String> set = new HashSet<>();
        set.add("*");
        set.add("/");
        set.add("+");
        set.add("-");

        Stack<String> stack = new Stack<>();

        for (String token : tokens) {
            if (!set.contains(token)) {
                stack.add(token);
            } else {
                String b = stack.pop();
                String a = stack.pop();
                int result = evaluate(a,b,token);
                stack.push(String.valueOf(result));
            }
        }

        return Integer.parseInt(stack.peek());
    }

    private int evaluate(String a, String b, String operation) {
        int x = Integer.parseInt(a);
        int y = Integer.parseInt(b);

        return switch (operation) {
            case "+" -> x + y;
            case "-" -> x - y;
            case "*" -> x * y;
            case "/" -> x / y;
            default -> throw new IllegalArgumentException("Unknown operator: " + operation);
        };
    }
}
