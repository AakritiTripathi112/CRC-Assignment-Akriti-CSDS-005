

public class Q77QueueUsingArr {
    public static void main(String[] args){
        int[] q = new int[5];
        int front=0,rear=-1;

        rear++; q[rear]=10;
        rear++; q[rear]=20;

        System.out.println(q[front++]);
    }
}