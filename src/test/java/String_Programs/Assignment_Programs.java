   package String_Programs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;

import org.testng.annotations.Test;

public class Assignment_Programs 
{
	@Test
	public void reverse_sentence_string()
	{
		String input="My name is Saroj";
		String output="";
		for(int i=input.length()-1;i>=0;i--)
		{
			char ch=input.charAt(i);
			output=output+ch;
		}
		System.out.println(output);
	}
	
	@Test
	public void reverse_eachword_sentence()
	{
		String s1="My name is saroj";
		String[] arr = s1.split(" ");
		for(int i=0;i<arr.length;i++)
		{
			int lastIndex = arr.length-1;
			String temp=arr[i];
			if(i!=lastIndex)
			{
			System.out.print(new StringBuilder(temp).reverse().toString()+" ");
			}
			else
			{
				System.out.print(new StringBuilder(temp).reverse().toString());
			}
		}
	}
	@Test
	public void reverse_oneWord_sentence()
	{
		String s1="I am from Bangalore";
		String[] str_arr = s1.split(" ");
		for(int i=0;i<str_arr.length;i++)
		{
			if(str_arr[i].equals("from"))
			{
				String s=str_arr[i];
				String rev="";
				for(int j=s.length()-1;j>=0;j--)
				{
					rev=rev+s.charAt(j);
				}	
				System.out.print(rev);

			}
			else
			{
				System.out.print(str_arr[i]);
			}
			if(i!=(str_arr.length-1))
			{
				System.out.print(" ");
			}
		}
	}
	
	@Test
	public void orderOfOccurence_Array()
	{
		int[]arr= {1,2,3,1,2,3,4};
		LinkedHashMap<Integer, Integer>mp=new LinkedHashMap<Integer, Integer>();
		for(int i=0;i<arr.length;i++)
		{
			if(mp.containsKey(arr[i]))
			{
				int x=mp.get(arr[i]);
				mp.put(arr[i], ++x);
			}
			else
			{
				mp.put(arr[i], 1);
			}
		}
		  Iterator<Entry<Integer, Integer>> it = mp.entrySet().iterator();
		    while (it.hasNext()) {
		        Entry<Integer, Integer> entry = it.next();
		        System.out.print(entry.getKey() + "-" + entry.getValue());
		        if (it.hasNext()) {
		            System.out.print(", ");
		        }
		    }
		
	}
	@Test
	public void OrderOfOccurence_getDuplicateCharacter_Array()
	{
		int[]arr= {1,2,3,1,2,3,4};
		LinkedHashMap<Integer, Integer>mp=new LinkedHashMap<Integer, Integer>();
		for(int i=0;i<arr.length;i++)
		{
			if(mp.containsKey(arr[i]))
			{
				int x=mp.get(arr[i]);
				mp.put(arr[i],++x);
			}
			else
			{
				mp.put(arr[i],1);
			}
		}
		
		for(Entry<Integer,Integer>entry:mp.entrySet())
		{
			if(entry.getValue()>1)
			{
				System.out.println(entry.getKey());
			}
		}
	
	}
	@Test
	public void OrderOfOccurence_getUniqueCharacter_Array()
	{
		int[]arr= {1,2,3,1,2,3,4};
		LinkedHashMap<Integer, Integer>mp=new LinkedHashMap<Integer, Integer>();
		for(int i=0;i<arr.length;i++)
		{
			if(mp.containsKey(arr[i]))
			{
				int x=mp.get(arr[i]);
				mp.put(arr[i],++x);
			}
			else
			{
				mp.put(arr[i],1);
			}
		}
		
		for(Entry<Integer,Integer>entry:mp.entrySet())
		{
			if(entry.getValue()==1)
			{
				System.out.println(entry.getKey());
			}
		}
	
	}
	@Test
	public void OOO_eachWord_Sentence()
	{
		String s1="My name is My name is Saroj";
		String[] arr = s1.split(" ");
		LinkedHashMap<String, Integer>mp=new LinkedHashMap<String, Integer>();
		for(int i=0;i<arr.length;i++)
		{
			if(mp.containsKey(arr[i]))
			{
				int x=mp.get(arr[i]);
				mp.put(arr[i], ++x);
			}
			else
			{
				mp.put(arr[i], 1);
			}
		}
		System.out.println(mp);
	}
	
	@Test
	public void remove_duplicateWord_Sentence()
	{
		String s1="My name is My name is Saroj";
		String s2="";
		String[] arr = s1.split(" ");
		LinkedHashSet<String>set=new LinkedHashSet<String>();
		for(int i=0;i<arr.length;i++)
		{
			set.add(arr[i]);
		}
		System.out.println(set);
	}
	@Test
	public void remove_duplicateCharacter_Array()
	{
		int[]arr= {1,2,3,1,2,3,4};
		LinkedHashSet<Integer>set=new LinkedHashSet<Integer>();
		for(int i=0;i<arr.length;i++)
		{
			set.add(arr[i]);
		}
		System.out.println(set);
	}
	
	@Test
	public void remove_duplicateCharacter_ArrayList()
	{
		ArrayList<Integer> l1=new ArrayList<Integer>();
		int[]arr= {1,2,3,1,2,3,4};
		for(int i=0;i<arr.length;i++)
		{
			l1.add(arr[i]);
		}
		LinkedHashSet<Integer>set=new LinkedHashSet<Integer>();
		for(int i=0;i<l1.size();i++)
		{
			set.add(l1.get(i));
		}
		System.out.println(set);

		
		
	}

}
