package Array;

import java.util.Scanner;
// 12345   d=2
public class RotArr_Clock_Right {
    static void rotateRightArr(int arr[], int d){
        int n = arr.length;
        d=d%n;
        // reverse entire array
        reverse(arr, 0, n-1); // 54321
        //reverse first d elements
        reverse(arr, 0, d-1); // 45321
        // reverse reaming n-d elements
        reverse(arr, d, n-1); //    45123
    }
     static void reverse(int arr[],int left,int right){
        while(left < right){
            int t = arr[left];
            arr[left]= arr[right];
            arr[right]=t;
            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array = ");
        int size = sc.nextInt();
        int arr [] = new int [size];
        System.out.println("Enter elements : ");
        for( int i=0; i < size; i++)
        {
              arr[i] = sc.nextInt();
        }
        System.out.println("Enter d =");
        int d = sc.nextInt();
        rotateRightArr(arr, d);
        System.out.println("Rotating = ");
        for(int i =0;i < arr.length;i++){
            System.out.println(arr[i]+ " ");
        }
    }
    
}
