package Array;
//Given an array arr[] of size n, find the element that appears more than
//  ⌊n/2⌋ times. If no such element exists, return -1.
// Moore's Voting Algorithm 
public class MajorityElement {
    static int majorityElement(int arr[]){
        int n = arr.length;
        int count =0;
        int candidate = -1;

        for(int num: arr){
            if(count==0){
                candidate=num;
                count=1;
            }
            else if(num == candidate){
                count++;
            }
            else{
                count--;
            }
        }

        count=0;
        for(int num: arr){
            if(num==candidate){
                count++;
            }
        }
        if(count > n/2){
            return candidate;
        }
        else {
            return -1;
        }

    }
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 1, 3, 5, 1, 3, 3};
        System.out.println(majorityElement(arr));
    }
    
}
