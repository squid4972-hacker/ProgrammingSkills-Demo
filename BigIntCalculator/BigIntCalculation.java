import java.util.Stack;

public class BigIntCalculation {
	
    public String evaluateExpression(String expression) {
        String[] parts = expression.trim().split(" ");
        if (parts.length != 3) {
            return "Invalid format";
        }
        String first = parts[0];
        String operator = parts[1];
        String second = parts[2];
        
        if (operator.equals("+")) {
            return add(first, second);
        }
        else if (operator.equals("-")) {
            if (compare(first, second) < 0) {
                return "-" + subtract(second, first);
            } else {
                return subtract(first, second);
            }
        }
        else {
            return "Invalid operator";
        }
    }
    
    private String add(String first, String second) {
        Stack<Integer> bigBoy = new Stack<>();
        Stack<Integer> bigBoy2 = new Stack<>();
        Stack<Integer> answer = new Stack<>();

        for (int i = 0; i < first.length(); i++) {
            bigBoy.push(Character.getNumericValue(first.charAt(i)));
        }
        for (int i = 0; i < second.length(); i++) {
            bigBoy2.push(Character.getNumericValue(second.charAt(i)));
        }

        int carry = 0;
        while (!bigBoy.isEmpty() || !bigBoy2.isEmpty() || carry != 0) {
            int digit1 = 0;
            int digit2 = 0;
            if (!bigBoy.isEmpty()) {
                digit1 = bigBoy.pop();
            }
            if (!bigBoy2.isEmpty()) {
                digit2 = bigBoy2.pop();
            }

            int sum = digit1 + digit2 + carry;
            answer.push(sum % 10);
            carry = sum / 10;
        }

        return stackToString(answer);
    }

    private String subtract(String first, String second) {
        Stack<Integer> bigBoy = new Stack<>();
        Stack<Integer> bigBoy2 = new Stack<>();
        Stack<Integer> answer = new Stack<>();

        for (int i =0; i < first.length(); ++i) {
        	bigBoy.push(Character.getNumericValue(first.charAt(i)));
        }
        for (int i = 0; i < second.length(); ++i) {
        	bigBoy2.push(Character.getNumericValue(second.charAt(i)));
        }
        int borrow = 0;

        while (!bigBoy.isEmpty()) {
            int digit1 = bigBoy.pop();
            int digit2 = 0;

            if (!bigBoy2.isEmpty()) digit2 = bigBoy2.pop();

            int diff = digit1 - digit2 - borrow;

            if (diff < 0) {
                diff = diff + 10;
                borrow = 1;
            } else {
                borrow = 0;
            }

            answer.push(diff);
        }

        return stackToString(answer);
    }
    
    private int compare(String a, String b) {

        if (a.length() != b.length()) {
            return a.length() - b.length(); 
        }

        return a.compareTo(b);
    }

    private String stackToString(Stack<Integer> answer) {
        while (answer.size() > 1 && answer.peek() == 0) {
            answer.pop();
        }

        String result = "";
        while (!answer.isEmpty()) {
            result += answer.pop();
        }
        return result;
    }
}
