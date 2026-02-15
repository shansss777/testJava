import java.util.Arrays;
import java.util.Comparator;

public class CommonString {
    public static final String[] someString = {"flower","flow","gflight"};


    static void main() {
        System.out.println(getCommonString(someString));
        int a = 5;
        int b = 10;
        System.out.println(a == b);

    }

    public static String getCommonString(String[] somestring) {
        //ищем общую строку в элементах
        String elem = Arrays.stream(somestring)
                .min(Comparator.comparing(String::length))
                .orElse(null);

        String resultString = "";
        for (int i = 0; i < elem.length(); i++) {
            char c = elem.charAt(i);
            resultString += c;
            for (String str : somestring) {
                if (!str.contains(resultString)) {
                    resultString = resultString.substring(0, resultString.length() - 1);
                }
            }
        }
    return resultString;
    }
}
