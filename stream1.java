package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class stream1 {

    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println(evenNumbers);

        List<String> names = Arrays.asList( "rohann" , "shhyam" , "karan");
       List<String> uppernames = names.stream()
               .map(String::toUpperCase)
               .collect(Collectors.toList());

        System.out.println(names);
    }
    
}
