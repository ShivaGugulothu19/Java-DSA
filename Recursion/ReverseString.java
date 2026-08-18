public class ReverseString {

    public static String reverse(String str) {
        if (str.length() <= 1) {
            return str;
        }

        return reverse(str.substring(1)) + str.charAt(0);
    }

    public static void main(String[] args) {
        String str = "Java";

        System.out.println("Original: " + str);
        System.out.println("Reversed: " + reverse(str));
    }
}