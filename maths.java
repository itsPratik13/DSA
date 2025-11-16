import java.util.ArrayList;

public class maths {
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int c = 2; c * c <= n; c++) {
            if (n % c == 0) {
                return false;
            }
        }
        return true;
    }

    static void sieve(int n, boolean[] primes) { /* time complexity= O(n*log(logn)) */
        for (int i = 2; i * i <= n; i++) {
            if (!primes[i]) {
                for (int j = i * i; j <= n; j += i) {
                    primes[j] = true; // Mark non-prime numbers
                }
            }
        }
        System.out.println("Prime numbers up to " + n + ":");
        for (int i = 2; i <= n; i++) {
            if (!primes[i]) {
                System.out.print(i + " ");
            }
        }
        System.out.println(); // New line after printing all primes
    }
    static double binarysearchsqrt(int n,int p){  /* p=precision */
     int s=0,e=n;
     double root=0.0;
     while(s<=e){
        int m=s+(e-s)/2;
        if(m*m ==n){
            root=m;
            return root;
        }
        if(m*m>n){
            e=m-1;
        }
        else{
            s=m+1;
        }
        double incr=0.1;
        for(int i=0;i<p;i++){
           while(root*root<=n){
            root=root+incr;
           }
           root=root-incr;
           incr=incr/10;
        }
     }
     return root;
    }
    static double newtonsqrt(double n){
      double x=n;
      double root;
      while(true){
         root=0.5*(x+n/x);
        if(Math.abs(root-x)<0.5){
            break;
        }
        x=root;
        
      }
      return root;
    }
    static void factors(int n){ //O(n)
        for(int i=1;i<=n;i++){
            if(n%i==0){
                System.out.print(i + " ");
            }
        }
    }
    static void factors2(int n){
        for(int i=1;i<=Math.sqrt(n);i++){
            if(n%i==0){
                if(n/i==i){
                    System.out.print(i);
                }
                else{
                    System.out.print(i+ " "+ n/i+" ");
                }
                
            }
        }
    }
    static void factors3(int n) {
        ArrayList<Integer> list = new ArrayList<>();
    
        
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) { 
                if (n / i == i) {  
                    System.out.print(i + " ");
                } else {  
                    System.out.print(i + " ");
                    list.add(n / i);
                }
            }
        }
    
        // Print the second set of factors (larger ones) in reverse order
        for (int j = list.size() - 1; j >= 0; j--) {
            System.out.print(list.get(j) + " ");
        }
    }
    static int gcd(int a,int b){
        if(a==0){
            return b;
        }
        return gcd(b%a, a);
    }
    static int lcm(int a,int b){
        return a*b/gcd(a, b);
    }

 public static void main(String[] args) {
       // int n = 20;
        //boolean[] primes = new boolean[n + 1]; // Initialize array with false
        //sieve(n, primes);
        //System.out.println(binarysearchsqrt(40, 3));
        //System.out.println(newtonsqrt(40));
        //factors3(20);
        System.out.println(lcm(10, 20));
    }
}
