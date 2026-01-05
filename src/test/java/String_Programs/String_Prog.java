package String_Programs;

public class String_Prog //input:abccba output:"";
{
	public static void main(String[]args)
	{
		String s1="abccbcc";
		for(int i=1;i<s1.length();i++)
		{
			if(s1.charAt(i)==s1.charAt(i-1))
			{
				s1=s1.substring(0,i-1)+s1.substring(i+1);
				i=0;
			}
		}
		System.out.println(s1);
	}
}
