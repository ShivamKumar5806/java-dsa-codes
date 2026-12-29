import java.util.*;
public class binomialCo {
    public static int fact(int n) {
        int f = 1;
        for(int i=1;i<=n;i++){
            f = f*i;
        }
        return f;
    }
    public static int binCoeff(int n, int r){
        int fact_n = fact(n);
        int fact_r = fact(r);
        int fact_nmr = fact(n-r);
        int binCoeff = fact_n/(fact_r*fact_nmr);
        return binCoeff; 
    }
    public static void main(String[] args) {
        int n ,r;
        Scanner sc = new Scanner(System.in);
        System.out.print("enter n : ");
        n = sc.nextInt();
        System.out.print("enter r : ");
        r = sc.nextInt();

        int ans = binCoeff(n, r);
        System.out.print("binomial coefficient is : "+ans);
    }
}
