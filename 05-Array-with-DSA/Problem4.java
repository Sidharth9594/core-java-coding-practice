/**
Problem 4: Count Windows Whose Sum Is Greater Than Target
Given: Window size K = 3, target sum X = 10.
Description: Given an integer array, count how many contiguous windows of exactly 3 elements
have a sum strictly greater than 10.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the total number of windows whose sum is greater than 10.
Sample Input
6
1 2 3 4 5 6

Sample Output
2

**/
public class Problem4
{
	public static void main(String x[])
	{
		int arr[] = new int[] {1,2,3,4,5,6};
		int k = 3;
		int sum = 0;
		int target = 10;
		int count = 0;
		
		for(int i=0 ; i<k ; i++)
		{
			sum = sum + arr[i];
			
			if(sum > target)
			{
				++count;
			}
		}
		
		for(int i=k ; i<arr.length ; i++)
		{
			sum = sum - arr[i-k] + arr[k];
			
			if(sum > target)
			{
				++count;
			}
		}
		
		System.out.print("Total number of windows whose sum is greater than 10: "+ count);
	}
}
