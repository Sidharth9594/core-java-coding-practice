/** 
Question 46: Write a program in java to find the maximum circular subarray sum of a given array.
Asked In Practice assignment
Input:
Array = [10, 8, -20, 5, -3, -5, 10, -13, 11]

Output:
Maximum Circular Sum = 2

Explanation:
A circular subarray may wrap around the end of the array and the maximum sum is determined by considering both normal and circular subarrays.
**/

public class Q46
{
	public static void main(String x[])
	{
		int arr[] = {10,8,-20,5,-3,-5,10,-13,11};
		int Max_sum = Integer.MIN_VALUE;
		
		for(int i=0 ; i<arr.length ; i++)
		{
			int sum = 0;
			for(int j=0 ; j<arr.length ; j++)
			{
				int index = (i+j) % arr.length;
				
				sum = sum + arr[index];
				
				if(Max_sum < sum)
				{
					Max_sum = sum;
				}
			}
		}
		
		System.out.print(Max_sum);
	}
}