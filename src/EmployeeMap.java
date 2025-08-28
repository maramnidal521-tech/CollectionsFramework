import java.util.HashMap;
import java.util.Scanner;

public class EmployeeMap
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        HashMap<Integer, Employee> employeeMap = new HashMap<>();

        while (true)
        {
            System.out.println("\n***Map Employee***\n"+
                               "1.Add employee\n"+
                               "2.Get employee by ID\n"+
                               "3.Print all employees\n"+
                               "4.Back to main menu");
            System.out.println("Enter choice:");
            int choice=sc.nextInt();
            sc.nextLine();

            switch (choice)
            {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name=sc.nextLine();;
                    System.out.print("Enter Salary: ");
                    double salary=sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dep=sc.nextLine();
                    Employee emp=new Employee(id,name,salary,dep);
                    employeeMap.put(id,emp);
                    System.out.println("Employee added");
                    break;
                case 2:
                    System.out.print("Enter ID to search: ");
                    int searchId=sc.nextInt();
                    Employee found=employeeMap.get(searchId);
                    System.out.println(found !=null ?found :"Employee not found!");
                    break;
                case 3:
                    System.out.println("All employees in Map:");
                    for (Integer keyId : employeeMap.keySet())
                        System.out.println("ID " + keyId + " → " + employeeMap.get(keyId));
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

