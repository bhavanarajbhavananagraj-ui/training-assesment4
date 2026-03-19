package Assignement4;

    import java.util.Stack;

    public class BalancedParentheses {
        public static void main(String[] args) {
            String str = "((()))";
            Stack<Character> s = new Stack<>();
            boolean balanced = true;

            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);

                if (ch == '(') {
                    s.push(ch);
                } else if (ch == ')') {
                    if (s.isEmpty()) {
                        balanced = false;
                        break;
                    }
                    s.pop();
                }
            }

            if (!s.isEmpty()) balanced = false;

            if (balanced)
                System.out.println("Balanced");
            else
                System.out.println("Not Balanced");
        }
    }

