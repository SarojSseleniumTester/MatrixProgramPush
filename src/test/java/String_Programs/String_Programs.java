package String_Programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

import org.testng.annotations.Test;

public class String_Programs {
	@Test
	public void Reverse_String$Check_Palindrome() {
		String s1 = "DID";
		String rev = "";
		for (int i = s1.length() - 1; i >= 0; i--) {
			rev = rev + s1.charAt(i);
		}
		System.out.println("reverse string is:" + rev);
		if (s1.equals(rev)) {
			System.out.println("It is a string palindrome");

		} else {
			System.out.println("it is not a string palindrome");
		}
	}

	@Test
	public void Occurence_Character() {
		String s1 = "aabbabacad";
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		for (int i = 0; i < s1.length(); i++) {
			char key = s1.charAt(i);
			if (map.containsKey(key)) {
				map.put(key, map.get(key) + 1);
			} else {
				map.put(key, 1);
			}
		}
		// get all values of each unique charcter
		System.out.println(map);

		// get value of an key
		System.out.println(map.get('a'));

		// get key by specifying an value

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			if (entry.getValue() == 1) {
				System.out.println(entry.getKey());
			}
		}
	}
	@Test
	public void Order_Of_Occurence()
	{
		String s1="aabbabac";
		LinkedHashMap<Character, Integer>mp=new LinkedHashMap<Character, Integer>();
		for(int i=0;i<s1.length();i++)
		{
			char ch=s1.charAt(i);
			if(mp.containsKey(ch))
			{
				int x=mp.get(ch);
				mp.put(ch, ++x);
			}
			else
			{
				mp.put(ch, 1);
			}
		}
		System.out.println(mp);
	}
	@Test
	public void Duplicate_Characters()
	{
		String name="Aichhika Senapati";
		LinkedHashMap<Character,Integer>mp=new LinkedHashMap<Character, Integer>();
		for(int i=0;i<name.length();i++)
		{
			char ch=name.charAt(i);
			if(mp.containsKey(ch))
			{
				int x=mp.get(ch);
				mp.put(ch, ++x);
			}
			else
			{
				mp.put(ch, 1);
			}
		}
		for(Entry<Character,Integer>entry:mp.entrySet())
		{
			if(entry.getValue()>1)
			{
				System.out.println(entry.getKey());
			}
		}
	}
	@Test
	public void Unique_Character()
	{
		String s1="Neeraja Lingareddy";
		LinkedHashMap<Character, Integer>mp=new LinkedHashMap<Character, Integer>();
		for(int i=0;i<s1.length();i++)
		{
			char ch=s1.charAt(i);
			if(mp.containsKey(ch))
			{
				int x=mp.get(ch);
				mp.put(ch, ++x);
			}
			else
			{
				mp.put(ch, 1);
			}
		}
		for(Entry<Character,Integer>entry:mp.entrySet())
		{
			if(entry.getValue()==1)
			{
				System.out.println(entry.getKey());
			}
		}
	}
	@Test
	public void getRemoveDuplicateCharacter()
	{
		String s1="NeerajaLinagreddy";
		LinkedHashSet set=new LinkedHashSet();
		for(int i=0;i<s1.length();i++)
		{
			set.add(s1.charAt(i));
		}
		System.out.println(set);
	}
	
	@Test
	public void sumOfNumberInString()
	{
		String s1="asdf123498";
		int sum=0;
		for(int i=0;i<s1.length();i++)
		{
			char ch=s1.charAt(i);
			if(ch>='0'&&ch<='9')
			{
				sum=sum+ch-48;
			}
		}
		System.out.println("sum:"+sum);
	}
	@Test
	public void getCountOfAlpha_spl_digit()
	{
		String s1="1234oiuy!@#ASD";
		int digitCount=0,alphaCount=0,splCount=0;
		for(int i=0;i<s1.length();i++)
		{
			char ch=s1.charAt(i);
			if(ch>='0'&&ch<='9')
			{
				digitCount++;
			}
			else if((ch>='a'&&ch<='z')||(ch>='A' && ch<='Z'))
			{
				alphaCount++;
			}
			else
			{
				splCount++;
			}
		}
		System.out.println("splCount:"+splCount);
		System.out.println("alphaCount:"+alphaCount);
		System.out.println("digitCount:"+digitCount);
			
		}
	@Test
	public void checkAnagrams()
	{
		String s1="Care";
		String s2="Race";
		//check length and quick decide
		if(s1.length()==s2.length())
		{
			char[] ch1 = s1.toLowerCase().toCharArray();
			char[] ch2 = s2.toLowerCase().toCharArray();
			
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			
			if(Arrays.equals(ch1, ch2))
			{
				System.out.println(s1+" and "+s2+" are anagrams");
			}
			else
			{
				System.out.println(s1+" and "+s2+" are not anagrams");
			}
			
		}
		else
		{
			System.out.println(s1+" and "+s2+" are not anagrams");
		}
	}
	@Test
	public void swapTwoString_Without_OtherVariable()
	{
		String s1="Aichhika";
		String s2="Anusha";
		
		System.out.println("==========Before Swapping=====");
		System.out.println("s1:"+s1);
		System.out.println("s2:"+s2);
		
		s1=s1+s2;//s1=AichhikaAnusha
		s2=s1.substring(0,s1.length()-s2.length());//s2=Aichhika //(big(s1)-s2)=Aichhika
		s1=s1.substring(s2.length());//s1.length()=8 not 6
		
		System.out.println("==========After Swapping=====");
		System.out.println("s1:"+s1);
		System.out.println("s2:"+s2);
	}
	@Test
	public void getAllPossibleSubstring()
	{
		String s1="Saroj";
		for(int i=0;i<s1.length();i++)
		{
			for(int j=i+1;j<=s1.length();j++)
			{
				System.out.println(s1.substring(i, j));
			}
		}
	}
	@Test
	public void getAllPossiblePalindromeSubstring()
	{
		String s1="aabbabac";
		System.out.println("=======Palindrome subStrings are======");
		for(int i=0;i<s1.length();i++)
		{
			for(int j=i+1;j<=s1.length();j++)
			{
				String temp=s1.substring(i, j);
				String temp1 = new StringBuilder(temp).reverse().toString();
				if(temp.equals(temp1))
				{
					System.out.println(temp1);
				}
			}
		}
	}
	@Test
	public void getLargestPalindromeSubstring()
	{
		String s1="aabbabac";
		String largestPalindrome="";
		for(int i=0;i<s1.length();i++)
		{
			for(int j=i+1;j<=s1.length();j++)
			{
				String temp = s1.substring(i, j);
				String rev_temp=new StringBuilder(temp).reverse().toString();
				if(temp.equals(rev_temp)&&largestPalindrome.length()<temp.length())
				{
					largestPalindrome=temp;
				}
			}
		}
		System.out.println("largest_Palindrome_Substring:"+largestPalindrome);	
	}
	@Test
	public void getAllPossibleSubstringGreaterThan_n()
	{
		String s1="Aichhika";
		for(int i=0;i<s1.length();i++)
		{
			for(int j=i+1;j<=s1.length();j++)
			{
				String temp = s1.substring(i, j);
				if(temp.length()>5)
				{
					System.out.println(temp);
				}
					
			}
		}
	}
	@Test
	public void compressed_String()
	{
		String s1="aaabbabcc";
		int count=1;
		for(int i=0;i<s1.length()-1;i++)
		{
			if(s1.charAt(i)==s1.charAt(i+1))
			{
				count++;
			}
			else
			{
				System.out.print(s1.charAt(i)+""+count);
				count=1;
			}
		}
		System.out.print(s1.charAt(s1.length()-1)+""+count);
	}
	@Test
	public void expandString()
	{
		String s1="a3b2c1a1";
		for(int i=0;i<s1.length();i=i+2)
		{
			char ch=s1.charAt(i);
			int count=s1.charAt(i+1)-48;
		    for(int j=1;j<=count;j++)
		    {
		    	System.out.print(ch);
		    }
		}
	}
	@Test
	public void checkBalancedString()
	{
		String s1="({[]})";
		ArrayList<Character>l1=new ArrayList<Character>();
		for(int i=0;i<s1.length();i++)
		{
			char ch=s1.charAt(i);
			if(l1.size()==0)
			{
				l1.add(ch);
			}
			else
			{
				char element_present=l1.get(l1.size()-1);
				if((ch==']' && element_present=='[')||(ch=='}' && element_present=='{')||(ch==')'&&element_present=='('))
				{
					l1.remove(l1.size()-1);
				}
				else
				{
					l1.add(ch);
				}
						
			}
			
		}
		if(l1.isEmpty())
		{
			System.out.println(s1+" is a balanced String");
		}
		else
		{
			System.out.println(s1+" is not balanced String");

		}
	}
	@Test
	public void reverseSequenceofWord_Sentence()
	{
		String s1="Jhon doe is a programmer";
		String[]arr=s1.split(" ");
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]+" ");
		}
	}
	@Test
	public void IntialLetterOfWord_Capital_Sentence()
	{
		String s1="welcome to india";
		String[] arr = s1.split(" ");
		for(int i=0;i<arr.length;i++)
		{
			String s2=arr[i];
			System.out.print(Character.toUpperCase(s2.charAt(0))+s2.substring(1)+" ");
		}
	}
	@Test
	public void Swap_First_Last_word_Sentence()
	{
		String s1="Saroj Kumar dash";
		String[] arr = s1.split(" ");
		String temp=arr[0];
		arr[0]=arr[arr.length-1];
		arr[arr.length-1]=temp;
		System.out.println(Arrays.toString(arr));

	}
	
	@Test
	public void Reverse_word_without_Reversing_space()
	{
		String s1="I Love India";
		String s2 = s1.replace(" ", "");//ILoveIndia
		int index=s2.length()-1;
		for(int i=0;i<s1.length();i++)
		{
			if(s1.charAt(i)==' ')
			{
				System.out.print(s1.charAt(i));
			}
			else
			{
				System.out.print(s2.charAt(index--));
			}
		}
	}
	
	@Test
	public void checkPanagramString()
	{
		String s1="The Quick Brown Fox Jumps Over The Lazy Dogs";
		String s2 = s1.toLowerCase();
		HashSet set=new HashSet();//set because it dont allow duplicate so size will be 26 and we can compare later
		for(int i=0;i<s2.length();i++)
		{
			if(Character.isAlphabetic(s2.charAt(i)))
			{
				set.add(s2.charAt(i));
			}
		}
		if(set.size()==26)
		{
			System.out.println(s2+" is a panagram");
		}
		else
		{
			System.out.println(s2+" is not a panagram");
		}
	}
	@Test
	public void countJavaInString()
	{
		String s1="javaseleniumpythonjavapythonjavajava";
        Scanner sc=new Scanner(System.in);
        System.out.println("===Give me the Word==");
        String input=sc.next();
        int count=0;
        for(int i=0;i<=s1.length()-input.length();i++)
        {
            String s=s1.substring(i,i+input.length());
            if(s.equals(input))
            {
                count++;
            }
        }
        System.out.println(count);
	}
	@Test
	public void countVowelOfStringWithNoDuplicateCount()
	{
		 String[]str={"apple","mango","banana","orange"};
	        for(int i=0;i<str.length;i++)
	        {
	            String s=str[i];
	            HashSet<Character> set=new HashSet<>();
	            for(int j=0;j<s.length();j++)
	            {
	                char ch=s.charAt(j);
	                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
	                {
	                    set.add(ch);
	                }
	            }
	             System.out.println(s+":"+set.size());
	        }
	}
	@Test
	public void shiftTwoTimesInLeftForArray()
	{
		int[]arr={1,2,3,4,5};
        int[]abb=new int[arr.length];
        for(int j=0;j<2;j++)
        {
            int temp=arr[0];
            for(int i=0;i<arr.length-1;i++)
            {
                arr[i]=arr[i+1];
            }
            arr[arr.length-1]=temp;

        }
        System.out.println(Arrays.toString(arr));
	}
	@Test
	public void getSeparatelyDifferentCharacterWithoutLoop()
	{
		String s1="a1$b2%c3@d";
        String num=s1.replaceAll("[^0-9]","");
        System.out.println(num);
        String alphabet=s1.replaceAll("[^a-z]","");
        System.out.println(alphabet);
        String spl=s1.replaceAll("[^$%@]","");
        String spl1=s1.replaceAll("[a-zA-Z0-9]","");
        System.out.println(spl1);

	}
	@Test
	public void getPrintBackWordInDecreasingNumberWIthRowTime()
	{
		for(int i=1;i<=5;i++)
        {
            for(int j=i;j>=1;j--)
            {
               System.out.print(j+" ");
            }
            System.out.println();
        }
	}
}

///ntro on resume
//recent proj expln
//expln unified framework/hyrid fw and your contribution
//day to day acticity in recent project(API+WebAutomation(roles&respn))
//challenges faced (frontend+backend)
//question related to agile (eg:how you get build/sprint dur,effotrestimation,story point,explain meeting involved,release durn,when run regression suite how often)
//tools and technologies used for automation
//can you explain your application techstack(front/backend/db)
