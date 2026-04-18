import java.util.*;

public class Q55CopyWithoutStrcpy {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = "";

        for(char c : s1.toCharArray())
            s2 += c;

        System.out.println(s2);
        sc.close();

    }
}