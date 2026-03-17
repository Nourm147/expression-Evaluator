
public class STBuilder3 {

    public SyntaxTree3 build(String expression) {
        String[] tokens = expression.split(" ");
        return new SyntaxTree3(parseExpression(tokens, 0, tokens.length - 1));
    }

    private ASTNode3 parseExpression(String[] tokens, int start, int end) {
        if (start == end) {
            return new NumberNode3(Integer.parseInt(tokens[start]));
        }

        int lastOpIndex = -1;
        int lowestPriority = 3;

        // get last lowest priority operator to be the root of sub tree
        for (int i = end; i >= start; i--) {
            int priority = getPriority(tokens[i].charAt(0));
            if (priority < lowestPriority && priority != -1) {
                lowestPriority = priority;
                lastOpIndex = i;
            }
        }

        if (lastOpIndex != -1) {
            ASTNode3 left = parseExpression(tokens, start, lastOpIndex - 1);
            ASTNode3 right = parseExpression(tokens, lastOpIndex + 1, end);
            return new OperationNode3(left, right, tokens[lastOpIndex].charAt(0));
        }

        return new NumberNode3(Integer.parseInt(tokens[start]));
    }

    private int getPriority(char op) {
        return switch (op) {
            case '+', '-' ->
                1;
            case '*', '/' ->
                2;
            default ->
                -1;
        };
    }

}
