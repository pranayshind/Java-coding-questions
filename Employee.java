import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Employee
 */

//comparable operator
public class Employee implements Comparable<Employee> {

    int id;
    int age;
    String name;

    public Employee(int id, int age, String name) {
        this.id = id;
        this.age = age;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public int compareTo(Employee o) {
        // TODO Auto-generated method stub
        return Integer.compare(this.id, o.id);
        // return this.id - o.id;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", age=" + age + ", name=" + name + "]";
    }

    public static void main(String[] args) {

        Employee e1 = new Employee(1, 25, "Alice");
        Employee e2 = new Employee(2, 30, "Bob");
        Employee e3 = new Employee(3, 35, "Charlie");

        List<Employee> l = new ArrayList<>();
        l.add(e1);
        l.add(e3);
        l.add(e2);
        System.out.println(l);

        Collections.sort(l);

        System.out.println(l);

    }

}