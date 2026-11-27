import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static int readData() throws IOException {

        Scanner keyboard = new Scanner(System.in);
        int radius = 0;

        while (true) {
            try {
                System.out.print("원의 반지름을 입력 : ");
                radius = keyboard.nextInt();

                if (radius > 0)
                    break;
                else {
                    System.err.print("ERROR : 양수를 입력하세요.");
                    System.in.read();
                }

            } catch (InputMismatchException e) {
                keyboard.nextLine();
                System.err.print("ERROR : 숫자가 아니야 ");
                System.in.read();
            }
        }

        return radius;
    }

    public static double circleArea(int r) {
        double area;

        area = Math.PI * r * r;

        return area;
    }

    // Method Overloading (중복 정의)
    public static void display(String title, int value) {
        System.out.printf("%s : %,d cm\n", title, value);
    }

    public static void display(String title, double value) {
        System.out.printf("%s : %,.2f \u33a0\n", title, value);
    }

    public static void main(String[] args) throws IOException {

        int radius;
        double area;

        radius = readData();

        area = circleArea(radius);

        display("원의 반지름", radius);
        display("원의 면적", area);
    }
}