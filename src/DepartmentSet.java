import java.util.HashSet;
import java.util.Scanner;

public class DepartmentSet
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        HashSet<String> departments=new HashSet<>();

        while (true)
        {
            System.out.println("\n***Set Departments***\n"+
                               "1.Add department\n"+
                               "2.Print all departments\n"+
                               "3.Back to main menu");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice)
            {
                case 1:
                    System.out.print("Enter department name: ");
                    String dept=sc.nextLine();
                    if (departments.add(dept))
                        System.out.println("Department added");
                    else
                        System.out.println("Department already exists\n");
                    break;
                case 2:
                    System.out.println("\nDepartments are:");
                    for (String d : departments)
                        System.out.println(d);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice\n");
            }
        }
    }
}

