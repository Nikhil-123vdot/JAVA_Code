public class Shapes2
{
	public static void main(String[] args) {
		for(int i=1;i<10;i++)
		{
			int space;
			if(i>5)
			{
				space=i-5;
			}
			else{
				space=5-i;
			}	
		    	for(int z=0;z<space;z++)
		    	{
		        	System.out.print("  ");
		    	}
			int num;
			if(i>5)
			{
				num=10-i;
			}
			else{
				num=i;
			}
		    	for(int col=num;col>=1;col--)
		    	{
		        	System.out.print(col+" ");
		    	}
		    	for(int col=2;col<=num;col++)
		    	{
		        	System.out.print(col+" ");
		    	}
		    	System.out.println();
		}
	}
}