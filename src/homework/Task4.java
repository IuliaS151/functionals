package homework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Task4 {
    public static void main(String[] args) {
        System.out.println("Concatenate 3 arrays into one: ");
        List<Integer> list1 = Arrays.asList(1,2,3);
        List<Integer> list2 = Arrays.asList(4,5,6);
        List<Integer> list3 = Arrays.asList(7,8,9);

        System.out.println(list1 + "\n" + list2 + "\n" + list3);

        List<Integer> resultList = Stream.of(list1,list2,list3)
                .flatMap(List::stream)
                .toList();

        System.out.println("Concatenation of lists " + resultList);

        String[][] dataArray = new String[][]{{"a", "b"}, {"c", "d"}, {"e", "f"}, {"g", "h"}};
        System.out.println("Combine into 1 String: " + Arrays.deepToString(dataArray));

        String combinedArrays = Arrays.stream(dataArray)
                .flatMap(Arrays::stream)
                .collect(Collectors.joining());

        List<String> combinedList = Arrays.stream(dataArray)
                .flatMap(Arrays::stream)
                .toList();

        System.out.println("Combined into 1 String: " + combinedArrays);
        System.out.println("Combined into 1 List<String>: " + combinedList);

        ArrayList<Integer> numbersList = new ArrayList<>(Arrays.asList(1, 1, 2, 3, 3, 3, 4, 5, 6, 6, 6, 7));
        ArrayList<Integer> numberListWithoutDuplicates = numbersList.stream()
                .distinct()
                .collect(Collectors.toCollection(ArrayList::new));

        System.out.println("Remove duplicates: " + numbersList);
        System.out.println("Result: " + numberListWithoutDuplicates);
    }
}
