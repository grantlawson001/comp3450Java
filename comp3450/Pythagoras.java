package comp3450;

public class Pythagoras {
    public static void main(String[] args) {

        java.util.Scanner scanner = new java.util.Scanner(System.in);

        String firstS = scanner.next();
        double firstI = scanner.nextDouble();
        String secondS = scanner.next();
        double secondI = scanner.nextDouble();

        double a = 0;
        double b = 0;
        double c = 0;

        if ((firstS.equals("a") && secondS.equals("b")) || (firstS.equals("b") && secondS.equals("a"))) {
            if (firstS.equals("a")){
                a = firstI;
                b = secondI;
            }
            else {
                b = firstI;
                a = secondI;
            }

            c = Math.sqrt((a * a) + (b * b));
            System.out.println("c = " + c);
        }
        else if ((firstS.equals("a") && secondS.equals("c")) || (firstS.equals("c") && secondS.equals("a"))) {

            if (firstS.equals("a")){
                a = firstI;
                c = secondI;
            }
            else {
                c = firstI;
                a = secondI;
            }
            b = Math.sqrt((c * c) - (a * a));
            System.out.println("b = " + b);

        }
        else {
            if (firstS.equals("b")){
                b = firstI;
                c = secondI;
            }
            else {
                c = firstI;
                b = secondI;
            }
            a = Math.sqrt((c * c) - (b * b));
            System.out.println("a = " + a);
        }
    }

}




