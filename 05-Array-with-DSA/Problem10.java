/**
Problem 10: Minimum Element in Every Window
Given: Window size K = 4.

Description: Given an integer array, find the minimum element in every contiguous window of
exactly 4 elements.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the minimum element of each window of size 4, separated by spaces.
Sample Input
8
1 3 2 5 4 6 2 7
Sample Output
1 2 2 4 2

**/
public class Problem10
{
	public static void main(String x[])
	{
		int arr[] = new int[] {1,3,2,5,4,6,2,7};
		int k = 4;
		int min = arr[0];
		
		for(int i=0 ; i<k ; i++)
		{
			if(arr[i] < min)
			{
				min = arr[i];
			}
		}
		
		System.out.print("minimum element of each window of size 4, separated by spaces: "+ min + " ");
		for(int i=k ; i<arr.length ; i++)
		{
			min=arr[i-k+1];
			
			for(int j=i-k+1 ; j<=i ; j++)
			{
				if(arr[j] < min)
				{
					min = arr[j];
				}
			}
			System.out.print(min + " ");
		}
	}
}
