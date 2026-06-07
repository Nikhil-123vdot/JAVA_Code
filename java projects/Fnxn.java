import java.util.Scanner;
public class Fnxn
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter First number : ");
		int a=sc.nextInt();
		System.out.print("Enter Second number : ");
		int b=sc.nextInt();
		int addition=add(a,b);
		System.out.println("Addition of two number "+a+" "+b+" is : "+addition);
	}
	static int add(int a,int b)
	{
		int sum=a+b;
		return sum;
	}
}