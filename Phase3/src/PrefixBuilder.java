
public class PrefixBuilder {

    public String build(ASTNode3 node) {
        if (node == null) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        if (node instanceof OperationNode3) {
            sb.append("(");
        }
        sb.append(node.getValue());

        if (node instanceof OperationNode3 operationNode) {
            String left = build(operationNode.left);
            String right = build(operationNode.right);

            if (!left.isEmpty()) {
                sb.append(" ").append(left);
            }
            if (!right.isEmpty()) {
                sb.append(" ").append(right).append(")");
            }
        }

        return sb.toString();
    }

}
