/**

Question 45: Write a program in java to find two elements whose sum is closest to zero.
Asked In Practice assignment

Input:
Array = [38, 44, 63, -51, -35, 19, 84, -69, 4, -46]

Output:
Pair Closest to Zero = [44, -46]

Explanation:
Check pairs of elements and compute their sums; the pair whose sum is nearest to zero is selected.

**/

public class Q45
{
	public static void main(String x[])
	{
	int arr[] = {38,44,63,-51,-35,19,84,-69,-46};
		int min_sum = Integer.MAX_VALUE;
		int num1=0 , num2=0;
		
		for(int i=0 ; i<arr.length ; i++)
		{
			for(int j=i+1 ; j<arr.length ; j++)
			{
				int sum = arr[i] + arr[j];
				
				if(Math.abs(sum) < min_sum)
				{
					min_sum = Math.abs(sum);
					num1 = arr[i];
					num2 = arr[j];
					System.out.print(min_sum + " ");
				}
			}
		}
		
		System.out.print("Pair Closest to zero is [ " + num1 + ", " + num2 + " ]" );
	}
}