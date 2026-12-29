import java.util.*;
public class parameters {
    public static void calculateSun(int a, int b){
        int sum = a+b;
        System.out.println("sum of two numbers : "+sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter 1st number : ");
        int a = sc.nextInt();
        System.out.print("enter 2st number : ");
        int b = sc.nextInt();
        calculateSun(a, b);

    }
}
