import java.util.Arrays;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the arry size");
        int size=sc.nextInt();
        int[] arr =new int[size];
        for(int i=0; i<=size-1; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the id of  patient");
        int patient=sc.nextInt();
         Arrays.sort(arr);
         int low =0;
         int higt=size-1;
         int found = -1;
         while (low <= higt) {

            int mid = low + (higt- low) / 2;

            if (arr[mid] == patient) {
                found = mid;
                break;
            }
            else if (arr[mid] < patient) {
                low = mid + 1;
            }
            else {
                higt = mid - 1;
            }
        }

        if (found != -1) {
            System.out.println("Patient ID exists.");
            System.out.println("Index: " + found);
        }
        else {
            System.out.println("Patient ID does not exist.");
        }

       
    }
    
}
