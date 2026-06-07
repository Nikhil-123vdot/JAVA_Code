public class Binary2D{
	public static void main(String[] a)
	{
		int[][] arr={{1,2,3,4,5,6,8,9}};
		int target=10;
		int[] ans=search(arr,target);
		System.out.println("Row no. "+ans[0]+" Col no. "+ans[1]);	
	}
	public static int[] binary(int[][] matrix,int row,int cstart,int cend,int target)
	{
		while(cstart<=cend)
		{
			int mid=cstart+(cend-cstart)/2;
			if(matrix[row][mid]==target)
			{
				return new int[] {row,mid};
			}
			if(matrix[row][mid]<target)
			{
				cstart=mid+1;
			}else{
				cend=mid-1;
			}
		}
		return new int[] {-1,-1};
	}
	public static int[] search(int[][] matrix,int target)
	{
		int rows=(matrix.length);
		int cols=(matrix[0].length);
		if(rows==0)
		{
			System.out.println("Insert elements in matrix");
		}
		if(rows==1)
		{
			return binary(matrix,0,0,cols-1,target);
		}
		int rowss=0;
		int rowe=rows-1;
		int cmid=cols/2;
		while(rowss<rowe-1)
		{
			int mid=rowss+(rowe-rowss)/2;
			if(matrix[mid][cmid]==target)
			{
				return new int[] {mid,cmid};
			}
			if(matrix[mid][cmid]<target)
			{
				rowss=mid;
			}
			else{
				rowe=mid;
			}
		}
		if(matrix[rowss][cmid]==target)
		{
			return new int[] {rowss,cmid};
		}
		if(matrix[rowe][cmid]==target)
		{
			return new int[] {rowe,cmid};
		}
		//case1:-
		if(target<=matrix[rowss][cmid-1])
		{
			return binary(matrix,rowss,0,cmid-1,target);
		}
		//case2:-
		if(target>=matrix[rowss][cmid+1] && target<=matrix[rowss][cols-1])
		{
			return binary(matrix,rowss,cmid+1,cols-1,target);
		}
		//case3:-
		if(target<=matrix[rowss+1][cmid-1])
		{
			return binary(matrix,rowe,0,cmid-1,target);
		}//case4:-else
		{
			return binary(matrix,rowe,cmid+1,cols-1,target);
		}		
	}	
}