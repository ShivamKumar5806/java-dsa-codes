import java.util.HashSet;
import java.util.Iterator;

public class HashSetCode {
    public static void main(String[] args) {
        // creating
        HashSet<Integer> set = new HashSet<>();

        //insert - add.
        set.add(4);
        set.add(2);
        set.add(5);
        set.add(2);
        set.add(1);
        set.add(5);
        set.add(3);

        // search - Contain.
        if(set.contains(4)){
            System.out.println("set contain 1");
        }
        if(!set.contains(2)){
            System.out.println("set don't contain 2");
        }
        // delete - remove.
        // set.remove(4);
        // set.remove(6);

        // size of set.
        System.out.println(set.size());

        // print elements of set
        System.out.println(set);

        //iterator in hashing
        Iterator it = set.iterator();

        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
