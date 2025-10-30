package io.java.practice;

import lombok.extern.slf4j.Slf4j;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
public class StreamsPractice {


    public static void main(String[] args) {

        //remove duplicate from list
        List<Integer> integerList = Arrays.asList(1, 1, 2, 3, 4, 5, 6, 7, 3, 2, 43, 5, 6, 4);
        Set<Integer> collect = integerList.stream()
                .collect(Collectors.toSet());
        //System.out.println(collect);

        //finding longest string from list
        //use max with Comparator comparingInt
        List<String> wordsString = Arrays.asList("apple", "banana", "egg");
        Optional<String> longestString = wordsString.stream()
                .max(Comparator.comparingInt(String::length));
        //System.out.println(longestString.get());


        //intersection
        //combine using stream.concat
        List<Integer> list1 = Arrays.asList(27, 26, 25);
        List<Integer> list2 = Arrays.asList(21, 45, 20);

        List<Integer> combinedList = Stream.concat(list1.stream(), list2.stream())
                .sorted()
                .collect(Collectors.toList());
        //System.out.println(combinedList);

        //find intersection of list
        //use filter on list 2
        List<Integer> list11 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list12 = Arrays.asList(4, 5, 6, 7, 8);

        List<Integer> interList = list11.stream()
                .filter(list12::contains)
                .collect(Collectors.toList());
        //System.out.println(interList);

        List<Integer> numList = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 6, 5);
        List<Integer> disList = numList.stream()
                .distinct()
                .collect(Collectors.toList());
        //System.out.println(disList);

        //filter even and square remaining and return list
        List<Integer> numList2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Integer> sqList = numList2.stream()
                .filter(num -> num % 2 != 0)
                .map(num -> num * num)
                .collect(Collectors.toList());
        //System.out.println(sqList);


        List<String> strList = Arrays.asList("apple", "banana", "aware", "cat", "dog");
        List<String> filterStringList = strList.stream()
                .map(String::toUpperCase)
                .filter(s -> !s.startsWith("A"))
                .sorted()
                .collect(Collectors.toList());
        //System.out.println(filterStringList);

        List<String> employeeList = Arrays.asList("Paras", "Shivani", "Yash", "Paras");
        List<String> sortedEmpList = employeeList.stream()
                .distinct()
                .map(String::toLowerCase)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        //System.out.println(sortedEmpList);

        List<Integer> intList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Map<Boolean, List<Integer>> filterMap = intList.stream()
                .collect(Collectors.groupingBy(n -> n % 2 == 0));
        //System.out.println(filterMap);

        List<String> words = Arrays.asList("Banana", "egg", "Python", "Umbrella", "apple");
        long countfowords = words.stream()
                .filter(wrd -> wrd.length() > 5)
                .count();
        //System.out.println(countfowords);

        List<Integer> integers = Arrays.asList(1, 32, 43, 121, 343, 3656, 2138);
        Optional<Integer> greaterValue = integers.stream()
                .sorted(Comparator.reverseOrder())
                .findFirst();
        //System.out.println(greaterValue.get());

        List<String> stringList = Arrays.asList("egg", "apple", "banana", "bear", "old");
        long wordsWithE = stringList.stream()
                .filter(s -> s.contains("e"))
                .count();
        //System.out.println(wordsWithE);

        List<String> stringList1 = Arrays.asList("egg", "apple", "banana", "bear", "old");
        String joined = stringList1.stream()
                .map(String::toUpperCase)
                .collect(Collectors.joining(","));
        //System.out.println(joined);

        List<Integer> oddEvenList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Optional<Integer> opInt = oddEvenList.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .reduce(Integer::sum);
        //System.out.println(opInt.get());

        List<String> stringList2 = Arrays.asList("egg", "apple", "banana", "bear", "old");
        Map<Integer, List<String>> strMap = stringList2.stream()
                .collect(Collectors.groupingBy(String::length));

        Map<Character, List<String>> chrtMap = stringList2.stream()
                .collect(Collectors.groupingBy(s -> s.charAt(0)));
        //System.out.println(chrtMap);

        //remvove empty string from array
        String[] input = {"Java", "", "Supports", "", "Stream"};

