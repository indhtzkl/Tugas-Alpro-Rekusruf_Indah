import java.util.Scanner;

public class FibonacciRecursiveSum {

    
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        } else {
            
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

   
    public static int sumFibonacci(int n) {
        if (n <= 0) {
            return 0; 
        } else {
           
            return fibonacci(n) + sumFibonacci(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Jumlah deret fibonacci (N) : ");
        int N = input.nextInt();
        if (N < 0) {
            System.out.println("Input tidak valid. Jumlah deret harus non-negatif.");
            input.close();
            return;
        }

        System.out.print("Deret Fibonacci : ");

        
        int totalSum = 0;
        for (int i = 0; i < N; i++) {
            int fibValue = fibonacci(i);
            System.out.print(fibValue);
            
            totalSum += fibValue;

            if (i < N - 1) {
                System.out.print(" + ");
            }
        }
        
        System.out.println(" = " + totalSum);
        input.close();
    }
}
