package E_sort_students;

import java.util.*;

class Student {
    String name;
    int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Student> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int marks = sc.nextInt();
            students.add(new Student(name, marks));
        }
        
        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student a, Student b) {
                if(a.marks != b.marks) {
                    return b.marks - a.marks;
                } else {
                    return a.name.compareTo(b.name);
                }
            }
        });
        for (Student student : students) {
            System.out.println(student.name + " " + student.marks);
        }
        sc.close();
    }
}
