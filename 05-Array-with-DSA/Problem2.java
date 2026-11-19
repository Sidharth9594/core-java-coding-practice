/**
Problem 2: Minimum Sum of K Consecutive Elements
Given: Window size K = 2.
Description: Given an integer array, find the minimum sum of any contiguous subarray containing
exactly 2 consecutive elements.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the minimum sum of any window of size 2.
Sample Input
6
4 2 1 7 3 2

Sample Output
3

**/

public class Problem2
{
	public static void main(String x[])
	{
		int arr[] = new int[] {4,2,1,7,3,2};
		int k = 2;
		int sum = 0;
		int start = 0;
		
		for(int i =0 ; i<k ; i++)
		{
			sum = sum + arr[i];
		}
		int min = sum;
		
		for(int i=k ; i<arr.length ; i++)
		{
			sum = sum - arr[i-k] + arr[i];
			
			if(sum < min)
			{
				min = sum;
				start = i-k+1;
			}
		}
		
		System.out.print("Minimum  sum numbers: ");
		for(int i=start ; i<start+k ; i++)
		{
			System.out.print(arr[i] + " ");
		}
		
		System.out.println();
		System.out.print("Minimum Sum: "+ min);
	}
}
