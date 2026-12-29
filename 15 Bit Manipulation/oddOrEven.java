public class oddOrEven{
    public static void checkNum(int num){
        if((num & 1)==0){
            System.out.println("the number is even number");
        }
        else{
            System.out.println("the number is odd number");
        }
    }
    public static void main(String[] args){
        for(int i=0;i<5;i++){
            checkNum(i);
        }
        checkNum(9);
    }
}