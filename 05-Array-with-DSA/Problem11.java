/**
Q1. Maximum Length Subarray with Sum Less Than or Equal to K
Problem Description:
Given an array of positive integers and an integer K, find the maximum length of a contiguous subarray whose sum is less than or equal to K.

Explanation:
1. Start with an empty window.
2. Expand the window by adding elements from the right.
3. If the window sum becomes greater than K, remove elements from the left.
4. Calculate the window length whenever the sum is valid.
5. Return the maximum length.
Example:
Input:
arr = [2, 1, 3, 2, 1, 1]
K = 5
Output:3

Explanation:
The valid subarrays include [2, 1, 1], [1, 3, 1] and [3, 2].
The maximum valid length is 3.


**/

public class Problem11
{
	public static void  main(String[] x)
	{
		int arr[] = new int[] {2,1,3,2,1,1};
		int k = 5;
		int left = 0;
		int sum = 0;
		int length = 0;
		int start = 0;
		
		for(int right=0 ; right<arr.length ; right++)
		{
			sum = sum + arr[right];
			
			while(sum > k)
			{
				sum = sum - arr[left];
				left++;
			}
			
			if(right - left + 1 >length)
			{
				length = right - left + 1;
				start = left;
			}
		}
		
		System.out.println("THe masximum Valid length is: "+length);
		System.out.print("Subarray: ");
		for(int i=start ; i<start+length ; i++)
		{
			System.out.print(arr[i] + " ");
		}
	}
}
