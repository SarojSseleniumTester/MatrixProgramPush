package Array_Programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;

import org.testng.annotations.Test;

public class Arrays_Programs 
{
	@Test
	public void Maximum_Minimum_Array()
	{
		int [] arr= {1,2,3,4,5};
		int max=arr[0];
		int min=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(max<arr[i])
			{
				max=arr[i];
			}
			if(min>arr[i])
			{
				min=arr[i];
			}
		}
		System.out.println("max:"+max);
		System.out.println("min:"+min);
	}
	
	@Test
	public void secondMax_Array()
	{
		int[]arr= {100,60,56,20,100};
		int max=Integer.MIN_VALUE;
		int smax=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
				smax=max;
				max=arr[i];
			}
			else if (arr[i]>smax && arr[i]!=max) 
			{
				smax=arr[i];
			}
		}
		System.out.println("smax:"+smax);
		System.out.println("max:"+max);
	}
	@Test
	public void leftRotationOfIntegerArray()
	{
		int [] arr= {12,34,65,98,43};
		for(int i=0;i<=2;i++)
		{
			int temp=arr[0];
			for(int j=0;j<arr.length-1;j++)
			{
				arr[j]=arr[j+1];
			}
			arr[arr.length-1]=temp;
		}
		System.out.println(Arrays.toString(arr));
	}
	
	@Test
	public void shiftZerosToLeftSide_Array()
	{
		int [] arr= {0,54,34,0,98,0,123};
		int [] abb=new int[arr.length];
		int index=abb.length-1;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]!=0)
			{
				abb[index--]=arr[i];
			}
		}
		System.out.println(Arrays.toString(abb));
	}
	@Test
	public void sumOfTwoArray()
	{
		int[]arr= {1,12,23,45};
		int[]abb= {12,23,46};
		int max=Math.max(arr.length, abb.length);
		int[]sum=new int[max];
		for(int i=0;i<sum.length;i++)
		{
			if(i<arr.length)
			{
				sum[i]=sum[i]+arr[i];
			}
			if(i<abb.length)
			{
				sum[i]=sum[i]+abb[i];
			}
		}
		System.out.println(Arrays.toString(sum));
	}
	
	@Test
	public void getPositionOfDuplicateElements()
	{
		int [] arr= {11,12,13,11,12,14,13,11,12};
		LinkedHashMap<Integer, ArrayList>mp=new LinkedHashMap<>();
		for(int i=0;i<arr.length;i++)
		{
			if(mp.containsKey(arr[i]))
			{
				mp.get(arr[i]).add(i);
			}
			else
			{
				mp.put(arr[i],new ArrayList());
			}
		}
		for(Entry<Integer,ArrayList>entry:mp.entrySet())
		{
			if(entry.getValue().size()>0)
			{
				Integer key = entry.getKey();
				ArrayList value = entry.getValue();
				System.out.println(key+":"+value);
//				System.out.println(entry);
			}
			
		}
	}
	
	@Test
	public void getCombinationSetMatchingWithTargetSum_Array()
	{
		int [] arr= {12,13,14,11,11,14,2,23,13};
		LinkedHashSet set=new LinkedHashSet();
		int targetSum=25;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]+arr[j]==targetSum)
				{
					String pair = arr[i]>arr[j]?"("+arr[j]+","+arr[i]+")":"("+arr[i]+","+arr[j]+")";
				    set.add(pair);
				}
			}
		}
		System.out.println(set);
	}

}
