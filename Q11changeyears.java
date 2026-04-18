import java.util.*;

public class Q11changeyears {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int days = sc.nextInt();

        int years = days / 365;
        int weeks = (days % 365) / 7;
        int rem = (days % 365) % 7;

        System.out.println(years + " years " + weeks + " weeks " + rem + " days");
        sc.close();
    }
}