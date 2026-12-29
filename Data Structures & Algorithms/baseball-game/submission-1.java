class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < operations.length; i++) {
            if (operations[i].equals("+")) {
                Integer a = stack.pop();
                Integer b = stack.pop();
                Integer result = a + b;
                stack.push(b);
                stack.push(a);
                stack.push(result);
            } else if (operations[i].equals("C")) {
                stack.pop();
            } else if (operations[i].equals("D")) {
                int result = 2 * stack.peek();
                stack.push(result);
            } else {
                stack.push(Integer.valueOf(operations[i]));
            }
        }

        int result = 0;
        while (!stack.isEmpty()) {
            result += stack.pop();
        }

        return result;
    }
}