import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class FindDuplicates {

    public static List<Integer> findDuplicatesNestedLoops(List<Integer> l) {
        List<Integer> duplicates = new ArrayList<>();
        for (int i = 0; i < l.size(); i++) {
            int current = l.get(i);
            boolean isDuplicate = false;
            for (int j = i + 1; j < l.size(); j++) {
                if (current == l.get(j)) {
                    isDuplicate = true;
                    break;
                }
            }
            if (isDuplicate && !duplicates.contains(current)) {
                duplicates.add(current);
            }
        }
        return duplicates;
    }

    public static List<Integer> findDuplicatesMap(List<Integer> l) {
        HashMap<Integer, Integer> countMap = new HashMap<>();
        List<Integer> duplicates = new ArrayList<>();
        for (int num : l) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }
        for (int key : countMap.keySet()) {
            if (countMap.get(key) > 1) {
                duplicates.add(key);
            }
        }
        return duplicates;
    }

    public static void main(String[] args) {
        List<Integer> sample1 = new ArrayList<>(Arrays.asList(3, 7, 5, 6, 7, 4, 8, 5, 7, 66));
        List<Integer> sample2 = new ArrayList<>(Arrays.asList(3, 5, 6, 4, 4, 5, 66, 6, 7, 6));
        List<Integer> sample3 = new ArrayList<>(Arrays.asList(3, 0, 5, 1, 0));
        List<Integer> sample4 = new ArrayList<>(Arrays.asList(3));

        System.out.println("Sample 1 (Nested): " + findDuplicatesNestedLoops(sample1));
        System.out.println("Sample 2 (Nested): " + findDuplicatesNestedLoops(sample2));
        System.out.println("Sample 3 (Nested): " + findDuplicatesNestedLoops(sample3));
        System.out.println("Sample 4 (Nested): " + findDuplicatesNestedLoops(sample4));

        System.out.println("Sample 1 (Map): " + findDuplicatesMap(sample1));
        System.out.println("Sample 2 (Map): " + findDuplicatesMap(sample2));
        System.out.println("Sample 3 (Map): " + findDuplicatesMap(sample3));
        System.out.println("Sample 4 (Map): " + findDuplicatesMap(sample4));
    }
}
