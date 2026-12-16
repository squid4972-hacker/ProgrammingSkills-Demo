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
        Stack<Integer> operand = new Stack<>();
        Stack<Integer> operand2 = new Stack<>();
        Stack<Integer> answer = new Stack<>();

        for (int i = 0; i < first.length(); i++) {
            operand.push(Character.getNumericValue(first.charAt(i)));
        }
        for (int i = 0; i < second.length(); i++) {
            operand2.push(Character.getNumericValue(second.charAt(i)));
        }

        int carry = 0;
        while (!operand.isEmpty() || !operand2.isEmpty() || carry != 0) {
            int digit1 = 0;
            int digit2 = 0;
            if (!operand.isEmpty()) {
                digit1 = operand.pop();
            }
            if (!operand2.isEmpty()) {
                digit2 = operand2.pop();
            }

            int sum = digit1 + digit2 + carry;
            answer.push(sum % 10);
            carry = sum / 10;
        }

        return stackToString(answer);
    }

    private String subtract(String first, String second) {
        Stack<Integer> operand = new Stack<>();
        Stack<Integer> operand2 = new Stack<>();
        Stack<Integer> answer = new Stack<>();

        for (int i =0; i < first.length(); ++i) {
        	operand.push(Character.getNumericValue(first.charAt(i)));
        }
        for (int i = 0; i < second.length(); ++i) {
        	operand2.push(Character.getNumericValue(second.charAt(i)));
        }
        int borrow = 0;

        while (!operand.isEmpty()) {
            int digit1 = operand.pop();
            int digit2 = 0;

            if (!operand2.isEmpty()) digit2 = operand2.pop();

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
