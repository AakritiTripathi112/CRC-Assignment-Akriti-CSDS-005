import java.util.*;

public class Q24Armstrong {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int temp = n, sum = 0;

        while(n > 0){
            int d = n % 10;
            sum += d*d*d;
            n /= 10;
        }

        System.out.println(sum == temp ? "Armstrong" : "Not");
        sc.close();
    }
}