

class SortArray{
	public static void main(String[] args) {
		int [] arr = {5,6,3,1,2};

		for(int start = 0; start<arr.length-1;start++)
		{
			for(int end = start+1; end<arr.length;end++)
			{
                 if(arr[start]>arr[end])
				{
					int temp  =  arr[start];
					 arr[start] = arr[end];
					 arr[end]= temp;
				} 
			}
		}
		 for (int i = 0; i < arr.length; i++) 
		{
            System.out.print(arr[i] + " ");
        }
	}
}