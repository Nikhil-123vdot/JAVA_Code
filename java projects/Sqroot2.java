import java.util.*;
public class Sqroot2{
	public static void main(String[] a)
	{
		Scanner in=new Scanner(System.in);
		int n;
		n=in.nextInt();
		int dot=in.nextInt();
		double ans=sqrt(n,dot);
		System.out.print("Answer :- "+ans);
	}
	static double sqrt(int n, int dot)
	{
		double root=0.0;
		double inc=0.1;
		for(int i=0;i<dot;i++)
		{
			while(root*root<=n)
			{
				root+=inc;
			}
			root-=inc;
			inc=inc/10;
		}
		return root;
	}
}