import java.util.Stack;

class Solution {
    public String decodeString(String s) {

        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        String curr = "";
        int num = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // If character is a digit
            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }

            // If opening bracket '['
            else if (ch == '[') {
                countStack.push(num);
                stringStack.push(curr);

                num = 0;
                curr = "";
            }

            // If closing bracket ']'
            else if (ch == ']') {
                int k = countStack.pop();
                String prev = stringStack.pop();

                String temp = "";

                // Repeat current string k times
                for (int j = 0; j < k; j++) {
                    temp += curr;
                }

                curr = prev + temp;
            }

            // If lowercase letter
            else {
                curr += ch;
            }
        }

        return curr;
    }
}