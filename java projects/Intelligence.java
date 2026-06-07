import java.util.Scanner;
public class Intelligence
{
	public static void main(String[] a)
	{
		Scanner sc=new Scanner(System.in);
		String country=sc.next();
		int intelligence_id=sc.nextInt();
		switch(country)
		{
			case "USA":
				System.out.println("America has CIA--");
				break;
  			case "Uk":
				System.out.println("Britain has MI6--");
			case "India":
				switch(intelligence_id)
				{
					case 1 ->System.out.println("Intelligence Bureau");//inbuild break
					case 2 ->System.out.println("Research and Analysis Wing");
					case 3 ->System.out.println("Chanakya");
					default ->System.out.println("No agency of such id");
				}
				break;
			case "Pakistan":
				System.out.println("Pak has ISI");
				break;
			case "Israel":
				System.out.println("Israel has Mossad");
				break;
			default:
				System.out.println("This country no in top 5");
		}
	}
}