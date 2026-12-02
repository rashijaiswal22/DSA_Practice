package Array;

import java.util.Scanner;

public class pal {
    static boolean pall(int arr[]){
        int l=0,r=arr.length-1;
       // boolean pal = true;
        while(l <r){
            if(arr[l]!=arr[r]){
                return false;
            }
            l++;
            r--;
    }
    return true;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size = ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter elements of array =");
        for(int i=0; i <arr.length;i++){
            arr[i] = sc.nextInt();
        }
        boolean ans = pall(arr);
        System.out.println("Ans = "+ans);
    }
    
}
