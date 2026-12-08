import java.lang.reflect.Array;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("enter the arry size");
        int size=sc.nextInt();
        int[] arr =new int[size];
        System.out.println("enter the array elem");
        for(int i=0; i<=size-1; i++){
            arr[i]=sc.nextInt();
        }
        int index=0;
        for(int i=0; i<=size-1; i++){
            if(arr[i]!=0){
                arr[index]=arr[i];
                index++;
            }
        }
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }
        for(int  i=0 ;i<=size-1; i++){
            System.out.print(arr[i]);
        }
    }
    
}
