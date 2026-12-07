/**
Question 47: Write a program in java to find the maximum for each and every contigious subarray of size k from a given array.
Asked In Practice assignment
Input:
Array = [1, 3, 6, 21, 4, 9, 12, 3, 16, 10]
K = 4

Output:
Maximums = [21, 21, 21, 21, 12, 16, 16]

Explanation:
Slide a window of size K across the array and determine the maximum element within each window.
**/

public class Q47
{
	public static void main(String x[])
	{
		int arr[] = {1,3,5,21,4,9,12,3,16,10};
		int k = 4;
		int max = 0;

		for(int i=0 ; i<k ; i++)
		{
			if(arr[i] > max)
			{
				max = arr[i];
			}
		}
		
		System.out.print(max + " ");
		
		for(int i=k ; i<arr.length ; i++)
		{
			max = 0;
			for(int j = i-k+1 ; j<=i ; j++)
			{
				if(arr[j] > max)
				{
					max = arr[j];
				}
			}
			System.out.print(max + " ");
		}
	}
}