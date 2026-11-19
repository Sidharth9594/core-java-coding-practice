/**
Problem 6: Count Even Numbers in Every Window
Given: Window size K = 4.
Description: Given an integer array, find the count of even numbers in every contiguous window of
exactly 4 elements.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the number of even elements in each window, separated by spaces.
Sample Input
7
2 3 4 6 7 8 10

Sample Output
3 2 3 3

**/

public class Problem6
{
	public static void main(String x[])
	{
		int arr[] = new int[] {2,3,4,6,7,8,10};
		int k = 4;
		int count = 0;
		
		for(int i=0 ; i<k ; i++)
		{
			if(arr[i] % 2 == 0)
			{
				++count;
			}
		}
		
		System.out.print("number of even elements in each window,separated by spaces: " + count + " ");
		for(int i=k ; i<arr.length ; i++)
		{
			if(arr[i-k] % 2 == 0)
			{
				--count;
			}
			
			if(arr[i] % 2 == 0)
			{
				++count;
			}
			System.out.print(count + " ");
		}
	}
}
