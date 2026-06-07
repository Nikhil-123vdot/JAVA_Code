import java.util.Arrays;
public class Search{
	public static void main(String[] a)
	{
		int[][] arr={
		{1,5,9},
		{4,5,10},
		{-7,11,19},
		{6,2,3,44,33,55}
		};
		int target=33;
		int[] ans=search2D(arr,target);
		System.out.println(Arrays.toString(ans));
	}
	static int[] search2D(int[][]lists,int target)
	{
		for(int row=0;row<lists.length;row++)
		{
			for(int col=0;col<lists[row].length;col++)
			{
				if(lists[row][col]==target)
				{
					return new int[] {row,col};
				}
			}	
		}
		return new int[]{-1,-1};
	}
}