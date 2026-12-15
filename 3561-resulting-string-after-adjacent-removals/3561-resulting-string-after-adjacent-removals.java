class Solution {

    public String resultingString(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (!stack.isEmpty() && isConsecutive(stack.peek(), c)) {
                stack.pop(); // Remove the consecutive pair
            } else {
                stack.push(c); // Keep the current character
            }
        }

        // Build the final string in original left-to-right order
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.removeLast());
        }

        return result.toString();
    }

    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}