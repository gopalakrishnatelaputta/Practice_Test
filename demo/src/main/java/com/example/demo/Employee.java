package com.example.demo;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Arrays.compare;
import static java.util.Arrays.stream;

public class Employee {
//    private int id;
//    private String name;
//    private String department;
//    private double salary;
//    private int age;
//    private String city;
//
//    public Employee(int id, String name, String department, double salary, int age, String city) {
//        this.id = id;
//        this.name = name;
//        this.department = department;
//        this.salary = salary;
//        this.age = age;
//        this.city = city;
//    }
//
//    public int getId() { return id; }
//    public String getName() { return name; }
//    public String getDepartment() { return department; }
//    public double getSalary() { return salary; }
//    public int getAge() { return age; }
//    public String getCity() { return city; }
//
//    @Override
//    public String toString() {
//        return id + " - " + name + " - " + department + " - " + salary + " - " + age + " - " + city;
//    }
//
//    public static void main(String[] args) {
//
//        List<Employee> employees = Arrays.asList(
//                new Employee(101, "Ravi Kumar", "IT", 55000, 25, "Hyderabad"),
//                new Employee(102, "Sreehari", "HR", 45000, 28, "Bangalore"),
//                new Employee(103, "Nagarjuna", "Finance", 65000, 30, "Chennai"),
//                new Employee(104, "Gopal", "IT", 75000, 27, "Hyderabad"),
//                new Employee(105, "Vamshi", "Sales", 40000, 24, "Pune"),
//                new Employee(106, "Anvesh", "IT", 95000, 32, "Mumbai"),
//                new Employee(107, "Mahesh", "Finance", 72000, 29, "Delhi"),
//                new Employee(108, "Krishna", "Sales", 39000, 22, "Hyderabad"),
//                new Employee(109, "Srikanth", "IT", 87000, 31, "Chennai"),
//                new Employee(110, "Harsha", "HR", 52000, 26, "Bangalore")
//        );
//
//        System.out.println(employees);
//        //Salary Greater than 50000;
//        System.out.println("==================================Salary Greater than 50000=============================================");
//        List<Employee> list1=employees.stream().filter(emp->emp.getSalary()>50000).collect(Collectors.toList());
//        System.out.println(list1);
//
//        //Get only names
//        System.out.println("===================================names============================================");
//        List<String> names= employees.stream().map(Employee::getName).collect(Collectors.toList()).reversed();
//        System.out.println(names);
//
//        //Get salary in descending order
//        System.out.println("===================================salaryDesc============================================");
//        List<Employee> salaryDesc=employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).toList();
//        System.out.println(salaryDesc);
//
//        System.out.println("===================================maxsalary============================================");
//        Employee emp=employees.stream().max(Comparator.comparing(Employee::getSalary)).orElseThrow(null);
//        System.out.println(emp);
//
//        System.out.println("===================================Convert List to MAP<id,name>============================================");
//        Map<Integer,String> map=employees.stream().collect(Collectors.toMap(Employee::getId,Employee::getName));
//        System.out.println(map);
//
//        System.out.println("===================================group by Department============================================");
//        Map<String,List<Employee>> map1=employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
//        System.out.println(map1);
//        System.out.println("===================================Count of employees in each department============================================");
//        Map<String, Long> counts=employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
//        System.out.println(counts);
//        System.out.println("===================================salaryDesc============================================");
//
//        System.out.println("===================================salaryDesc============================================");
//
//        System.out.println("===================================salaryDesc============================================");
//
//        System.out.println("===================================salaryDesc============================================");
//
//        System.out.println("===================================salaryDesc============================================");
//
//        System.out.println("===================================salaryDesc============================================");
//
//        String name="Gopala Krishna Telaputta";
//
//        Map<Character,Long> result=name.chars().filter(c->c!=' ').mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
//        System.out.println(result);
//
//        long occuranceOfSingleLetter=name.chars().filter(c->c=='a').count();
//        System.out.println(occuranceOfSingleLetter);
//
//       // Map<Character,Long> sortedByElements=name.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(character ->character,TreeMap::new,Collectors.counting()));
//
//        Map<Character, Long> sorted =
//                name.toLowerCase().chars().filter(c->!Character.isWhitespace(c))
//                            .mapToObj(c -> (char) c)
//                            .collect(Collectors.groupingBy(
//                                    c -> c,
//                                   // TreeMap::new,
//                                     Collectors.counting()
//                            ));
//            System.out.println(sorted);
//
//
//        Map<Character,Long> result2=name.toLowerCase().chars().
//                filter(c->!Character.isWhitespace(c)).
//                mapToObj(c->(char)c).collect(Collectors.groupingBy(
//                        c->c,Collectors.counting()
//                ));
//        System.out.println(result2);
//
//
//        Character firstNonRepeChar=name.toLowerCase().chars().
//                filter(c->!Character.isWhitespace(c)).
//                mapToObj(c->(char)c).collect(Collectors.groupingBy(
//                        c->c,LinkedHashMap::new,Collectors.counting()
//                )).
//                entrySet()
//                .stream()
//                .filter(e->e.getValue()==1)
//                .map(Map.Entry::getKey)
//                .findFirst().orElse(null);
//
//        System.out.println(firstNonRepeChar);
//
//
//        int count=0;
//
//        for(int i=0;i<name.length();i++){
//            boolean unique=true;
//            for(int j=0;j<name.length();j++){
//                if(i!=j&& name.charAt(i)==name.charAt(j)){
//                    unique=false;
//                }
//            }
//            if(unique){
//                count++;
//                if(count==3) {
//                    System.out.println("====================================================");
//                    System.out.println(name.charAt(i));
//
//                    break;
//                }
//            }
//        }

