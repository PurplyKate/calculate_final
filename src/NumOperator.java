public class NumOperator {

    int num1;
    int num2;
    char operator;
    boolean isRoman;

    public NumOperator(int num1, int num2, char operator, boolean isRoman) {
        this.num1 = num1;
        this.num2 = num2;
        this.operator = operator;
        this.isRoman = isRoman;
    }

    public static NumOperator parse(String klava) {
        klava = klava.replace(" ", "");

        char operator;
        int operatorIndex = -1;
        int num1 = 0;
        int num2 = 0;

        if ((operatorIndex = klava.indexOf('+')) != -1) operator = '+';
        else if ((operatorIndex = klava.indexOf('-')) != -1) operator = '-';
        else if ((operatorIndex = klava.indexOf('*')) != -1) operator = '*';
        else if ((operatorIndex = klava.indexOf('/')) != -1) operator = '/';
        else {
            System.out.println("Ошибка! Проверь ввод.");
            return null;
        }

        String numberLeft = klava.substring(0, operatorIndex);
        String numberRight = klava.substring(operatorIndex + 1);

        boolean isRoman = numberLeft.matches("[IVX]+") && numberRight.matches("[IVX]+");

        try {
            if (isRoman) {
                num1 = RomanNum.romanToInt(numberLeft);
                num2 = RomanNum.romanToInt(numberRight);
            } else {
                num1 = Integer.parseInt(numberLeft);
                num2 = Integer.parseInt(numberRight);
            }
        } catch (Exception e) {
            System.out.println("Ошибка! Введено неверное число.");
            return null;
        }

        if (!isRoman && (num1 < 0 || num1 > 10 || num2 < 0 || num2 > 10)) {
            System.out.println("Ошибка! Используй числа от 1 до 10");
            return null;
        }
        if (isRoman && (num1 < 1 || num1 > 10 || num2 < 1 || num2 > 10)) {
            System.out.println("Ошибка! Используй римские числа от I до X");
            return null;
        }

        return new NumOperator(num1, num2, operator, isRoman);
    }

    public String calculProc() {
        int result = 0;
        switch (operator) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/':
                if (num2 == 0) return "Я расскажу твоей математичке, что ты балуешься :<";
                result = num1 / num2; break;
            default: return "Ошибка! Неизвестный оператор";
        }

        if (isRoman) {
            if (result <= 0) return "В римской системе нет нуля и отрицательных чисел";
            return RomanNum.intToRoman(result);
        } else {
            return String.valueOf(result);
        }
    }
}


