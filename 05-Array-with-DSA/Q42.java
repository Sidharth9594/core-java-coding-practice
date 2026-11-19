/**

Question 42: Write a program in java to to print next greater elements in a given unsorted array. Elements for which no greater element exist, consider next greater element as -1.
Asked In Practice assignment

Input:
Array = [5, 3, 10, 9, 6, 13]

Output:
Next Greater Elements = [10, 10, 13, 13, 13, -1]

Explanation:
For each element search the right side of the array and find the first element greater than it; if none exists return -1.


**/

public class Q42
{
   public static void main(String[] x)
   {
      int a[] = {5,3,10,9,6,13};
      int b[] = new int[a.length];
      
      for(int i=0 ; i<a.length ; i++)
      {
         b[i] = -1;
         for(int j=i+1; j<a.length ; j++)
         {
            if(a[i] < a[j])
            {
               b[i] = a[j];
               break;
            }
         }
      }
      System.out.print("Next Greater Element: ");
      for(int i=0 ; i<b.length ; i++)
      {
         System.out.print(b[i] + " ");
      }
   }
}
