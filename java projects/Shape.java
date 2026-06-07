public class Shape
{
	public static void main(String[] args) {
		int n=4;
		int len=2*n;
		for(int row=1;row<len;row++)
		{
			for(int col=1;col<len;col++)
			{
				int index_num=n-Math.min(Math.min(row,col),Math.min(len-row,len-col))+1;
				System.out.print(index_num+" ");
			}
			System.out.println();
		}
	}
}