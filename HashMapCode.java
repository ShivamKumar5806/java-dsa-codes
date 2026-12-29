
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapCode {
    public static void main(String[] args) {
        HashMap <Integer,String> Map = new HashMap<Integer,String>();
        // adding value in map.
        Map.put(01, "shivam");
        Map.put(02, "rohan");
        Map.put(03, "value");
        Map.put(04, "value");

        // accessing the value using keys.
        // System.out.println(Map.get(1));

        // for chacking that key 2 is exist or not in map.
        // System.out.println(Map.containsKey(2));

        //after this line all keys of Map are in keys and duplicate value are not pass in keys, it can print only keys
        // Set<Integer> keys = Map.keySet();  
        // for(int i : keys){
        //     System.out.println(Map.get((i)));
        // }
       
        // you can also write like this, it can print only keys
        for(int i : Map.keySet()){
            System.out.println(Map.get(i));
        }

        // this method is using to print key and value both in loop.
        Set<Map.Entry<Integer,String>> entries = Map.entrySet();
        for(Map.Entry<Integer, String> entey : entries){
            System.out.println(entey.getKey()+" "+entey.getValue());
        }
        // printing all keys and value of map.
        // System.out.println(Map);
    }
}
