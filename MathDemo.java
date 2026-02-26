package week06;

public class MathDemo {
    public static int min(int a, int b){
        return (a < b) ? a : b;
    }

public static int max(int a, int b){
    return (a > b) ? a : b;
}

public static int sum(int[] args) {
        int total = 0;
        for (int num : args) {
            total += num;
        }
        return total;
    }

public static float mean(int[] args){
    return (float) sum(args) / args.length;
}
public static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    } 

} 


