import java.util.List;
import java.util.Scanner;

public class EmployeeView {
    private EmployeeController controller = new EmployeeController();
    private Scanner sc = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\nEMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Delete Employee");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addEmployeeUI();
                    break;
                case 2:
                    viewEmployeesUI();
                    break;
                case 3:
                    deleteEmployeeUI();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void addEmployeeUI() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, salary);
        controller.addEmployee(emp);
    }

    private void viewEmployeesUI() {
        List<Employee> employees = controller.getEmployees();
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    private void deleteEmployeeUI() {
        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();
        controller.deleteEmployee(id);
    }
}
