import java.util.*;

public class Q61ConvStringLowercase {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        String lower = "";
        String upper = "";

        for(char ch : str.toCharArray()){
            if(ch >= 'A' && ch <= 'Z')
                lower += (char)(ch + 32);
            else
                lower += ch;

            if(ch >= 'a' && ch <= 'z')
                upper += (char)(ch - 32);
            else
                upper += ch;
        }

        System.out.println("Lower: " + lower);
        System.out.println("Upper: " + upper);
        sc.close();
    }
}