public class inheritence {
    public static void main(String[] args) {
        fish shark = new fish();
        shark.eat();
        shark.breathe();
        shark.swim();
    }
    
}
class animal{
    String color;

    void eat(){
        System.out.println("eat");
    }
    void breathe(){
        System.out.println("breathe");
    }

}

class fish extends animal{
    int fish;
    void swim(){
        System.out.println("fish is swiming");
    }
}
