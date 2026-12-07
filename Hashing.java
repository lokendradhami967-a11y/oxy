import java.util.*;

public class Hashing {
    public static void main(String[] args) {
    //     HashSet<Integer> set = new HashSet<>();

    //     set.add(1);
    //     set.add(2);
    //     set.add(3);
    //     if(set.contains(1)){
    //         System.out.println("set contains one");
    //     }
    //     if(!set.contains(5)){
    //         System.out.println("set dosenot contains");
    //     }


    //     set.remove(1);
    //     if(!set.contains(1)){
    //         System.out.println("dose not contain");
    //     }
    //    int n = set.size();
    //    System.out.println(n);
    //    System.out.println(set);

    //    Iterator it  = set.iterator();
    //    while (it.hasNext()) { 
    //     System.out.println(it.next());
           
    //    }

    HashMap<String,Integer> map = new HashMap<>();
    map.put("India", 1);
    map.put("Indonesia", 2);
    map.put("Japan",3);
    // System.out.println(map);
    // if(map.containsKey("India")){
    //     System.out.println("it is  contain");
    // }
    // else{
    //     System.out.println("it dose not contain");
    // }

    // System.out.println(map.get("India"));
    // for(Map.Entry<String,Integer>e:map.entrySet()){
    //     System.out.println(e.getKey());
    //     System.out.println(e.getValue());
    // }
    Set<String>keys = map.keySet();
    for( String kys:keys){
        System.out.println(kys);

    }

    
}

}