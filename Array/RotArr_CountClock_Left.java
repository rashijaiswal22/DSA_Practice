package Array;

import java.util.*;
// 1 2 3 4 5  d=2        , 1 2 3 4 5 6  d=2
public class RotArr_CountClock_Left {
    static void rotateArr(int arr[],int d){
        int n=arr.length;
        d=d%n;
        //reversing first d elemnets
        reverse(arr,0,d-1); // 2 1 3 4 5, 2 1 3 4 5 6
        //reversing remaiang n-d elements
        reverse(arr,d,n-1); //  2 1 5 4 3,  2 1 6 5 4 3   
        // reversing entire array
        reverse(arr,0,n-1); // 3 4 5 1 2, 3 4 5 6 1 2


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
        rotateArr(arr, d);
        System.out.println("Rotating = ");
        for(int i =0;i < arr.length;i++){
            System.out.println(arr[i]+ " ");
        }
    }
    
}
