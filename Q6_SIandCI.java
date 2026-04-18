import java.util.*;

public class Q6_SIandCI {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double p = sc.nextDouble();
        double r = sc.nextDouble();
        double t = sc.nextDouble();

        double si = (p*r*t)/100;
        double ci = p*Math.pow((1+r/100),t)-p;

        System.out.println("SI: " + si);
        System.out.println("CI: " + ci);
        sc.close();
    }
}