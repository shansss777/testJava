public class Palindrom
{
    public static final int p1 = 21255321;
    public static final int p2 = 123321;
    public static final int p3 = 32123;

    static void main() {
        System.out.println(isPalendrom(p1));
        System.out.println(isPalendrom(p2));
        System.out.println(isPalendrom(p3));

        printResult(isPalendrom(p1));
        printResult(isPalendrom(p2));
        printResult(isPalendrom(p3));
    }


    public static boolean isMinus(int number) {
        if (number < 0) return true;
        else return false;
    }

    public static boolean isPalendrom(int x) {
        //проверяем это полиндром?
        if (isMinus(x)) return false;
        String someString = String.valueOf(x);
        int len = 0;
        boolean result = false;
        if (someString.length() % 2 == 0) {
            len = someString.length()/2;
            if (!(someString.charAt(len) == someString.charAt(len - 1))) return false;
        } else {
            len = someString.length()/2;
        }
        int i = (someString.length() % 2 == 0) ? len - 2 : len - 1;
        for (int j = len + 1 ; j < someString.length(); j++, i--) {
            if (!(someString.charAt(i) == someString.charAt(j))) return false;
            else result = true;
        }

        return result;
    }

    public static void printResult(boolean o) {
        if (o) System.out.println("Это палиндром");
        else if (!o) System.out.println("Это не палиндром");
    }
}
