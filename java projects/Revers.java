import java.util.Scanner;
public class Revers {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Any Number : ");
        int n=input.nextInt();
        int ans=0;
        while(n>0)
        {
            int a=n%10;
            n=n/10;
            ans=ans*10+a;
        }
	System.out.println(ans);
    }
}