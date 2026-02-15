import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DuplucareCharInString {
    @Test
    public void duplicateChar() {
        /*
        Этот метод также пытается найти длину самой длинной подстроки без повторяющихся символов,
        но он делает это с логической ошибкой, которая не позволит ему найти правильный ответ во многих случаях.
         */
        String someString = "pepwkaw";
        char[] chars = someString.toCharArray();
        String subString = "";
        List<Integer> lengthMass = new ArrayList<>();
        for (char c : chars) {
            if (!subString.contains(String.valueOf(c))) {
                subString += c;
            } else {
                lengthMass.add(subString.length());
                subString = "" + c;
            }
        }
        lengthMass.add(subString.length());
        System.out.println(lengthMass.toString());
        System.out.println(Collections.max(lengthMass));
    }

    @Test
    public void anotherduplicateChar() {
        //Этот метод ищет длину самой длинной подстроки, которая не содержит повторяющихся символов.
        String someString = "abcabcbb";
        char currentChar;
        String subString = "";
        int maxLenghth = 0;


        for (int right = 0; right < someString.length(); right++) {
            currentChar = someString.charAt(right);
            if (!subString.contains(String.valueOf(currentChar))) {
                subString += currentChar;
                maxLenghth = Math.max(subString.length(), maxLenghth);
            } else {
                subString = subString.substring(1);
                right--;
            }
        }
        System.out.println(maxLenghth);
    }
}
