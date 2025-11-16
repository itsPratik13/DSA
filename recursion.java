/*break it down inot smaller problems
 * use base condition of answers we know of, ex: fib(0,1)
 * write recurrence relation if needed
 * draw recurrence tree
 */
public class recursion {
    static int sum=0;
    public static void main(String[] args) {
       // System.out.println(fibonacci(7));
       //func(5);
       //funcrev(5);
      // System.out.println(fact(0));
     // System.out.println(sum(5));
     //System.out.println(sumofdigits(1342));
     // System.out.println(prodofdigits(505));
       /*  revdigits(1234);
       System.out.println(sum);*/
       //System.out.println(revdigits2(1234));
       //System.out.println(palindromenum(1221));
       //System.out.println(numofzero(1002));
     
     }
     static int fibonacci(int n){
        //base condition
        if(n<2){
            return n;
        }
        return fibonacci(n-1)+fibonacci(n-2);
     }
     static void func(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        func(n-1);
     }
     static void funcrev(int n){
        if(n<=1){
            return;
        }
       /*imagine a stack and n=3
        * n=3 push,
        n=2 push,
        n=1 push,
        n=0  stop
        now pop thus the o/p will be  n=1 ->n=2->n=3
        */
        funcrev(n-1);                    
        System.out.println(n);
     }
     static int fact(int n){  // make recurrence relation relationship
        // n!=n*fact(n-1)  ---> (n-1)!= (n-1)*fact(n-2)
        if(n==0){
            return 1;
        }
         return n*fact(n-1);
        
     }
     static int sum(int n){
        if(n==0){
            return 0;
        }
        return n+sum(n-1);
     }
     static int sumofdigits(int n){
        if(n==0){
            return 0;
        }
        return (n%10)+sumofdigits(n/10);
     }
     static int prodofdigits(int n){
        if(n%10==n){  // handles case where number is single digit
            return n;
        }
        return (n%10)*prodofdigits(n/10);
     }
     static void revdigits(int n){
        if(n==0){
            return ;
        }
        int rem=n%10;
        sum=sum*10+rem;
        revdigits(n/10);
     }
     static int revdigits2(int n){
        int digits=(int)(Math.log10(n)+1); //gets digits present int the number
        return helper(n,digits); //helper function  to reverse
     }
     static int helper(int n,int digits){
         if(n%10==n){
            return n;
         }
         int rem=n%10;
         return rem*(int)Math.pow(10, digits-1) +helper(n/10, digits-1);
     }
     static boolean palindromenum(int n){
        int revnum=revdigits2(n);
        return n==revnum;
        }
     static int numofzero(int n){                  //important!!!!!
         return helper2(n, 0);
     } 
    static int helper2(int n,int count){
        if(n==0){
            return count;
        }
        int rem=n%10;
        if(rem==0){
            return helper2(n/10, count+1);
        }
        return helper2(n/10, count);
     }  
          

   
}

