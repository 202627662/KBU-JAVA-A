import java.util.Scanner;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        Scanner keyboard = new Scanner(System.in);

        int radius;
        double area;

        while (true) {
            System.out.print("원의 반지름을 입력 : ");
            radius = keyboard.nextInt();

            if (radius > 0)
                break;
            else {
                System.err.print("ERROR : 양수를 입력하세요.");
                System.in.read();
            }
        }

        area = Math.PI * radius * radius;

        System.out.printf("원의 반지름 : %,d cm\n", radius);
        System.out.printf("원의 면적 : %,.2f \u33a0\n", area);

        keyboard.close();
    }
}