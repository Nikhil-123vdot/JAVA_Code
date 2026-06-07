import java.util.Scanner;
public class Insertion{
	public static void main(String[] a)
	{
		Scanner in=new Scanner(System.in);
		System.out.println("Enter size of array :- ");
		int n=in.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter elements of array :- ");
		for(int i=0;i<n;i++)
		{
			 arr[i]=in.nextInt();
		}
		System.out.print("Array before sort :- ");
		for(int i=0;i<n;i++)
		{
			 System.out.print(arr[i]+" ");
		}
		for(int i=0;i<n-1;i++)
		{
			for(int j=i+1;j>0;j--)
			{
				if(arr[j]<arr[j-1])
				{
					int temp=arr[j];
					arr[j]=arr[j-1];
					arr[j-1]=temp;
				}
				else{
					break;
				}
			}
		}
		System.out.print("Array after sort :- ");
		for(int i=0;i<n;i++)
		{
			 System.out.print(arr[i]+" ");
		}
	}
}