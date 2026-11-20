/**
Q3. Longest Subarray Containing At Most K Even Numbers
Problem Description:
Given an integer array and an integer K, find the maximum length of a contiguous subarray containing at most K even numbers.
Explanation:
1. Expand the window by moving the right pointer.
2. Whenever an even number enters the window, increase the even-number count.
3. If the count exceeds K, shrink the window from the left.
4. Decrease the count whenever an even number leaves the window.
5. Maintain the maximum window length.
Example:
Input: arr = [1, 2, 3, 4, 5, 6, 7]
K = 2
Output:5
Explanation: The subarray [2, 3, 4, 5, 6] contains exactly two even numbers and has length 5.

**/
public class Problem13
{
	public static void main(String x[])
	{
		int arr[] = new int[] {1,2,3,4,5,6,7};
		int k = 2;
		int left = 0;
		int evencount = 0;
		int length = 0;
		int start = 0;
		
		for(int right = 0 ; right<arr.length ; right++)
		{
			if(arr[right] % 2 == 0)
			{
				evencount++;
			}
			
			while(evencount > k)
			{
				if(arr[left] % 2 == 0)
				{
					evencount--;
				}
				left++;
			}
			
			if(right - left + 1 > length)
			{
				length = right - left + 1;
				start = left;
			}
		}
		
		System.out.println("Maximum length of a contiguous subarray containing at most K even numbers: "+length);
		System.out.print("SubArray: ");
		for(int i=start ; i<start+length ; i++)
		{
			System.out.print(arr[i] + " ");
		}
	}
}
