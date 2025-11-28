import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    int id;
    String name;
    double basicSalary;
    double hra;
    double da;
    double allowance;

    Employee(int id, String name, double basic, double hra, double da, double allowance) {
        this.id = id;
        this.name = name;
        this.basicSalary = basic;
        this.hra = hra;
        this.da = da;
        this.allowance = allowance;
    }
}

class Payroll {
    double calculateGross(Employee emp) {
        return emp.basicSalary + emp.hra + emp.da + emp.allowance;
    }

    double calculateNet(Employee emp, double deductions) {
        double gross = calculateGross(emp);
        return gross - deductions;
    }

    void generatePayslip(Employee emp, double deductions) {
        double gross = calculateGross(emp);
        double net = calculateNet(emp, deductions);

        System.out.println("\n------------ PAYSLIP ------------");
        System.out.println("Employee ID: " + emp.id);
        System.out.println("Name: " + emp.name);
        System.out.println("Basic Salary: " + emp.basicSalary);
        System.out.println("HRA: " + emp.hra);
        System.out.println("DA: " + emp.da);
        System.out.println("Allowance: " + emp.allowance);
        System.out.println("Gross Salary: " + gross);
        System.out.println("Deductions: " + deductions);
        System.out.println("Net Salary: " + net);
        System.out.println("---------------------------------\n");
    }
}

public class PayrollSystem {

    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        System.out.print("Enter HRA: ");
        double hra = sc.nextDouble();

        System.out.print("Enter DA: ");
        double da = sc.nextDouble();

        System.out.print("Enter Allowance: ");
        double allowance = sc.nextDouble();

        Employee emp = new Employee(id, name, basic, hra, da, allowance);
        employees.add(emp);

        System.out.println("Employee added successfully\n");
    }

    public static void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found\n");
            return;
        }

        System.out.println("\n------ Employee List ------");
        for (Employee emp : employees) {
            System.out.println("ID: " + emp.id + ", Name: " + emp.name + ", Basic Salary: " + emp.basicSalary);
        }
        System.out.println("----------------------------\n");
    }

    public static void generateSalary() {
        System.out.print("Enter Employee ID for salary generation: ");
        int id = sc.nextInt();

        Employee selected = null;

        for (Employee emp : employees) {
            if (emp.id == id) {
                selected = emp;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Employee not found");
            return;
        }

        System.out.print("Enter Deductions: ");
        double deductions = sc.nextDouble();

        Payroll payroll = new Payroll();
        payroll.generatePayslip(selected, deductions);
    }

    public static void main(String[] args) {
        int choice;

        while (true) {
            System.out.println("========= Employee Payroll System =========");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Generate Salary and Payslip");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    generateSalary();
                    break;

                case 4:
                    System.out.println("Thank you for using Payroll System");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again");
            }
        }
    }
}
