import java.util.*;
public class Arrays {

    int largestelement(int arr[]){   //O(n) solution
        int largest=arr[0];
        for(int i=0;i<arr.length;i++){
            if (largest<arr[i]) {
                largest=arr[i];
            }
        }
        return largest;
    }
    int secondlargestelement(int arr[]){
        int largest=arr[0],  secondlargest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(largest<arr[i]){
                secondlargest=largest;
                largest=arr[i];
            }
            else if(arr[i]<largest &&  arr[i]>secondlargest){
                secondlargest=arr[i];
            }
        }
        return secondlargest;

    }
    int longestsubarray(int[] arr,long k){  //longest subarray length with the positive numbers and sum=k
        // it is best for positves and negatives too

      
       int n=arr.length;
       Map<Long,Integer> map=new HashMap<>();
       long sum=0;
       int maxlen=0;
       for(int i=0;i<n;i++){
        sum=sum+arr[i];   // calc sum
        if(sum==k){
            maxlen=Math.max(maxlen, i+1);   //calc max len for subarray
        }
        long rem=sum-k;                   
        if(map.containsKey(rem)){
            int len=i-map.get(rem);
            maxlen=Math.max(maxlen, len);
        }
        if(!map.containsKey(rem)){
            map.put(sum, i);
        }
       }

       return maxlen;
    }
    int longestsubarraylen(int[] arr,long k){
        int maxlen=0;
        int left=0,right=0;
        long sum=arr[0];
        int n=arr.length;
        while(right<n){
           while(left<=right && sum>k){
            sum=sum-arr[left];
            left++;
           }
           if(sum==k){
            maxlen=Math.max(maxlen, right-left+1);
           }
           right++;
           if(right<n){
            sum=sum+arr[right];
           }
          }
        return maxlen;
    }
    public static void main(String[] args) {
        int arr[] ={1,2,1,6,2,9,1,1,1,2,3,4};
        long k=3;
        Arrays obj=new Arrays();
        int ans=obj.longestsubarraylen(arr, k);
        System.out.println(ans);
    }
}
