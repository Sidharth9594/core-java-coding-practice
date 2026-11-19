/**
Problem 1: Maximum Sum of K Consecutive Elements
Given: Window size K = 3.
Description: Given an integer array, find the maximum sum of any contiguous subarray of exactly 3
elements.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the maximum sum of any 3 consecutive elements.
Sample Input
7
2 1 5 1 3 2 6

Sample Output
11
	
**/

public class Problem1
{
	public static void main(String x[])
	{
		int arr[] = new int[]{2,1,5,1,3,2,6};
		int k = 3;
		int sum = 0;
		int start = 0;
		
		for(int i=0;i<k;i++)
		{
			sum = sum + arr[i];
		}
		
		int max = sum;
		
		for(int i=k ;i<arr.length; i++)
		{
			sum = sum - arr[i-k] +arr[i];
			
			if(sum > max)
			{
				max = sum;
				start = i-k+1;
			}
		}
		
		System.out.print("Maximum Sum Numbers: ");

		for(int i = start; i < start+k; i++)
		{
   			System.out.print(+arr[i] + " ");
		}
		System.out.println();
		System.out.print("Maximum sum: "+ max);
	}
}
