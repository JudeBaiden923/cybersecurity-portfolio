import java.util.Arrays;
import java.util.Random;

public class Homework4 {
    public static void main(String[] args) {
        // Part 1: Integer wrapper class
        Random random = new Random();
        Integer value = Integer.valueOf(random.nextInt(11) + 10);
        System.out.println("As a double: " + value.doubleValue());
        System.out.println("As a long: " + value.longValue());
        System.out.println("Binary 11000 in decimal: " + Integer.parseInt("11000", 2));

        // Part 2: String class
        String sentence = "I Love Learning Java";
        System.out.println(sentence.substring(sentence.indexOf("Java")));

        String delimitedSentence = "I#Love$Learning:Java";
        System.out.println("Strings are equal: " + sentence.equals(delimitedSentence));
        String[] words = delimitedSentence.split("[#$:]");
        System.out.println(Arrays.toString(words));

        // Part 3: StringBuilder class
        StringBuilder school = new StringBuilder("Kean University New Jersey");
        System.out.println("Index of U: " + school.indexOf("U"));
        school.insert(0, "Study at ");
        school.append('!');
        System.out.println(school);
    }
}
