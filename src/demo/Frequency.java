package demo;
import java.util.*;
public class Frequency {
	public static void main(String[] args) {

        int a[] = {3, 1, 3, 2, 1, 3, 4};

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < a.length; i++) {

            map.put(a[i], map.getOrDefault(a[i], 0) + 1);

        }

        for(Integer key : map.keySet()) {
            System.out.println(key + " -> " + map.get(key));
        }
    }
}
