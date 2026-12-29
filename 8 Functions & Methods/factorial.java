import java.util.*;
public class factorial{
    public static int fact(int n, int f) {
        for(int i=1;i<=n;i++){
            f = f*i;
        }
        return f;
    }
    public static void main(String[] args) {
        int n ,f=1;
        Scanner sc = new Scanner(System.in);
        System.out.print("enter any number : ");
        n = sc.nextInt();
        int ans = fact(n, f);
        System.out.println("factorial of the number : "+ans);
    }
}