class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        HashSet<String> set = new HashSet<>();
        set.add("+");
        set.add("C");
        set.add("D");

        for (int i = 0; i < operations.length; i++) {
            if(!set.contains(operations[i])) {
                Integer val = Integer.valueOf(operations[i]);
                stack.push(val);
            } else {
                if (operations[i].equals("+")) {
                    Integer a = stack.pop();
                    Integer b = stack.pop();
                    Integer result = a + b;
                    stack.push(b);
                    stack.push(a);
                    stack.push(result);
                } else if(operations[i].equals("C")) {
                    stack.pop();
                } else {
                    int result = 2 * stack.peek();
                    stack.push(result);
                }
            }

        }

        int result = 0;
        while(!stack.isEmpty()) {
            result += stack.pop();
        }

        return result;
    }
}