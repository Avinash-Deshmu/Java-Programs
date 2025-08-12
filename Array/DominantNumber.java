import java.util.*;

public class DominantNumber {
    public static void main(String[] args) {
        int arr[] = { 10, 10, 10, 10, 20, 20, 20, 20, 30 };
        Map<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            if (hm.containsKey(arr[i])) {
                hm.put(arr[i], hm.get(arr[i]) + 1);
            } else {
                hm.put(arr[i], 1);
            }
        }
        List<Integer> l = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
            if (entry.getValue() > hm.size()) {
                l.add(entry.getKey());
            }
        }
        System.out.println(l);
    }
}