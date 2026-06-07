import java.util.Scanner;
public class Bubble{
	public static void main(String[] a)
	{
		int n;
		Scanner input=new Scanner(System.in);
		System.out.print("Enter number of element : ");
		n=input.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter the elements of array : ");
		for(int z=0;z<n;z++)
		{
			arr[z]=input.nextInt();
		}
		System.out.println("Array before sort : ");
		for(int z=0;z<n;z++)
		{
			System.out.println(arr[z]+" ");
		}
		int i=0;
		while(i<n-1)
		{
			for(int j=1;j<n-i;j++)
			{
				if(arr[j]<arr[j-1])
				{
					int temp=arr[j];
					arr[j]=arr[j-1];
					arr[j-1]=temp;
				}
			}
			i++;
			
		}
		System.out.println("Array after sort : ");
		for(int z=0;z<n;z++)
		{
			System.out.println(arr[z]+" ");
		}
	}
}