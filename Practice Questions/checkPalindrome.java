public class checkPalindrome {
    public static void main(String[] args) {  
        String str = "level";
        String newStr = "";
        for(int i=str.length()-1; i>= 0; i--){
            newStr = newStr + str.charAt(i);
        }
        if(str.equals(newStr)){
            System.out.println("string is a palindrome");
        }
        else{
            System.out.println("string is not a palindrome");
        }
    }


}
