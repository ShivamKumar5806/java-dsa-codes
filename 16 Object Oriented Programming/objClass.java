// public class objClass {
//     public static void main(String[] args) {
//         pen p1 = new pen(); // this is pen object;
//         p1.setColor("blue");
//         System.out.println(p1.color);
//         p1.setTip(5);
//         System.out.println(p1.tip);
        
//     }
// }
// final class pen {
//     String color;
//     int tip;

//     void setColor(String newColor){
//         color = newColor;
//     }
//     void setTip(int newTip){
//         tip = newTip;
//     }
// }
// class student{
//     String name;
//     int age;
//     float persentage;

//     void calcPersentage(int math, int english, int physics){
//         persentage = ( math*english*physics )/3;
//     }

// }
// int arr

class Area {

    // Method to calculate area of rectangle
    public double calculate(double length, double width) {
        return length * width;
    }

    // Method to calculate area of circle
    public double calculate(double radius) {
        return Math.PI * radius * radius;
    }
}
  public class objClass {
      public static void main(String[] args) {
        Area area = new Area();
        System.out.println(area.calculate(5, 4));
        System.out.println(area.calculate(7));
        
      }
  }