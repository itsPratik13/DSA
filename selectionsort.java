public class selectionsort {

    static void selectionsort(int[] arr){
        for(int i=0;i<arr.length;i++){
            int last=arr.length-i-1;
            int max=getmaxindex(arr,0,last);
            swap(arr, max, last);
        }
    }
    static void swap(int[] arr,int first,int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=arr[temp];

    }
    private static int getmaxindex(int[] arr,int start,int end){
     int max=start;
     for(int i=start;i<=end;i++){
        if(arr[max]<arr[i]){
            max=i;
        }
     }
     return max;
    }
    public static void main(String[] args) {
        int[] arr={1,3,42};
        selectionsort(arr);
        System.out.println(arr);
        
    }
    
}
