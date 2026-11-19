/**
Problem 8: First Element of Every Window
Given: Window size K = 4.
Description: Given an integer array, print the first element of every contiguous window of exactly 4
elements.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the first element of every window of size 4, separated by spaces.
Sample Input
8
10 20 30 40 50 60 70 80

Sample Output
10 20 30 40 50

**/
public class Problem8
{
	public static void main(String x[])
	{
		int arr[] = new int[] {10,20,30,40,50,60,70,80};
		int k = 4;
		
		System.out.print("the first element of every window of size 4, separated by spaces: ");
		
		System.out.print(arr[0] + " ");
		
		for(int i=k ; i<arr.length; i++)
		{
			System.out.print(arr[i-k+1] + " ");
		}
	}
}
