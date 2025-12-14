import java.util.*;
class Fibonacci{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to find its Fibonacci:");
        int n = sc.nextInt();
        int arr[]=new int[n+1];
        Arrays.fill(arr, -1);
        arr[0]=0;
        arr[1]=1;
        int ans = fibonacci(n,arr);
        
        System.out.println("Fibonacci number at position " + n + " is: " + arr[n]);
    }

    public static int fibonacci(int n, int arr[]){
        if (n <= 1) {
            return n;
        }
        if(arr[n]!=-1){
            return arr[n];
        }
        int left = fibonacci(n - 1, arr);
        int right = fibonacci(n - 2, arr);
        arr[n] = left + right;
        return arr[n];
        
    }
}