package homework;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Task2 {
    public static void main(String[] args) {
        int[] intArry = new int[10];
        for (int i = 0; i < 10; i++) {
            intArry[i] = i;
        }
        System.out.println(Arrays.toString(intArry));

        //Repeat the same as in task 3 but collect all the elements in Array [];
        System.out.println("collect all the elements in Array []");
        /*Integer[] arr = intArry.toArray(Integer[]::new);
        System.out.println(Arrays.toString(arr));*/

        // filter values, keep those that start with "c",
        // convert all values, convert to uppercase,
        // sort in Descending order
        System.out.println("Filter List, convert to uppercase,descending sort");
        List<String> myList = Arrays.asList("a1", "a2", "b1", "c2", "c1");
        List<String> myfilteredList = myList.stream()
                .filter(el -> el.startsWith("c"))
                .map(String::toUpperCase)
                .sorted(Comparator.reverseOrder())
                .toList();

        System.out.println(myfilteredList);
    }
}
