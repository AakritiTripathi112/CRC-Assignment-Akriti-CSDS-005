import java.util.*;

public class Q56ConcatWithoutStrcat {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        String res = s1;

        for(char c : s2.toCharArray())
            res += c;

        System.out.println(res);
        sc.close();
    }
}