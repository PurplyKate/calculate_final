import java.util.HashMap;
import java.util.Map;

public class RomanNum {

    private static final Map<Character, Integer> romanMap = new HashMap<>();
    static {
        romanMap.put('I', 1);
        romanMap.put('V', 5);
        romanMap.put('X', 10);
        romanMap.put('L', 50);
        romanMap.put('C', 100);
    }

    public static int romanToInt(String roman) {
        int result = 0;
        int prev = 0;
        for (int i = roman.length() - 1; i >= 0; i--) {
            int val = romanMap.get(roman.charAt(i));
            if (val < prev) result -= val;
            else result += val;
            prev = val;
        }
        return result;
    }

    public static String intToRoman(int num) {
        String[] romans = {"C","XC","L","XL","X","IX","V","IV","I"};
        int[] values = {100,90,50,40,10,9,5,4,1};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                num -= values[i];
                sb.append(romans[i]);
            }
        }
        return sb.toString();
    }
}





