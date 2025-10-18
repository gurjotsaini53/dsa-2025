package stacks.questions;


import java.util.Stack;

public class validParenthesis {

    public static boolean checkValidParenthesis(String s) {

        if (s.isEmpty() || s.trim().isEmpty())
            return true;


        Stack<Character> stack = new Stack<>();
        for (Character c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }
            else if (c == ')' || c == ']' || c == '}')  {

                if  (stack.isEmpty())
                    return false;


                if (stack.peek() == '(' && c.equals(')')) {
                    stack.pop();
                }
                else if (stack.peek() == '[' && c.equals(']')) {
                    stack.pop();
                }
                else if (stack.peek() == '{' && c.equals('}')) {
                    stack.pop();
                }
                else {
                    return false;
                }
            }
        }

        return stack.isEmpty();

    }

//    public static boolean checkValidParenthesis(String s) {
//
//        if (s.isEmpty() || s.trim().isEmpty())
//            return true;
//
//
//        Stack<Character> stack = new Stack<>();
//        for (Character c : s.toCharArray()) {
//            if (c == '(' || c == '[' || c == '{') {
//                stack.push(c);
//            } else if (c == ')' || c == ']' || c == '}') {
//
//                if (stack.isEmpty())
//                    return false;
//
//                char pop = stack.pop();
//
//                if (c.equals(')') && pop != '(' || c.equals(']') && pop != '[' ||
//                        c.equals('}') && pop != '{')
//                    return false;
//
//            }
//        }
//
//        return stack.isEmpty();
//
//
//    }

    public static void main(String[] args) {
        Object[][] testCases = {
                {"", true},
                {"()", true},
                {"(())", true},
                {"((((()))))", true},
                {"(()())()", true},
                {"(()", false},
                {"())", false},
                {")(", false},
                {"((())(()))", true},
                {"((())(())))", false},
                {"((((((((((((())))))))))))", false},
                {"(((((((((((())))))))))))))", false},
                {"((a+b)*(c-d))", true},
                {"((a+b)*(c-d)", false},
                {"(()((())()))", true},
                {"((())(()(()())))", true},
                {"( ( ) )", true}, // Spaces
                {"   ", true}, // Only spaces (no brackets)
                {"(()))(()", false},
                {"(((((())))))(", false},
        };

        int passed = 0;
        int failed = 0;

        System.out.println("🧪 Running Parenthesis Validation Tests...\n");

        for (Object[] test : testCases) {
            String input = (String) test[0];
            boolean expected = (boolean) test[1];
            boolean result = checkValidParenthesis(input);

            if (result == expected) {
                System.out.printf("✅ PASSED: %-25s Expected: %-5s Got: %-5s%n", "\"" + input + "\"", expected, result);
                passed++;
            } else {
                System.out.printf("❌ FAILED: %-25s Expected: %-5s Got: %-5s%n", "\"" + input + "\"", expected, result);
                failed++;
            }
        }

        System.out.println("\n📊 TEST SUMMARY");
        System.out.println("✅ Passed: " + passed);
        System.out.println("❌ Failed: " + failed);
        System.out.println("📈 Total : " + (passed + failed));
    }
}
