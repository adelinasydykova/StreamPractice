import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("TASK 1");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evenNumbers = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);
        System.out.println();

        System.out.println("TASK 2");
        List<String> words = Arrays.asList("apple", "banana", "author", "table");
        List<String> upperCaseWords = words.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println("Uppercase words: " + upperCaseWords);
        System.out.println();

        System.out.println("TASK 3");
        List<String> name = Arrays.asList("Alice", "Bob", "Angela", "Emma", "Luise");
        char specificLetter = 'A';
        long countStartingWithA = name.stream().filter(s -> s.startsWith(String.valueOf(specificLetter))).count();
        System.out.println("Count starting with '" + specificLetter + "': " + countStartingWithA);
        System.out.println();

        System.out.println("Task 4");
        List<Integer> unsortedNumbers = Arrays.asList(10, 12, 3, 34, 15, 6);
        List<Integer> descendingOrder = unsortedNumbers.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("Numbers in descending order: " + descendingOrder);
        System.out.println();

        System.out.println("TASK 5");
        List<Integer> numberList = Arrays.asList(3, 2, 8, 4, 7, 6, 1, 5, 9, 10);
        Optional<Integer> max = numberList.stream().max(Integer::compareTo);
        Optional<Integer> min = numberList.stream().min(Integer::compareTo);
        System.out.println("Max: " + max.orElse(null) + ", Min: " + min.orElse(null));
        System.out.println();

        System.out.println("TASK 6");
        List<Integer> withDup = Arrays.asList(3, 6, 8, 4, 9, 6, 1, 5, 9, 4);
        List<Integer> withoutDup = withDup.stream().distinct().collect(Collectors.toList());
        System.out.println("Without duplicates: " + withoutDup);
        System.out.println();

        System.out.println("TASK 7");
        List<String> fruits = Arrays.asList("Apple", "Banana", "Orange", "Grape");
        String concatenated = fruits.stream().collect(Collectors.joining(", "));
        System.out.println("Concatenated: " + concatenated);
        System.out.println();


        System.out.println("TASK 8");
        List<Student> students = createStudents();
        Map<String, List<Student>> studentsByGroup = students.stream().collect(Collectors.groupingBy(Student::getGroup));
        System.out.println("Students by group: ");
        studentsByGroup.forEach((group, studentList) -> {
            String names = studentList.stream().map(Student::getName).collect(Collectors.joining(", "));
            String gpas = studentList.stream().map(s -> String.valueOf(s.getGpa())).collect(Collectors.joining(", "));
            System.out.println("Group " + group + ": " + studentList.size() +
                    " students - Name: [" + names + "], GPA: [" + gpas + "]");
            System.out.println();
        });

        System.out.println("TASK 9");
        double avgGpaAll = students.stream().mapToDouble(s -> s.getGpa()).average().orElse(0.0);
        System.out.println("Average GPA of all students: " + avgGpaAll);
        System.out.println();

        System.out.println("TASK 10");
        List<Student> firstHighest = students.stream().filter(student -> student.getGpa() > 3.5).limit(3).collect(Collectors.toList());
        System.out.println("First 3 student with highest gpa: ");
        firstHighest.forEach(s -> System.out.println(" " + s.getName() + " (GPA: " + s.getGpa() + ")"));
        System.out.println();

        System.out.println("TASK 11");
        long countHighGpa = students.stream().filter(s -> s.getGpa() > 3.5).count();
        System.out.println("Number of student with gpa > 3.5: " + countHighGpa);
    }

        private static List<Student> createStudents () {
            List<Student> students = new ArrayList<>();
            students.add(new Student("Alice", "A1", 3.9));
            students.add(new Student("Bob", "B2", 3.2));
            students.add(new Student("Angela", "A1", 3.8));
            students.add(new Student("Charlie", "C3", 4.0));
            students.add(new Student("David", "A1", 3.5));
            return students;
        }
    }
    class Student {
        private String name;
        private String group;
        private double gpa;

        public Student(String name, String group, double gpa) {
            this.name = name;
            this.group = group;
            this.gpa = gpa;
        }

        public String getName() {
            return name;
        }

        public String getGroup() {
            return group;
        }

        public double getGpa() {
            return gpa;
        }
    }

