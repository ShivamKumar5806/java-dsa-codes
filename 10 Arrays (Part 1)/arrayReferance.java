


public class arrayReferance {

    public static void update(int marks[]) {
        for(int i=0;i<marks.length;i++){
            marks[i]=marks[i]+1;
            System.out.println("updated marks : "+marks[i]);
        }
        
    }
    public static void main(String[] args) {
        int marks[] = {87,47,59};
        update(marks);
        
        
    }
}
