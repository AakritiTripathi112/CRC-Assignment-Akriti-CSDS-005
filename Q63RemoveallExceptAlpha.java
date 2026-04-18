import java.util.*;

public class Q63RemoveallExceptAlpha {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        String res = "";

        for(char ch : str.toCharArray()){
            if(Character.isLetter(ch))
                res += ch;
        }

        System.out.println(res);
        sc.close();
    }
}