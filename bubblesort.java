import java.lang.reflect.Array;
import java.util.Arrays;

public class bubblesort {
    public  static  void bsort(int[] arr){
        boolean swap=false;
        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length-1;j++){
                if(arr[j]<arr[j-1]){
                     int temp=arr[j];
                     arr[j]=arr[j-1];
                     arr[j-1]=temp;
                     swap=true;
                }
            }
            if(!swap){
                break;
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        bsort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
