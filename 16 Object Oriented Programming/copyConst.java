
import javax.sound.sampled.SourceDataLine;

// class student{
//     String name;

//     student(String myName){
//         name = myName;
//     }

//     student(student s){
//         name = s.name; 
//     }
//     void display(){
//         System.out.println(name);;
//     }
// }

// public class copyConst {
//     public static void main(String[] args){
//         student s = new student("shivam");
//         s.display();
//     }
// }

// class multiplication{
//     int multi(int a, int b){
//         return a*b;
//     }
//     int multi(int a, int b, int c){
//         return a*b*c;
//     }
//     double multi(double a, double b){
//         return a*b;
//     }

// }

// public class copyConst {
//     public static void main(String[] args){
//         multiplication m = new multiplication();
//         System.out.println(m.multi(4, 5));
//         System.out.println(m.multi(4, 5, 7));
//         System.out.println(m.multi(4.5, 5.7));
//     }
// }

// class animal{
//     void sound(){
//         System.out.println("animal makes sound");
//     }
// }
// class dog extends animal{
//     void sound(){
//         System.out.println("dog makes sound");
//     }
// }

// class cat extends animal{
//     void sound(){
//         System.out.println("cat makes sound");
//     }
// }

// public class copyConst {
//     public static void main(String[] args){
//         animal a = new animal();
//         a.sound();
//         animal c = new cat();
//         c.sound();
//     }
// }

class myThread extends Thread{
    public void run(){
        System.out.println("thread is runing...");
    }
    try{
        System.out.println("thread is going to sleep for 2 second");
        Thread.sleep(2000);
    }
    Catch(EntturuptEnception e){
        System.out.println("thread has inturupt issu");
    }
    System.out.println("thread is terminated");
}