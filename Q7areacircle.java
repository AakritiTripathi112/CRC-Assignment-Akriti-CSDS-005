import java.util.*;

public class Q7areacircle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double r = sc.nextDouble();

        double area = Math.PI * r * r;
        double circ = 2 * Math.PI * r;

        System.out.println(area + " " + circ);
        sc.close();
    }
}