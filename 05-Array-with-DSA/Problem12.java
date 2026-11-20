/**
Q2. Minimum Length Subarray with Sum Greater Than or Equal to K
Problem Description:
Given an array of positive integers and a target value K, find the minimum length of a contiguous subarray whose sum is greater than or equal to K.
If no such subarray exists, return 0.
Explanation:
1. Expand the window by adding elements.
2. Calculate the current window sum.
3. When the sum becomes greater than or equal to K, record the window length.
4. Shrink the window from the left to find a smaller valid subarray.
5. Return the minimum length.
Example:
Input:
arr = [2, 3, 1, 2, 4, 3]
K = 7
Output:2

Explanation: The subarray [4, 3] has a sum of 7 and length 2.
**/

public class Problem12
{
	public static void main(String x[])
	{
		int arr[] = new int[] {2,3,1,2,4,3};
		int k = 7;
		int left = 0;
		int sum = 0;
		int length = Integer.MAX_VALUE;
		int start = 0;
		
		for(int right=0 ; right<arr.length ; right++)
		{
			sum = sum + arr[right];
			
			while(sum >= k)
			{
				
				if(right - left + 1 < length )
				{
					length = right - left + 1;
					start = left;
				}
				
				sum = sum - arr[left];
				left++;
			}
			
		}
		
		System.out.println("minimum length of a contiguous subarray whose sum is greater than or equal to K: "+length);
		System.out.print("Subarray: ");
		for(int i=start ; i<start+length ; i++)
		{
			System.out.print(arr[i] + " ");
		}
	}
}
