/**
Problem 7: Count Odd Numbers in Every Window
Given: Window size K = 3.
Description: Given an integer array, count the number of odd elements in every contiguous window
of exactly 3 elements.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the count of odd numbers in every window of size 3, separated by spaces.
Sample Input
7
2 3 4 6 7 8 10

Sample Output
1 2 1 1 1

**/

public class Problem7
{
	public static void main(String x[])
	{
		int arr[] = new int[] {2,3,4,6,7,8,10};
		int k = 3;
		int count = 0;
		
		for(int i=0 ; i<k ; i++)
		{
			if(arr[i] % 2 != 0)
			{
				++count;
			}
		}
		
		System.out.print("count of odd numbers in every window of size 3, separated by spaces: "+count + " ");
		for(int i=k ; i<arr.length ; i++)
		{
			if(arr[i-k] % 2 != 0)
			{
				--count;
			}
			
			if(arr[i] % 2 != 0)
			{
				++count;
			}
			
			System.out.print(count + " ");
		}
		
	}
}
