/**

Question 43: Write a program in java to find a subarray with given sum from the given array?
Asked In Practice assignment

Input:
Array = [3, 4, -7, 1, 3, 3, 1, -4]
Target Sum = 7

Output:
Subarrays = [3,4], [3,4,-7,1,3,3], [1,3,3], [3,3,1]

Explanation:
Check all contiguous subarrays and calculate their sums to identify those equal to the target value.

**/

public class Q43
{
   public static void main(String[] x)
   {
      int a[] = {3,4,-7,1,3,3,1,-4};
      int target = 7;
      
      for(int i=0 ; i<a.length ; i++)
      {
         int sum = 0;
         
         for(int j=i ; j<a.length ; j++)
         {
            sum = sum + a[j];
            
            if(sum == target)
            {
            
               System.out.print("[ ");
               
               for(int k=i ; k<=j ; k++)
               {
                  System.out.print(a[k] + " ");
               }
               
               System.out.println("]");
            }
         }
      }
   }
}
