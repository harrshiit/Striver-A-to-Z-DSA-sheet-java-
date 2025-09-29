import java.util.*;

public class LargestElementInArray {

    public static int  brut(int[] arr){
         // Time Complexity: O(n log n) (due to sorting)
         // Space Complexity: O(1) if in-place sort
        int n = arr.length;
        Arrays.sort(arr);
        return arr[n-1]; // print last element because largest element palce at last after sorting 
        }

        public static int  optimal  ( int[] arr){
            //here assume the first element be largest and start replacing with another largest appear while traversing the array 
            // Time Complexity: O(n) (only one scan)
            // Space Complexity: O(1)
            int max  = arr[0]; // asssumeing the fisrt element be largest 
            for ( int i =0 ; i<arr.length;  i++){
                if(arr[i]> max){
                    max=arr[i];
                }
            }
            return max ;
        }
    
}
