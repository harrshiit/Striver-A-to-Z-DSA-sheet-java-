public class LeftRotateArrayKplaces {
    
    public static  void brut(int arr[] , int k ){
        // Time Complexity: O(n * k) → for each of k rotations, we shift n elements.
       // Space Complexity: O(1) → in-place rotation.
        int n = arr.length;
        k=k%n;// handle the case if k is greater than the length of array like if n = nK we got same srray after rotation 
       for( int i=0 ; i<k;i++){
        // loop to shift each elements of array up to k times 
        int last= arr[n-1];// store last element we need last elemnt of all elemt shift one place from starting 
        for ( int j = n-1 ; j<0 ;j--){
            //we tried to shift from second last to last and so on shift towrds right 
            arr[j]=arr[j-1];// start shift  one place to right  up to 0 th index 
           }
           arr[0]=last; // after shift put the storelast elemet to first place 
           // same did for all number of loops 
       }
    }

    public  static void average( int[] arr , int k ){
        // time compelexity O(2n)= O(n)
        // space complexicity for using extra space for temp  O(n)
        int n = arr.length;
        int [] temp = new int[n];
        for( int i =0 ; i<n;i++){
            temp[(i+k)%n]= arr[i];
            // here in left rotate shift and store the elements in new array by kth place from startong 
            // %n is for handle if i+k out of bound it start storing it from first index of temp 
        }
       // now tamp has shifted elements copy back it to original array 
        for ( int i =0 ; i<n ; i++){
            arr[i]=temp[i];
        }
    }

    public static void optimal( int [] arr , int k ){
        int n = arr.length;
        k=k%n;
        reverse( arr ,0 , n-1);// first  reverse full array
        reverse( arr,0 ,k-1 ); // then reverse the first  k elements from starting
        reverse( arr, k, n-1); // then reverse the remaining elements  
    }
    public static  void reverse ( int[] arr , int start ,int end ){
        // Time Complexity: O(2n)= O(n) → each element is reversed at most twice.
        // Space Complexity: O(1) → in-place reversal, no extra space.
        while( start < end){
            int temp= arr[start];
            arr[start]= arr[end];
            arr[end]= temp;
            start++;
            end--;
        }
    }
}
