import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Solving {

    public static void main(String[] args) {
        int[] simpleMassive = {1, 2, 3, 4};
        int[] simpleMassive2 = {1, 2, 3, 4};
        int target = 5;
        System.out.println(twoSum(simpleMassive, target));
        System.out.println(Arrays.toString(addTwoNumbers(simpleMassive, simpleMassive2)));
        String someSring = "i love Java";
        String anatherString = "Me too";
        StringBuilder stringBuilder = new StringBuilder(someSring);
        stringBuilder.append(" " + anatherString);

        System.out.println(stringBuilder);

        System.out.println(Arrays.toString(toDigitsReverse("123")));
        System.out.println(Arrays.toString(toDigits("123")));
    }

    public static int[] twoSum(int[] simpleMassive, int target) {
//ищем сумм двух чисел в масиве которые равны target
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < simpleMassive.length; i++) {
            int number = target - simpleMassive[i];

            if (map.containsKey(number)) {
                return new int[] {map.get(i)};
            }
            map.put(simpleMassive[i], i);

        }
        throw new IllegalArgumentException("No two sum solution");
    }

    public static int[] addTwoNumbers(int[] nums1, int[] nums2) {
        //даны два числа наоборот в масиве, надо развернуть сложить и опять развернуть
        int sum = 0;
        for (int i = nums1.length - 1; i >= 0 ; i--) {
            sum = sum + nums1[i] + nums2[i];
        }
        String str = String.valueOf(sum);
        int[] result = new int[str.length()];

        for (int i = str.length() - 1; i >= 0; i--) {
            result[str.length() - i - 1] = str.charAt(i) - '0';
        }
        return result;
    }

    public static int[] toDigitsReverse(String sumStr) {
        //разворачивает строку
        int[] digits = new StringBuilder(sumStr).reverse().toString()
                .chars()
                .map(c -> c - '0')
                .toArray();
        return digits;
    }

    public static int[] toDigitsAnotherReverse(String sumStr) {
        int[] digits = java.util.stream.IntStream.range(0, sumStr.length())
                .map(i -> sumStr.charAt(sumStr.length() - 1 - i) - '0')
                .toArray();
        return digits;
    }

    public static int[] toDigits(String sumStr) {
        //превращает строку в массив чисел
        int[] digits = new StringBuilder(sumStr).chars().map(c -> c - '0').toArray();
        return digits;
    }
}
