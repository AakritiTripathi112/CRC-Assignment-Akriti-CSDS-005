

public class Q66CallbyValue_CallbyRef {

    static void change(int x){
        x = 100;
    }

    static void changeArr(int[] arr){
        arr[0] = 100;
    }

    public static void main(String[] args){
        int a = 10;
        change(a);
        System.out.println(a);

        int[] arr = {10};
        changeArr(arr);
        System.out.println(arr[0]);
        
    }
}