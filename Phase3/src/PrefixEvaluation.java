
public class PrefixEvaluation {

    public int evaluate(String prefixExpression) {
        return evaluatePrefix(prefixExpression, new int[]{0});
    }

    // use int[] to pass it by reference
    private int evaluatePrefix(String prefixExpression, int[] index) {
        skipSpaces(prefixExpression, index);
        char token = prefixExpression.charAt(index[0]);

        if (token == '(') {
            index[0]++; // skip '('
            skipSpaces(prefixExpression, index);

            char op = prefixExpression.charAt(index[0]);
            index[0]++; // skip operation

            int left = evaluatePrefix(prefixExpression, index);
            int right = evaluatePrefix(prefixExpression, index);

            skipSpaces(prefixExpression, index);
            index[0]++; // skip ')'

            return doOperation(left, right, op);
        } else {
            int number = 0;
            while (Character.isDigit(token)) {
                number = number * 10 + (token - '0');
                index[0]++;
                token = prefixExpression.charAt(index[0]);
            }
            return number;
        }
    }

    private void skipSpaces(String prefixExpression, int[] index) {
        while (prefixExpression.charAt(index[0]) == ' ') {
            index[0]++;
        }
    }

    private int doOperation(int left, int right, char operation) {
        return switch (operation) {
            case '+' ->
                left + right;
            case '-' ->
                left - right;
            case '*' ->
                left * right;
            case '/' ->
                left / right;
            default ->
                throw new IllegalStateException("Unexpected value: " + operation);
        };
    }
}
