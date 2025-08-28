import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeList
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<Employee> employees=new ArrayList<>();

        while (true)
        {
            System.out.println("\n***Employee List***\n"+
                               "1.Add employee\n"+
                               "2.Remove employee\n"+
                               "3.Update employee salary\n"+
                               "4.Print all employees\n"+
                               "5.Back to main menu");
            System.out.print("Enter your choice: ");
            int choice=sc.nextInt();
            sc.nextLine();

            switch (choice)
            {
                case 1:
                    System.out.print("Enter ID: ");
                    int id=sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name=sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary=sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter department: ");
                    String department=sc.nextLine();

                    Employee emp=new Employee(id,name,salary,department);
                    employees.add(emp);
                    System.out.println("Employee added");
                    break;
                case 2:
                    System.out.print("Enter ID to remove: ");
                    int removeId=sc.nextInt();
                    boolean removed=false;
                    for(int i=0;i<employees.size();i++)
                    {
                        Employee empl=employees.get(i);
                        if(empl.getId()==removeId)
                        {
                            employees.remove(i);
                            removed=true;
                            break;
                        }
                    }
                    System.out.println(removed ?"Employee removed":"Employee not found");
                    break;
                case 3:
                    System.out.print("Enter ID to update: ");
                    int updateId=sc.nextInt();
                    System.out.print("Enter new salary: ");
                    double newSalary=sc.nextDouble();
                    boolean updated=false;
                    for(int i=0;i<employees.size();i++)
                    {
                        Employee empl=employees.get(i);
                        if (empl.getId()==updateId)
                        {
                            empl.setSalary(newSalary);
                            updated = true;
                            break;
                        }
                    }
                    System.out.println(updated ? "Salary updated":"Employee not found");
                    break;
                case 4:
                    System.out.println("Employees are:");
                    for (int i=0;i<employees.size();i++)
                    {
                        Employee empl = employees.get(i);
                        System.out.println(empl);
                        break;
                    }
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }


}
