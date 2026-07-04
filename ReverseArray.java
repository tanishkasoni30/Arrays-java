import java.util.ArrayList;
class ReverseArray{
	public static void main(String[]args){
		int [] arr = {2,3,4,5,6};
ArrayList<Integer> list = new ArrayList<>();


		for(int i = arr.length-1 ;i>=0;i--){
			// System.out.println(arr[i]);
			list.add(arr[i]);


		}
		System.out.println(list);
	}
}