package Patterns;

import org.testng.annotations.Test;

public class Pyramid_programs 
{
	@Test
	public void Number_Pyramid()
	{
		int n=5;
		for(int i=1;i<=n;i++)
		{
			//spaces
			for(int j=1;j<=2*(n-i);j++)
			{
				System.out.print("  ");
			}
			//increase number
			for(int k=1;k<=i;k++)
			{
				System.out.print(k+" ");
			}
			
			//decrease number
			for(int l=i-1;l>=1;l--)
			{
				System.out.print(l+" ");
			}
			System.out.println();
		}
	}
	@Test
	public void star_Pyramid()
	{
		int n=2;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n-1;i++)
			{
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++)
			{
				System.out.print("*");
			}
		}
		System.out.println();
		
		
	}

}
