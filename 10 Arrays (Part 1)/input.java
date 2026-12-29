import java.util.Scanner;

public class input {
    public static void main(String[] args){
        int marks[] = new int[10];
        System.out.println("enter your marks : ");
        Scanner sc = new Scanner(System.in);
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[1] = sc.nextInt();
        System.out.println("math :"+marks[0]);
        System.out.println("phy :"+marks[0]);
        System.out.println("chem :"+marks[0]);
    }
}
