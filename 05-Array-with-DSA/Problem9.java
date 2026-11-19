/**
Problem 9: Maximum Element in Every Window
Given: Window size K = 3.
Description: Given an integer array, find the maximum element in every contiguous window of exactly 3 elements.
Input Format:
- The first line contains integer N.
- The second line contains N space-separated integers.
Output Format: Print the maximum element of each window of size 3, separated by spaces.
Sample Input
8
1 3 2 5 4 6 2 7

Sample Output
3 5 5 6 6 7

**/

public class Problem9
{
	public static void main(String x[])
	{
		int arr[] = new int[] {1,3,2,5,4,6,2,7};
		int k = 3;
		int max = arr[0];
		
		for(int i=0 ; i<k ; i++)
		{
			if(arr[i] > max)
			{
				max = arr[i];
			}
		}
		
		System.out.print("Maximum element of each window of size 3, separated by spaces: " + max + " ");
		for(int i=k ; i<arr.length ; i++)
		{
			max = arr[i-k+1];
			
			for(int j=i-k+1 ; j<=i ; j++)
			{
				if(arr[j] > max)
				{
					max = arr[j];
				}
			}
			System.out.print(max + " ");
		}
	}
}
