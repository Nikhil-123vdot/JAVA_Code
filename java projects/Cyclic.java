public class Cyclic{
	public static void main(String[] a)
	{
		int[] arr={1,4,6,3,2,5};
		int i=0;
		while(i<arr.length)
		{
			if(arr[i]==i+1)
			{
				i++;
			}
			else{
				swap(arr,i,arr[i]-1);
			}
		}
		System.out.print("Array after sort:- ");
		for(int n=0;n<arr.length;n++)
		{
			System.out.print(arr[n]+" ");
		}	
	}
	static void swap(int[] arr, int a, int b) {
       		int temp = arr[a];
        	arr[a] = arr[b];
        	arr[b] = temp;
	}
}