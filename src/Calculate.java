import java.util.Scanner;

public class Calculate {

    public static void main(String[] args) {

        String hello = ("Привет, я калькулятор! Давай что-нибудь посчитаем? \nИспользуй арабские (1,2,3...) или римские (I,V,X...) целые числа от 1 (I)  до 10 (X)");
        String again = ("Введи уравнение");
        String error = ("Ошибка! Используй целые числа от 1 до 10");
        // прописать чтобы на вводе число было не больше 10

        System.out.println(hello);
        Scanner console = new Scanner(System.in);
        String klava = console.nextLine();

        NumOperator ext = NumOperator.parse(klava);
        String result = ext.calculProc();
        System.out.println(result);

        }
    }
