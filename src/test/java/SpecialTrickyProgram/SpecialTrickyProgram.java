package SpecialTrickyProgram;

import java.util.Arrays;
import java.util.Scanner;

import org.testng.annotations.Test;

public class SpecialTrickyProgram 
{
	@Test
	public void getRowColoumnZeroInMatrix()
	{
		Scanner sc=new Scanner(System.in);
		int[][] arr= {
				{1,1,0},
				{1,1,1},
				{1,1,1}
				};
		boolean []row=new boolean[3];
		boolean []col=new boolean[3];
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(arr[i][j]==0)
				{
					row[i]=true;
					col[j]=true;
				}
			}
		}
		for(int i=0;i<3;i++)
		{
			if(row[i]==true)
			{
				for(int j=0;j<3;j++)
				{
					arr[i][j]=0;
				}
			}
		}
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(col[j]==true)
				{
					arr[i][j]=0;
				}
			}
		}
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(arr[i][j]);	
				//	arr[i][j]=0;
				
			}
			System.out.println();
		}
		
	}

}
