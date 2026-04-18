import java.util.*;

public class Q23CheckPalindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int temp = n, rev = 0;

        while(n > 0){
            rev = rev*10 + n%10;
            n /= 10;
        }

        System.out.println(temp == rev ? "Palindrome" : "Not");
        sc.close();
    }
}