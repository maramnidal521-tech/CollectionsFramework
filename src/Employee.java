

public class Employee {
    private int id;
    private String name;
    private double salary;
    private String dep;

    public Employee(int id, String name, double salary, String dep) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.dep = dep;


    }

    public int getId() {return id;}

    public void setId(int id) {this.id = id;}

    public void setName(String name) {this.name = name;}

    public String getName() {return name;}

    public void setSalary(double salary) {this.salary = salary;}

    public double getSalary() {return salary;}

    public void setDepartment(String dep) {this.dep = dep;}

    public String getDepartment() {return dep;}

    @Override
    public String toString() {
        return "Employee [ID=" + id + " , Name=" + name + ", Salary=" + salary + ", Department=" + dep + "]";
    }


}