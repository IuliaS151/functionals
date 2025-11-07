package homework;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task5 {
    public static void main(String[] args) {
        Map<String, List<String>> people = new HashMap<>();
        people.put("John", Arrays.asList("555-1123","s","555-3389","a"));
        people.put("Mary", Arrays.asList("555-2243","z","555-5264"));
        people.put("Steve", Arrays.asList("555-6654","555-3242","d"));

        people.forEach((s, list) -> {
            System.out.println(s + " " + list);
        });

        List<String> letters = people.values().stream()
                .flatMap(List::stream)
                .filter(s -> s.length() == 1)
                .toList();

        System.out.println(letters);
    }
}
