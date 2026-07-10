// convert  the array into groups 3
// 1,2,3,4,5,6,7,8
// 3,2,1,6,5,4,8,7

public class ReverseArrayGroups {
	public static void main(String []args){
		int [] arr= {1,2,3,4,5,6,7};
		int k= 3;

		for(int i = 0 ; i<arr.length;i=i+k){
			int start = i;
			int end = i+k-1;

			if(end>arr.length){
				end= arr.length-1;

			}

			while(start<end){
				int temp = arr[start];
				arr[start]= arr[end];
				arr[end]= temp ;

				start++;
				end--;

			}

		}
		for(int i = 0 ; i<arr.length;i++){
			System.out.println(arr[i]+" ");

		}
	}
}
