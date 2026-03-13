package org.example.Foundational_DSA;

public class Level2 {
   // Q1 palindrome number
    static boolean palindrome(int n) {
        if (n < 0) return false; // common convention: negatives are not palindromes

        int original = n;
        int reversed = 0;

        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }

        return reversed == original;
    }

    //Q2 products of digits
    static int product(int n){
        int ans=1;
        int res=1;
        while (n>0){
            res=n%10;
            ans=ans*res;
            n/=10;
        }
        return ans;
    }
    // prime number check
    static  boolean prime_check(int num){
        int num1=num;
        for (int i=2;i<num1;i++){
            if(num1%i==0){
                return false;
            }
        }
        return true;
    }
    // print divisors

    public class PrintDivisors {
        public static void main(String[] args) {
            int n = 36; // Example number
            printDivisors(n);
        }

        static void printDivisors(int n) {
            System.out.println("Divisors of " + n + ":");
            for (int i = 1; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    System.out.print(i + " ");
                    if (i != n / i) { // Avoid duplicate when i == n/i
                        System.out.print(n / i + " ");
                    }
                }
            }
        }
    }


    public static void main(String[] args) {
        boolean ans=palindrome(3113);
        System.out.println(ans);

        int ans1=product(23313199);
        System.out.println(ans1);

        boolean num=prime_check(710);
        System.out.println(num);



    }
}
