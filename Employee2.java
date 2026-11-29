import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Employee2 {

    int id;
    int age;
    String name;

    public Employee2(int id, int age, String name) {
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
    public String toString() {
        return "Employee2 [id=" + id + ", age=" + age + ", name=" + name + "]";
    }

    public static void main(String[] args) {
        
        Employee2 e1 = new Employee2(1, 25, "Alice");
        Employee2 e2 = new Employee2(2, 30, "Bob");
        Employee2 e3 = new Employee2(3, 35, "Charlie");

        List<Employee2> l = new ArrayList<>();
        l.add(e1);
  
        l.add(e3);
              l.add(e2);
        System.out.println(l);

        l.sort(Comparator.comparing(a -> a.name));
        System.out.println(l);


    }
}
