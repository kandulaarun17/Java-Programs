package strings;

public class ReplaceFirstLast {

    public static void main(String[] args) {
        String s = "Automation";
        char first = s.charAt(0);
        char last = s.charAt(s.length() - 1);
        String res = last + s.substring(1, s.length() - 1) + first;
        System.out.println(res);
    }
}