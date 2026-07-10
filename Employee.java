public class Employee {

    private int empId;
    private String empName;
    private String department;
    private String designation;
    private double salary;

    public Employee(int empId, String empName, String department,
                    String designation, double salary) {

        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
    }

    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void display() {
        System.out.println("--------------------------------");
        System.out.println("Employee ID : " + empId);
        System.out.println("Name        : " + empName);
        System.out.println("Department  : " + department);
        System.out.println("Designation : " + designation);
        System.out.println("Salary      : " + salary);
        System.out.println("--------------------------------");
    }
}