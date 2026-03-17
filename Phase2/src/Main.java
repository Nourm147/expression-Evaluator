
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner;
        scanner = new Scanner(System.in);
        STBuilder2 builder = new STBuilder2();

        String expression = scanner.nextLine();
        SyntaxTree2 tree = builder.build(expression);
        tree.print();
        System.out.println("Result: " + tree.evaluate());

        scanner.close();
    }
}
