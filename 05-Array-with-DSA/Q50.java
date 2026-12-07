/**
Question 50: Write a java program to find unique value in this given array.
Asked In Practice assignment
Input:
Array = [1, 2, 3, 5, 1, 5, 20, 2, 12, 10]

Output:
Unique Elements = [3, 20, 12, 10]

Explanation:
Count occurrences of each element and print those elements that appear exactly once.
**/

public class Q50
{
	public static void main(String x[])
	{
		int arr[] = {1,2,3,5,1,5,20,2,12,10};
		
		for(int i=0 ; i<arr.length ; i++)
		{
			int count = 0;
			for(int j=0 ; j<arr.length ; j++)
			{
				if(arr[i] == arr[j])
					count++;
			}
			if(count == 1)
				System.out.print(arr[i] + " ");
		}
	}
}