import java.util.*;

public class Q59CheckStringPalindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        String rev = "";

        for(int i=str.length()-1;i>=0;i--)
            rev += str.charAt(i);

        System.out.println(str.equals(rev) ? "Palindrome" : "Not");
        sc.close();
    }
}