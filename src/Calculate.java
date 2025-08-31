import java.util.Scanner;

public class Calculate {

    public static void main(String[] args) {
        System.out.println("Привет, я калькулятор! Давай что-нибудь посчитаем? \\nИспользуй арабские (1,2,3...) или римские (I,V,X...) целые числа от 1 (I)  до 10 (X)");

        Scanner console = new Scanner(System.in);

        while (true) {  // повторяем только для корректного ввода
            System.out.println("Хочу посчитать:");

            String klava = console.nextLine();

            try {
                NumOperator ext = NumOperator.parse(klava);
                String result = ext.calculProc();
                System.out.println("Результат: " + result);
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
                System.out.println("Программа завершает работу.");
                break;  // завершаем программу при некорректном вводе
            }
        }

        console.close();
    }
}