    //======================================================================================
    public static void main(String[] args) {

        Employee employee = new Employee();
        employee.charectorOccurenceCount(employee.name);

        employee.duplicateCounting(employee.name);

        employee.wordCountInSentence(employee.sentence);

        employee.maxOccuringCharInString(employee.name);

        employee.orderMatters(employee.name);

        employee.nthNonOccurenceChar(employee.name);

        employee.firstRepeatedCharInString(employee.name);

        employee.removeDuplicateAndReturnString(employee.name);

        employee.isUniqueCharsInString(employee.name1);

        employee.sortingByFrequencyOfChar(employee.name);

        employee.secondHighestNumber(employee.array1);

    }



//    private void secondHighestNumber(int[] array1) {
//        OptionalInt secondHighest = Arrays.stream(array1)
//                .distinct()
//                .boxed()
//                .sorted(Comparator.reverseOrder())
//                .skip(1)
//                .mapToInt(Integer::intValue)
//                .findFirst();
//        System.out.println("   ");
//        System.out.println(secondHighest);
//    }

    private void secondHighestNumber(int[] array1) {
        OptionalInt secondHighest = stream(array1)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .mapToInt(Integer::intValue)
                .findFirst();
        System.out.println("      " + secondHighest);
        System.out.println("Second Highest Number");
    }




    int[] array1 = {23, 34, 45, 67, 89, 98, 76, 54};

    private void sortingByFrequencyOfChar(String name) {
        Stream<Map.Entry<Character, Long>> sortByFreq;
        name.toLowerCase().chars()
                .filter(c -> !Character.isWhitespace(c))
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c, Collectors.counting()
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Character, Long>comparingByValue().reversed())
                .forEach(System.out::print);
        System.out.println("Helloooo");
    }


//    private void sortingByFrequencyOfChar(String name){
//        name.toLowerCase().chars()
//                .filter(c->!Character.isWhitespace(c))
//                .mapToObj(c->(char)c)
//                .collect(Collectors.groupingBy(
//                        c->c,Collectors.counting()
//                ))
//                .entrySet()
//                .stream()
//                .sorted(Map.Entry.comparingByValue().reversed())
//                .forEach(System.out::println);
//    }
    String name1 = "name";

    private void isUniqueCharsInString(String name1) {
        boolean isUnique = name1.toLowerCase().chars().distinct().count() == name1.length();
        System.out.println(isUnique);
    }

    private void removeDuplicateAndReturnString(String name) {
        String rdarString = name.toLowerCase().chars().distinct()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
        System.out.println(rdarString);
    }

    private void firstRepeatedCharInString(String name) {
        Character frChar = name.toLowerCase().chars().filter(c -> !Character.isWhitespace(c))
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c, Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst().orElse(null);

        System.out.println(frChar);
    }

    private void nthNonOccurenceChar(String name) {

        Character nthNonRepeatingChar = name.toLowerCase().chars()
                .filter(c -> !Character.isWhitespace(c))
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c, Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)
                .skip(k - 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        System.out.println(nthNonRepeatingChar);
    }

