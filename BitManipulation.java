import java.util.*;

public class BitManipulation {

    public String binaryconversion(int n) {
        if (n == 0) return "0"; 

        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            if (n % 2 == 0) {
                sb.append('0');  
            } else {
                sb.append('1'); 
            }
            n = n / 2;  
        }
        
        return sb.reverse().toString();  
    }
    public int binarytodecimal(String s){
        int num=0;
        int power2=1;
        for(int i=s.length()-1;i>=0;i--){
           if(s.charAt(i)=='1'){
            num=num+power2;
           }
           power2=power2*2;
        }
        return num;
    }
    public int[] swapnum(int a , int b){
        a=a^b;
        b=a^b;
        a=a^b;
        return new int[] {a,b};
    }
    boolean isset(int num,int i){  //checks ith bit is set or not i.e. if ith bit is 1 or not
        if((num & 1<<i )!=0){
            return true;
        }
        else return false;
    }
    int setbit(int num,int i){  // sets ith bit to 1
        num=(num | 1<<i);
        return num;
    }
    int clearbit(int num,int i){
        num=(num & ~(1<<i));
        return num;
    }
    int togglebit(int num,int i){  // zero to one and vice-versa
        num=num^(1<<i);
        return num;
    }
    int removelastsetbit(int num){  //rightmost bit 
        num=num&(num-1);
        return num;
    }
    boolean powerof2(int num){
        if((num & (num-1))==0){
            return true;
        }
        else{
            return false;
        }
    }
    int minbitflips(int start,int goal){
        int count=0;
        int num=start^goal;
        while(num!=0){
          num=num&(num-1);
          count++;
        }
        return count;
    }
    List<List<Integer>> numofsubsets(int[] nums){
        int n=nums.length;
        List<List<Integer>> ans=new ArrayList<>();

        for(int num=0;num<(1<<n);num++){
            List<Integer> list=new ArrayList<>();
            for(int i=0;i<n;i++){
                if((num&(1<<n))!=0){
                    list.add(nums[i]);
                }
            }
            ans.add(list);
        }

        return ans;
    }

    public static void main(String[] args) {
      BitManipulation obj = new BitManipulation();
      //System.out.println(obj.clearbit(13, 2));
      // System.out.println(obj.isset(13, 2));
       /*  String x = obj.binaryconversion(16);
        int y=obj.binarytodecimal("10000");
        System.out.println(y); 
        int a=5,b=6;
        int[] arr=new int[2];
        arr=obj.swapnum(a, b);
        System.out.println(arr[0]); */
    }
}
