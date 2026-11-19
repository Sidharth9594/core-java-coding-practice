/**

Question 44: Write a program in java to find out the maximum difference between any two elements such that larger element appears after the smaller number.
Asked In Practice assignment

Input:
Array = [7, 9, 5, 6, 13, 2]

Output:
Maximum Difference = 8

Explanation:
Find a pair where the smaller element appears before the larger element and the difference between them is maximum.

**/

import java.util.*;

public class Q44
{
   public static void main(String[] x)
   {
      Scanner sc = new Scanner(System.in);
      
      System.out.print("Size Of Array: ");
      int n = sc.nextInt();
      
      int a[] = new int[n];
      
      System.out.print("Array: ");
      for(int i=0 ; i<a.length ; i++)
      {
         a[i] = sc.nextInt();
      }
      
      int difference = 0;
      
      for(int i=0 ; i<a.length ; i++)
      {  
         for(int j=i+1 ; j<a.length ; j++)
         {
            if(a[j] - a[i] > difference)
            {
               difference = a[j] - a[i];
            }
         }
      }
      
      System.out.print("Maximum Difference: " + difference);
         
   }
}