        String[] array = Arrays.stream(input)
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);
        //System.out.println(Arrays.toString(array));

        String input1 = "abc";
        String input2 = "adbce";

        int i = input1.charAt(0);
        int j = input2.charAt(0);


        //sort by salaries
        List<EmployeeDto> employees = Arrays.asList(
                new EmployeeDto(101, "Paras", 50000),
                new EmployeeDto(102, "Shivani", 30000),
                new EmployeeDto(103, "Yash", 20000)
        );
        List<EmployeeDto> collect1 = employees.stream()
                .sorted(Comparator.comparing(EmployeeDto::getName))
                .toList();
        //System.out.println(collect1);

        //calculate avg age of person from list
        List<Person> personList = Arrays.asList(
                new Person(20, "Paras"),
                new Person(23, "Shivani"),
                new Person(21, "Yash")
        );

        double asDouble = personList.stream().mapToInt(Person::getAge).average().getAsDouble();
        //System.out.println(asDouble);

        //partition by even and odd
        List<Integer> integers1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 0);

        Map<Boolean, List<Integer>> collect2 = integers1.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        //System.out.println(collect2);

        //group list of words by length
        List<String> wordList = Arrays.asList("Paras", "Shivani", "yash", "Apple", "Banana", "eggs");
        Map<Integer, List<String>> collect3 = wordList.stream()
                .collect(Collectors.groupingBy(String::length));
        //System.out.println(collect3);

        //occurence of each element in stream
        List<Integer> integerList1 = Arrays.asList(1, 2, 3, 1, 2, 4, 5, 3, 2, 1, 5, 6, 7, 3, 5, 8, 6, 3, 5);
        Map<Integer, Long> collect4 = integerList1.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        //System.out.println(collect4);

        //group employees by department and avg salary
        List<Department> departmentList = Arrays.asList(
                new Department(1, "Paras", 50000, "It"),
                new Department(1, "Bob", 20000, "It"),
                new Department(1, "John", 21000, "Support"),
                new Department(1, "Shivani", 28000, "Client"),
                new Department(1, "Yash", 17000, "Operations"),
                new Department(1, "Jane", 34000, "It"),
                new Department(1, "Clive", 23000, "Support"),
                new Department(1, "Jhatu", 15000, "Clients"),
                new Department(1, "Chomu", 25000, "Hr")
        );

        Map<String, Double> collect5 = departmentList.stream()
                .collect(Collectors.groupingBy(Department::getDepartment,
                        Collectors.averagingDouble(Department::getSalary)));
        //System.out.println(collect5);

        List<Department> collect6 = departmentList.stream()
                .sorted(Comparator.comparing(Department::getName))
                .collect(Collectors.toList());
        //System.out.println(collect6);

        List<TransactionsDto> transactionsDtoList = Arrays.asList(
                new TransactionsDto(001, 3454),
                new TransactionsDto(002, 45456),
                new TransactionsDto(002, 56465),
                new TransactionsDto(001, 4854)
        );

        Map<Integer, List<TransactionsDto>> collect7 = transactionsDtoList.stream()
                .collect(Collectors.groupingBy(TransactionsDto::getUserId));
        //System.out.println(collect7);

        Map<String, Optional<Department>> collect8 = departmentList.stream()
                .collect(Collectors.groupingBy(Department::getDepartment,
                        Collectors.maxBy(Comparator.comparing(Department::getSalary))));
        //System.out.println(collect8);

        List<Map.Entry<String, Long>> collect9 = departmentList.stream()
                .collect(Collectors.groupingBy(Department::getDepartment,
                        Collectors.counting()))
                .entrySet().stream().filter(map -> map.getValue() > 2)
                .collect(Collectors.toList());

        //System.out.println(collect9);
        //System.out.println(collect10);

        Map.Entry<String, Double> stringDoubleEntry = departmentList.stream()
                .collect(Collectors.groupingBy(Department::getDepartment,
                        Collectors.averagingDouble(Department::getSalary)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();
        //System.out.println(stringDoubleEntry);

        //most frequent character in string
        String inputs = "banana";
        Map.Entry<Character, Long> characterLongEntry = inputs.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),
                        Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();
        //System.out.println(characterLongEntry);

        //first non repeating character in strnig
        String inputss = "swiss";
        Map.Entry<Character, Long> characterLongEntry1 = inputss.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()))
                .entrySet()
                .stream()
                .filter(map -> map.getValue() == 1)
                .findFirst()
                .orElseThrow();
        //System.out.println(characterLongEntry1);

        //second unique element
        List<Integer> numbers = Arrays.asList(11, 16, 8, 16, 27, 8, 11, 24, 27, 5);
        Integer i1 = numbers.stream()
                .distinct()
                .skip(1)
                .findFirst()
                .orElseThrow();

        List<String> wordsList = Arrays.asList("apple", "banana", "elephant", "orange", "umbrella", "cat");
//        String aeiou1 = wordsList.stream()
//                .filter(str -> str.matches("aeiou"))
//                .max(Comparator.comparingInt(String::length))
//                .orElseThrow();
//
//        System.out.println(aeiou1);

        List<Integer> numbersList = Arrays.asList(10, 15, 20, 25, 30, 35, 40);
        Map<Boolean, List<Integer>> collect10 = numbersList.stream()
                .collect(Collectors.groupingBy(num -> num % 2 == 0));

        List<String> wordsList1 = Arrays.asList("apple", "banana", "apricot", "blueberry", "cherry", "avocado");
        Map<Character, List<String>> collect11 = wordsList1.stream()
                .collect(Collectors.groupingBy(
                        word -> word.charAt(0)
                ));
        System.out.println(collect11);

        employees.stream()
                .filter(emp -> emp.getSalary() > 20000)
                .mapToDouble(EmployeeDto::getSalary)
                .average()
                .orElse(0.0);

        List<Integer> numbers11 = Arrays.asList(5, 2, 8, 3, 2, 6, 8, 4, 10);
        numbers11.stream()
                .filter(num -> num % 2 == 0)
                .sorted()
                .distinct()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        List<String> wordssds = Arrays.asList("java", "stream", "api", "filter", "map", "collect");
        wordssds.stream()
                .filter(str -> str.length() < 4)
                .map(String::toUpperCase)
                .collect(Collectors.toSet());

        List<Integer> numbers12 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        int sum = numbers12.stream()
                .filter(num -> num % 2 != 0)
                .mapToInt(num -> num * num)
                .sum();




    }
}
