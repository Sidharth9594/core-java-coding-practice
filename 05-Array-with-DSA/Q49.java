/**
Question 49: Write a java program to merge of two given array.
Asked In Practice assignment
Input:
Array1 = [1, 2, 3, 4, 5]
Array2 = [6, 7, 8, 9, 10]

Output:
Merged Array = [1, 10, 2, 9, 3, 8, 4, 7, 5, 6]

Explanation:
Insert elements alternately by picking one element from the beginning of the first array and one from the end of the second array.
**/

public class Q49
{
	public static void main(String x[])
	{
		int arr1[] = {1,2,3,4,5};
		int arr2[] = {6,7,8,9,10};
		
		int m = arr1.length;
		int n = arr2.length;
		
		int merge[]= new int[m+n];
		
		int i=0;
		int k=0;
		int j=n-1;
		
		while(i<m || j >= 0)
		{
			if(i<m)
			{
				merge[k] = arr1[i];
				k++;
				i++;
			}
			if(j>=0)
			{
				merge[k] = arr2[j];
				k++;
				j--;
			}
		}
		System.out.print("Merged Array = [ ");
		for(int s=0 ; s<merge.length ; s++)
		{
			System.out.print(merge[s] + ", ");
		}
		System.out.print("]");
		
	}
}