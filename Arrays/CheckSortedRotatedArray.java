import java.util.*;
 class CheckSortedRotatedArray {
    //Leetcode 1752

    public static boolean brut( int [] arr){
        //  Try all possible rotations of nums[].
   //  For each rotation, check if the array is sorted.
 // Time Complexity: O(n^2)+O(n)= O(n2)
  // Space Complexity: O(n)   (extra array for rotated copy)
         int n = arr.length;
         int [] sorted = new int[n];// created another rotated  array of same lenghth to comprae with original 
         for( int r =0 ; r<n; r++){
            // assume rotation point is at zero place  r=0 means no rotation at all 
            int  idx =0 ;
           for ( int i =r; i<n;i++){
            // now try to craete the rotaed array 
            sorted[idx]=  arr[i];// start pushing value in new array from rotated point because after taht point array is usually sorted 
              idx++;
           }
           for(int i =0 ; i<r ; i ++){
            // now trying to fill the  remaining part thoseare also in  the order of low to high order up to r index if rotated 
            sorted[idx]= arr[i];
            // now here we arrange all in sorted order 
           }  
           // now we check the all new array from asuuming the every rotated point from   0 to N is it sorted order or not 
           boolean issorted = true;
           for ( int i ; i<n-1  ; i++){
            // up to n-1 because we have  to check up to  one before last to last 
            if(sorted[i]>sorted[i+1])
             issorted = false;
             break;
           }  
           if( issorted) // if inside if condition is  true 
           return true  ;   
         }
         return false; // if not such found after checking all rotated point sorted array check 
        }


       
        public static boolean average ( int [] arr){
          // here we done our work in one nesteed loop only 
          // Time Complexity: O(n^2)
          // Space Complexity: O(n)   (for sorted copy)
          int n = arr.length;
          int [] sorted = arr.clone();
          Arrays.sort(sorted);
          // now at each rotatation point we compare with sorted element with origianl array element 
          // here for an array  of length n ,  0 to n-1 rotation is possible at after that we get same array 
          for ( int r =0 ; r<n ; r++){
            boolean issorted =  true;
            for ( int i =0 ; i<n; i++){
              if( sorted[i]!=arr[(i+r)%n]){
                issorted = false;
                break;
                // (i + r) % n gives the index in arr
                // that corresponds to the ith element in the sorted array after rotating nums by r positions.
              }
            }
            if(  issorted) return true;
           }
          return false;
        } 

        public static boolean optimal ( int [] arr){
          int n =  arr.length;
          int count= 0 ;
          // count variable to track the number of "drop points
          for( int i = 0 ; i<n; i++){
            if( arr[i]>arr[(i+1)%n]){
              // here we write i+1%n because to compare up to last element becsue for last element 
              // i+1 goes out of bound if not taking it mod with n which go to compare with 0th  index 
              // this this give one drop point if all array are sorted 
              count ++;
            }
            if(count>1) return false;
            // if count is zero means all element are similar in array 
            // if count is one either sorted or wither sorted and rotated 
            // if count = 2 then not sorted and rotated 
          }
          return true ;
        }


    }
