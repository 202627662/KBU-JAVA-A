import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);
        keyboard.useLocale(Locale.US);

        class Customer {
            String waterNo;
            String name;
            char type;
            String typeName;
            float usage;
            int charge;
            int tax;
            int pay;
            String remark;

            public Customer(String waterNo, String name, char type) {
                this.waterNo = waterNo;
                this.name = name;
                this.type = type;
            }
        }

        Customer[] customers = {
                new Customer("1111", "홍길동", '1'),
                new Customer("2222", "이대한", '2'),
                new Customer("3333", "한국민", '5'),
                new Customer("1212", "이으뜸", '3'),
                new Customer("1313", "나이쁨", '4'),
                new Customer("4444", "김도령", '4'),
                new Customer("2121", "박대령", '1'),
                new Customer("4343", "허달수", '1'),
                new Customer("6789", "장마당", '4'),
                new Customer("4545", "정성길", '3')
        };

        // 사용량 입력
        int count = 0;

        while (count < customers.length) {
            System.out.printf("%s 사용량 (12.4) : ",
                    customers[count].name);

            customers[count].usage = keyboard.nextFloat();

            if (customers[count].usage < 0) {
                System.err.println("ERROR : 사용량은 0 이상이어야 합니다.");
            } else {
                count++;
            }
        }

        // 구분명 설정
        for (int i = 0; i < customers.length; i++) {
            if (customers[i].type == '1') {
                customers[i].typeName = "가정용";
            } else if (customers[i].type == '2') {
                customers[i].typeName = "영업용";
            } else if (customers[i].type == '3') {
                customers[i].typeName = "공장용";
            } else if (customers[i].type == '4') {
                customers[i].typeName = "관공서";
            } else if (customers[i].type == '5') {
                customers[i].typeName = "군기관";
            } else {
                customers[i].typeName = "";
            }
        }

        // 사용금액 계산
        for (int i = 0; i < customers.length; i++) {

            customers[i].charge = 1200;

            int usage = (int) (customers[i].usage + 0.5f);

            switch (customers[i].type) {
                case '1':
                    customers[i].charge += usage * 40;
                    break;

                case '2':
                    customers[i].charge += usage * 55;
                    break;

                case '3':
                    customers[i].charge += usage * 78;
                    break;

                case '4':
                    customers[i].charge += usage * 35;
                    break;

                case '5':
                    customers[i].charge += usage * 20;
                    break;

                default:
                    customers[i].charge = 0;
            }
        }

        // 세금 계산
        for (int i = 0; i < customers.length; i++) {

            if (customers[i].type == '1') {
                customers[i].tax =
                        (int) (customers[i].charge * 5.0f / 100);

            } else if (customers[i].type == '2') {
                customers[i].tax =
                        (int) (customers[i].charge * 3.5f / 100);

            } else if (customers[i].type == '3') {
                customers[i].tax =
                        (int) (customers[i].charge * 2.5f / 100);

            } else if (customers[i].type == '4') {
                customers[i].tax =
                        (int) (customers[i].charge * 1.5f / 100);

            } else if (customers[i].type == '5') {
                customers[i].tax = 0;

            } else {
                customers[i].tax = -1;
            }

            customers[i].tax = customers[i].tax / 10 * 10;
        }

        // 납부액 계산
        for (int i = 0; i < customers.length; i++) {
            customers[i].pay =
                    customers[i].charge + customers[i].tax;
        }

        // 비고 설정
        for (int i = 0; i < customers.length; i++) {
            if (customers[i].type == '5') {
                customers[i].remark = "일괄징수";
            } else {
                customers[i].remark = "";
            }
        }

        // 결과 출력
        System.out.println();
        System.out.println("                         수  도  요  금");
        System.out.println("--------------------------------------------------------------------------");
        System.out.println(" 번호     이름     구분     사용량     사용금액       TAX       납부액       비고");
        System.out.println("--------------------------------------------------------------------------");

        for (int i = 0; i < customers.length; i++) {
            System.out.printf(Locale.US,
                    "%4s    %3s   %3s   %,7.1f   %,9d   %,7d   %,9d    %s\n",
                    customers[i].waterNo,
                    customers[i].name,
                    customers[i].typeName,
                    customers[i].usage,
                    customers[i].charge,
                    customers[i].tax,
                    customers[i].pay,
                    customers[i].remark);
        }

        System.out.println("--------------------------------------------------------------------------");

        keyboard.close();
    }
}