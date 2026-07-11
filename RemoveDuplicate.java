import java.util.ArrayList;

public class RemoveDuplicate {
	public static void main(String[] args) {
		int [] arr = {2,3,4,5,6,3,2};
ArrayList <Integer> list = new ArrayList<>();
		for(int i = 0 ; i<arr.length;i++)
		{
           boolean  count =true;
		   for(int j = 0 ; j<i;j++)
		   {
              if(arr[i]==arr[j])
				{
				  count = false;
				  break;
		     	}
		   }
		   if(count)
			{
			  list.add(arr[i]);
		    }
		}
		System.out.println(list);
	}
}
