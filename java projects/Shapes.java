public class Shapes
{
	public static void main(String[] args) {
		for(int i=1;i<10;i++)
        	{
            		int col;
            		if(i>5)
            		{
                		col=i-5;
            		}
            		else{
                		col=5-i;
            		}
            		for(int j=1;j<=col;j++)
            		{
                		System.out.print(" ");
            		}
            		int col2;
            		if(i>5)
            		{
               			col2=10-i; 
            		}
            		else{
                		col2=i;
            		}
            		for(int y=1;y<=col2;y++)
            		{
                		System.out.print("* ");
            		}
            		System.out.println();
        	}
		System.out.println();
		System.out.println();
		System.out.println();
		for (int i = 1; i <= 10; i++) 
		{
    			int col1;
    			if (i > 5) 
   			{
        			col1 = 10 - i;
    			} 
    			else 
    			{
        			col1 = i - 1;
    			}

    			for (int j = 1; j <= col1; j++) 
    			{
        			System.out.print(" ");
    			}

    			int col2;
    			if (i > 5) 
    			{
        			col2 = i - 5;
    			} 
    			else 
    			{
        			col2 = 5 - i + 1;
    			}

    			for (int j = 0; j < col2; j++) 
    			{
        			System.out.print("* ");
    			}

    			System.out.println();
		}
	}
}