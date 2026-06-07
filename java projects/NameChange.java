import java.util.Scanner;
public class NameChange
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Your name : ");
		String name=sc.next();
		String name1=change(name);
		System.out.println("Your name changed from "+name+" to "+name1);
	}
	static String change(String naam)
	{
		naam="Laxman";
		return naam;
	}
}