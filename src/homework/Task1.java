package homework;

import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

public class Task1 {
    public static void main(String[] args) {
        Stream<Integer> stream = Stream.of(1,2,3,4,5,6,7,8,9);

        System.out.println("Showing in console Stream<Integer> stream:");
        stream.forEach(System.out::println);

        System.out.println("Generating 20 random numbers and collect them in List:");
        List<Integer> listOfRandomNum = Stream.generate(new Random()::nextInt)
                .limit(20)
                .toList();

        listOfRandomNum.forEach(System.out::println);
        Stream<Integer> streamOfList = listOfRandomNum.stream();
        List<Integer> onlyEvens = streamOfList.filter(e -> e % 2 == 0).toList();
        System.out.println(onlyEvens);

    }
}
