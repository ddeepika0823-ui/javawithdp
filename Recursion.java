public class Recursion {

    static int fact(int n){
        if(n == 0)
            return 1;
        return n * fact(n - 1);
    }

    static int fib(int n){
        if(n == 0)
            return 0;
        if(n == 1)
            return 1;
        return fib(n - 1) + fib(n - 2);
    }

    static int trib(int n){
        if(n == 0)
            return 0;
        if(n == 1 || n == 2)
            return 1;
        return trib(n - 1) + trib(n - 2) + trib(n - 3);
    }

    public static void main(String[] args){
        int a = fact(5);
        int b = fib(5);
        int c = trib(5);

        System.out.println("Factorial: " + a);
        System.out.println("Fibonacci: " + b);
        System.out.println("Tribonacci: " + c);
    }
}