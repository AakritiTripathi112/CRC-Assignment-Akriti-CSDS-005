

public class Q76StackusingArr {
    public static void main(String[] args){
        int[] stack = new int[5];
        int top=-1;

        top++; stack[top]=10;
        top++; stack[top]=20;

        System.out.println(stack[top--]);
    }
}