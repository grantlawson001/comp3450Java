import java.util.Scanner;

public interface Hello {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("What is your name?");

        String name = scanner.nextLine();

        System.out.print("Hello, " + name + "!");

    }
}