//    private void orderMatters(String name) {
//        Map<Object, Long> map2=name.toLowerCase().chars().
//                mapToObj(c->(char)c).collect(Collectors.groupingBy(
//                        c->c,Collectors.counting()
//                ));
//        System.out.println(map2);
//    }

    long k = 3;

    private void orderMatters(String name) {
        Character[] orderedChars

                = name.toLowerCase()
                .chars().filter(c -> !Character.isWhitespace(c))
                .sorted()
                .mapToObj(c -> (char) c).collect(Collectors.groupingBy(
                        c -> c, Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey).toArray(Character[]::new);
        //.toArray(Character[]::new);

        System.out.println(Arrays.toString(orderedChars));
    }

//    private void wordCountInSentence(String sentence) {
//        Map<String,Long> map1=Arrays.stream(sentence
//                                .toLowerCase()
//                                .split("\\s+"))
//                                .collect(Collectors.groupingBy(w->w,Collectors.counting()));
//        System.out.println(map1+"Words Counting");
//
//    }


    private void maxOccuringCharInString(String name) {
//        Character maxOccur = name.toLowerCase().chars().filter(c -> !Character.isWhitespace(c))
//                .mapToObj(c -> (char) c)
//                .collect(Collectors.groupingBy(
//                        c -> c, Collectors.counting()
//                ))
//                .entrySet()
//                .stream().max(Map.Entry.comparingByValue())
//                .map(Map.Entry::getKey)
//                .orElse(null);

//        Character maxOccur = name.toLowerCase().chars()
//                .filter(c -> !Character.isWhitespace(c))
//                .mapToObj(c -> (char) c)
//                .collect(Collectors.groupingBy(
//                        c -> c, Collectors.counting()
//                ))
//                .entrySet()
//                .stream().max(Map.Entry.comparingByValue())
//                .map(Map.Entry::getKey)
//                .orElse(null);

        Character maxOccur = name.toLowerCase().chars()
                .filter(c -> !Character.isWhitespace(c))
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c, Collectors.counting()
                )).entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        System.out.println(maxOccur);
        System.out.println("Max Occured Char in a String");
    }

    private void wordCountInSentence(String sentence) {
        long mapWordsCountInSentence = Arrays.stream(sentence.toLowerCase()
                .split("\\s+")).count(); //(To get Total count in the Sentence)

        System.out.print(mapWordsCountInSentence);
        System.out.println("---Total words count");

//        Map<String,Long> map=Arrays.stream(sentence.toLowerCase()
//                .split("\\s+"))
//                .collect(Collectors.groupingBy(
//                c->c,Collectors.counting()
//        )
//        );
        Map<String, Long> map = Arrays.stream(sentence.toLowerCase()
                .split("\\s+")
        ).collect(Collectors.groupingBy(
                c -> c, Collectors.counting()
        ));


        System.out.print(map);
        System.out.println("---Words count by grouping into each word");
    }

    String sentence = "Download Install the HackerRank Desktop App Install";

    private void duplicateCounting(String name) {
//       name.toLowerCase().chars().filter(c->!Character.isWhitespace(c))
//               .mapToObj(c->(char)c).collect(Collectors.groupingBy(
//                       c->c,Collectors.counting()
//               ))
//               .entrySet()
//               .stream()
//               .filter(e->e.getValue()>1)
//               .map(Map.Entry::getKey)
//               .forEach(System.out::print);
//        System.out.println("---Repeated characters in a String");

        name10.toLowerCase().chars().filter(c -> !Character.isWhitespace(c))
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c, Collectors.counting()
                )).entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .forEach(System.out::print);
    }


    String name = "Gopala Krishna Telaputta";

    String name10 = "Java is awesome";

    private void charectorOccurenceCount(String name) {
        Map<Character, Long> charOccuCount = name.toLowerCase().chars()
                .filter(c -> !Character.isWhitespace(c))
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c, Collectors.counting()
                ));
        System.out.println(charOccuCount);


        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Java");
        map.put(2, "Spring");
        map.put(3, "Hibernate");
        map.put(4, "Microservices");

        System.out.println(map);
        //Using for loop by key
        for (Integer key : map.keySet()) {
            System.out.println("Key" + key);
        }
        //Iteration using for loop by values
        int i = 1;
        for (String value : map.values()) {
            System.out.println("values  " + "   " + i + "   " + value);
            i++;
        }

        //Iteration with Entry Set
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("Key  " + entry.getKey() + "  Value      " + entry.getValue());
        }



        Map<Integer, String> hashMap = new HashMap<>();

        map.put(1, "Java");
        map.put(2, "Spring");
        map.put(3, "Hibernate");
        map.put(4, "Microservices");

        //Using Iterator with Entry Set

        Iterator<Map.Entry<Integer,String>>iterator=map.entrySet().iterator();

        while (iterator.hasNext()){
            Map.Entry<Integer,String>entry=iterator.next();
            System.out.println("Key  "+entry.getKey()+"   Value   :"+entry.getValue());
        }

        map.forEach((key,value)->System.out.println("Key  "+key+"   Value   :::"+value));
    }




}