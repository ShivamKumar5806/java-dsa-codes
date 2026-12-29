import java.util.Scanner;

public class creationStr{
    public static void main(String[] args){
        char arr[] = {'a','b','c','d'};
        String str1 = "abcd";
        String str2 = new String("abcd");
        System.out.println(str1+","+str2);

        // take input from user
        Scanner sc = new Scanner(System.in);
        System.out.print("enter name : ");
        String name = sc.nextLine();
        System.out.println(name);

        // print length.
        String fullName = "shivam singh";
        System.out.println(fullName.length());

    }
}
