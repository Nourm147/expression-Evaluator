
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner;
        scanner = new Scanner(System.in);

        String expression = scanner.nextLine();
        SyntaxTree3 tree = new STBuilder3().build(expression);

        String prefixExpression = new PrefixBuilder().build(tree.getRoot());
        System.out.println(prefixExpression);

        System.out.println(new PrefixEvaluation().evaluate(prefixExpression));
        scanner.close();
    }
}
