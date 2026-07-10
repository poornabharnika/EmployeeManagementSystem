import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Company company = new Company();

        while (true) {

            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Salary");
            System.out.println("5. Update Designation");
            System.out.println("6. Delete Employee");
            System.out.println("7. Highest Salary Employee");
            System.out.println("8. Total Employees");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Designation: ");
                String designation = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();

                Employee emp = new Employee(id, name, department, designation, salary);
                company.addEmployee(emp);

            } else if (choice == 2) {

                company.viewEmployees();

            } else if (choice == 3) {

                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                Employee e = company.searchEmployee(id);

                if (e != null) {
                    e.display();
                } else {
                    System.out.println("Employee Not Found.");
                }

            } else if (choice == 4) {

                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Salary: ");
                double salary = sc.nextDouble();

                company.updateSalary(id, salary);

            } else if (choice == 5) {

                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Designation: ");
                String designation = sc.nextLine();

                company.updateDesignation(id, designation);

            } else if (choice == 6) {

                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                company.deleteEmployee(id);

            } else if (choice == 7) {

                company.highestSalaryEmployee();

            } else if (choice == 8) {

                company.totalEmployees();

            } else if (choice == 9) {

                System.out.println("Thank You!");
                break;

            } else {

                System.out.println("Invalid Choice.");

            }
        }

        sc.close();
    }
}