import java.util.*;

public class Q70Rev_Rec {

    static void rev(String str){
        if(str.length()==0) return;
        rev(str.substring(1));
        System.out.print(str.charAt(0));
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        rev(s);
        sc.close();
    }
}