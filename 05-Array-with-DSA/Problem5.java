/**
Problem 5: Count Windows Whose Sum Is Equal to Target
Given: Window size k = 3, target sum X = 9.
Description: Given an integer array, count the contiguous windows of exactly 3 elements whose sum
is equal to 9.
Input Format:
- First line contains integer N.
- Second line contains N space-separated integers.
Output Format: Print the count of windows whose sum is equal to 9.
Sample Input

7
1 2 3 4 2 1 5

Sample Output
2

**/

public class Problem5
{
	public static void main(String x[])
	{
		int arr[] = new int[] {1,2,3,4,2,1,5};
		int k = 3;
		int target = 9;
		int sum = 0;
		int count = 0;
		
		for(int i=0 ; i<k ; i++)
		{
			sum = sum + arr[i];
			
			if(sum == target)
			{
				++count;
			}
		}
		
		for(int i=k ; i<arr.length ; i++)
		{
			sum = sum - arr[i-k] + arr[i];
			
			if(sum == target)
			{
				++count;
			}
		}
		
		System.out.print("The count of windows whose sum is equal to 9: "+count);
	}
}
