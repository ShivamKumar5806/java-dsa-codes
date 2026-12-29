import java.util.*;
public class incomeTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int income, tax;
        System.out.print("enter your income : ");
        income = sc.nextInt();
        if(income<10000){
            System.out.println("0% tax");
        }
        else if(income>=10000 && income<=20000){
            tax = (income*20)/100;
            System.out.println("tax is : "+tax);
        }
        else{
            tax = (income*30)/100;
            System.out.println("tax is : "+tax);
        }

    }
}
