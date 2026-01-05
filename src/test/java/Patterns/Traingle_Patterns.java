package Patterns;

import org.testng.annotations.Test;

public class Traingle_Patterns 
{
	@Test
	public void below_Diagonal()
	{
//		for(int i=0;i<=4;i++)//loop for moving from one line to another line
//		{
//			for(int j=0;j<=i;j++)//loop for printing "*"
//			{
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		int value=4;
		for(int i=0;i<=value;i++)
		{
			for(int j=0;j<=value;j++)
			{
				if(i>=j)
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
	@Test
	public void aboveDiagonal_Right()
	{
		for(int i=0;i<=3;i++)
		{
			for(int j=i;j<=3;j++)
			{
				if(j>=i)
				{
					System.out.print("*");
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
	@Test
	public void aboveDiagonal_Left()
	{
		int rows=3;
		for(int i=0;i<=rows;i++)
		{
			for(int j=0;j<=rows;j++)
			{
				if((i+j)<=rows)
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
	@Test
	public void belowDiagonal_Right()
	{
		int rows=3;
		for(int i=0;i<=rows;i++)
		{
			for(int j=0;j<=rows;j++)
			{
				if((i+j)>=rows)
				{
					System.out.print("*");
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
	@Test
	public void belowDiagonal_Left_Numbers()
	{
		int rows=5;
		for(int i=1;i<=rows;i++)
		{
			for(int j=1;j<=rows;j++)
			{
				if(i>=j)
				{
					System.out.print(j+" ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
	@Test
	public void belowDiagonal_Right_Numbers()
	{
		int rows=5;
		for(int i=1;i<=rows;i++)
		{
			int k=1;
			for(int j=1;j<=rows;j++)
			{
				if((i+j)>=(rows+1))
				{
					System.out.print((k++)+" ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
	@Test
	public void printSubstring_AfterReversing()
	{
		String s1="Hello";
		String s2=new StringBuilder(s1).reverse().toString();
		for(int i=1;i<=s2.length();i++)
		{
			System.out.println(s2.subSequence(0, i));
		}
	}
}
