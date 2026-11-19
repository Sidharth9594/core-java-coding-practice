/**
Problem 3: Average of Every K Consecutive Elements
Given: Window size K = 3
Description: Given an integer array, calculate the average of every contiguous subarray of exactly 3
elements. Print the averages in order.

Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print all window averages separated by spaces, up to 2 decimal places.
Sample Input
6
2 4 6 8 10 12

Sample Output
4.00 6.00 8.00 10.00

**/

public class Problem3
{
	public static void main(String x[])
	{
		int arr[] = new int[] {2,4,6,8,10,12};
		int k = 3;
		int sum = 0;
		
		for(int i=0 ; i<k ; i++)
		{
			sum = sum + arr[i];
		}
		
		
		System.out.print("Average: ");
		System.out.print(sum/k + " ");
		
		for(int i=k ; i<arr.length ; i++)
		{
			sum = sum - arr[i-k] + arr[i];
			int average = sum / k ;
			System.out.print(average + " "); 
		}
	}
}
