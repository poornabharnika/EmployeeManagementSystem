import java.util.ArrayList;

public class Company {

    ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
        System.out.println("Employee Added Successfully.");
    }

    public void viewEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No Employee Records Found.");
            return;
        }

        for (Employee e : employees) {
            e.display();
        }
    }

    public Employee searchEmployee(int id) {

        for (Employee e : employees) {
            if (e.getEmpId() == id) {
                return e;
            }
        }

        return null;
    }

    public void updateSalary(int id, double salary) {

        Employee e = searchEmployee(id);

        if (e != null) {
            e.setSalary(salary);
            System.out.println("Salary Updated Successfully.");
        } else {
            System.out.println("Employee Not Found.");
        }
    }

    public void updateDesignation(int id, String designation) {

        Employee e = searchEmployee(id);

        if (e != null) {
            e.setDesignation(designation);
            System.out.println("Designation Updated Successfully.");
        } else {
            System.out.println("Employee Not Found.");
        }
    }

    public void deleteEmployee(int id) {

        Employee e = searchEmployee(id);

        if (e != null) {
            employees.remove(e);
            System.out.println("Employee Deleted Successfully.");
        } else {
            System.out.println("Employee Not Found.");
        }
    }

    public void highestSalaryEmployee() {

        if (employees.isEmpty()) {
            System.out.println("No Employee Records.");
            return;
        }

        Employee highest = employees.get(0);

        for (Employee e : employees) {

            if (e.getSalary() > highest.getSalary()) {
                highest = e;
            }

        }

        System.out.println("Highest Salary Employee");
        highest.display();
    }

    public void totalEmployees() {

        System.out.println("Total Employees : " + employees.size());

    }

}