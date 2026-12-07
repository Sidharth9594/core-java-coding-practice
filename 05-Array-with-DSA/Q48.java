/**
Question 48: Write a java program to merge of two given array.
Asked In Practice assignment
Input:
Array1 = [1, 2, 3, 4, 5]
Array2 = [6, 7, 8, 9, 10]

Output:
Merged Array = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

Explanation:
Copy all elements of the first array followed by elements of the second array into a new array
**/

public class Q48
{
	public static void main(String x[])
	{
		int arr1[] = {1,2,3,4,5};
		int arr2[] = {6,7,8,9,10};
		
		int merge[] = new int[arr1.length + arr2.length];
		int j=0;
		for(int i=0 ; i<arr1.length ; i++)
		{
			merge[j] = arr1[i];
			j++;
		}
		
		for(int i=0 ; i<arr2.length ; i++)
		{
			merge[j] = arr2[i];
			j++;
		}
		
		for(int i=0 ; i<merge.length ; i++)
		{
			System.out.print(merge[i] + " ");
		}
	}
}