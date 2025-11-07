package homework;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Task3 {
    public static void main(String[] args) {
        List<String> memberNames = new ArrayList<>();
        memberNames.add("Amitabh");
        memberNames.add("Shekhar");
        memberNames.add("Aman");
        memberNames.add("Rahul");
        memberNames.add("Shahrukh");
        memberNames.add("Abibaba");
        memberNames.add("Salman");
        memberNames.add("Yana");
        memberNames.add("Lokesh");
        memberNames.add("Lola");

        System.out.println("a) Display names that start with ‘A’ and have length > 5");
        memberNames.stream()
                .filter(name -> name.startsWith("A"))
                .filter(name -> name.length() > 5).forEach(System.out::println);

        System.out.println("b) Sort all names and display them in lower case on the screen");
        memberNames.stream()
                .map(String::toLowerCase)
                .sorted().forEach(System.out::println);

        System.out.println("allMatch for letter 'S'");

        boolean allMatchResult = memberNames.stream().allMatch(name -> name.contains("s"));
        System.out.println("All match result: " + allMatchResult);

        boolean anyMatchResult = memberNames.stream().anyMatch(name -> name.contains("A"));
        System.out.println("Any match result: " + anyMatchResult);

        boolean noneMatchResult = memberNames.stream().noneMatch(name -> name.contains("h"));
        System.out.println("None match result: " + noneMatchResult);

        System.out.println("Count the number of names starting with “A”: ");
        int namesStartedWithA = Math.toIntExact(memberNames.stream()
                .filter(name -> name.startsWith("A"))
                .count());
        System.out.println(namesStartedWithA);

        System.out.println("The first name starting with “L”: ");
        Optional<String> firstNameL = memberNames.stream()
                .filter(name -> name.startsWith("L"))
                .findFirst();
        firstNameL.ifPresent(System.out::println);
    }
}
