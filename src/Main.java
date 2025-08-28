import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);

        while (true)
        {
            System.out.println(" \n1.Employee List\n"+
                                  "2.Set Employee\n"+
                                  "3.Map Employee\n"+
                                  "4.Exit");
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice)
            {
                case 1:
                    EmployeeList.main(null);
                    break;
                case 2:
                    DepartmentSet.main(null);
                    break;
                case 3:
                    EmployeeMap.main(null);
                    break;
                case 4:
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice\n");
            }
        }
    }
}
