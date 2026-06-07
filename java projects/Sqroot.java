import java.util.*;
public class Sqroot{
	public static void main(String[] a)
	{
		Scanner in=new Scanner(System.in);
		int n;
		n=in.nextInt();
		int dot=in.nextInt();
		double ans=sqrt(n,dot);
		System.out.print("Answer :- "+ans);
	}
	public static double sqrt(int n, int dot)
	{
		int s=0;
		int e=n;
		double root=0.0;
		while(s<=e)
		{
			int mid=s+(e-s)/2;
			if(mid*mid==n)
			{
				return mid;
			}
			if(mid*mid<n)
			{
				root=mid;
				s=mid+1;
			}
			else
			{
				e=mid-1;
			}
		}
		double inc=0.1;
		for(int i=0;i<dot;i++)
		{
			while((root+inc)*(root+inc)<=n)
			{
				root+=inc;
			}
			inc=inc/10;
		}
		return root;
	}
}