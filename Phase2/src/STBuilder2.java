
public class STBuilder2 {

    public SyntaxTree2 build(String expression) {
        String[] tokens = expression.split(" ");
        return new SyntaxTree2(parseExpression(tokens, 0, tokens.length - 1));
    }

    private ASTNode2 parseExpression(String[] tokens, int start, int end) {
        if (start == end) {
            return new NumberNode2(Integer.parseInt(tokens[start]));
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
            ASTNode2 left = parseExpression(tokens, start, lastOpIndex - 1);
            ASTNode2 right = parseExpression(tokens, lastOpIndex + 1, end);
            return new OperationNode2(left, right, tokens[lastOpIndex].charAt(0));
        }

        return new NumberNode2(Integer.parseInt(tokens[start]));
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
