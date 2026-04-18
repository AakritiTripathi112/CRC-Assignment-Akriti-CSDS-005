import java.util.*;

public class Q51CheckSymMatrix {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] a = new int[n][n];

        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                a[i][j] = sc.nextInt();

        boolean sym = true;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(a[i][j] != a[j][i]){
                    sym = false;
                    break;
                }
            }
        }

        System.out.println(sym ? "Symmetric" : "Not Symmetric");
        sc.close();
    }
}