public class Binary
{
	public static void main(String[] a)
	{
		int[] list={1,4,6,8,9,14,25,59};
		int target=14;
		int ans=binarySearch(list,target);
		System.out.println("Answer is : "+ans);
	}
	public static int binarySearch(int[] arr,int target)
	{
		int start=0;
		int end=arr.length-1;
		while(start<=end)
		{
			int mid=start+(end-start)/2;
			if(arr[mid]<target)
			{
				start=mid+1;
			}
			else if(arr[mid]>target)
			{
				end=mid-1;
			}
			else{
				return mid;
			}
		}
		return -1;
	}
}