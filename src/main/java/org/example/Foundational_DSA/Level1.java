package org.example.Foundational_DSA;

public class Level1 {
    // Q1 Count digits
    static int digits(int number){
        int count=0;
           while(number>0){
               number=number/10;
               count++;
           }
           return count;
    }
    // Q2 Reverse Number
    static int reverse(int n){
        int res=0;
        int sum=0;
        while (n!=0){
            res=n%10;
            sum=res+sum*10;

            n=n/10;

        }
        return sum;
    }
    // Q3 Sum of digits
    static int sum_of(int n){
        int res=0;
        int sum=0;
        while (n!=0){
            res=n%10;
            sum=res+sum;

            n=n/10;

        }
        return sum;
    }

    public static void main(String[] args) {
       int number=9001111;
       int res=sum_of(number);
       System.out.println(res);

    }
}
