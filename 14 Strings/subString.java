public class subString {

    public static String printSubString(String str,int si,int ei){
        String output = "";
        for(int i=si;i<ei;i++){
            output += str.charAt(i); 
        }
        return output;
    }
    public static void main(String[] args) {
        String str = "HelloWould";
        int si = 2;
        int ei = 5;
        System.out.println(str.substring(0,5));  //this is inbuild feature in java
        // System.out.println(printSubString(str,si,ei));
    }
}
