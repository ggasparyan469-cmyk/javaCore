package homework.employee;

import homework.employee.exception.EmployeeNotFoundException;
import homework.employee.exception.CompanyNotFoundException;
import homework.employee.exception.DuplicateEmployeeException;
import homework.employee.exception.InvalidSalaryException;

import java.util.Scanner;

public class EmployeeDemo {

    private static Scanner scanner = new Scanner(System.in);
    private static EmployeeStorage employeeStorage = new EmployeeStorage();
    private static CompanyStorage companyStorage = new CompanyStorage();

    public static void main(String[] args) {

        while (true) {
            printCommands();

            System.out.println("Please input command:");
            String command = scanner.nextLine();

            switch (command) {
                case "0":
                    System.out.println("Goodbye!");
                    return;

                case "1":
                    addEmployee();
                    break;

                case "2":
                    employeeStorage.printAll();
                    break;

                case "3":
                    searchEmployeeByID();
                    break;

                case "4":
                    searchEmployeeByCompany();
                    break;

                case "5":
                    addCompany();
                    break;

                case "6":
                    companyStorage.printAll();
                    break;

                case "7":
                    searchCompanyByID();
                    break;

                case "8":
                    printEmployeesByCompanyID();
                    break;

                case "9":
                    changeEmployeeCompany();
                    break;

                case "10":
                    printEmployeeCompany();
                    break;

                case "11":
                    countEmployeesByCompany();
                    break;

                case "12":
                    printEmployeesByStatus();
                    break;

                case "13":
                    printEmployeesByDepartment();
                    break;

                case "14":
                    deleteEmployee();
                    break;

                case "15":
                    deleteCompany();
                    break;

                case "16":
                    changeEmployeeStatus();
                    break;

                case "17":
                    findEmployeeWithHighestSalary();
                    break;

                case "18":
                    calculateTotalSalaryByCompany();
                    break;

                case "19":
                    changeEmployeeSalary();
                    break;
                case "20":
                    printAvailableStatuses();
                    break;

                case "21":
                    printAvailableDepartments();
                    break;

                default:
                    System.out.println("Invalid command. Please try again.");
            }
        }
    }

    private static void printCommands() {
        System.out.println("0 - EXIT");
        System.out.println("1 - ADD EMPLOYEE");
        System.out.println("2 - PRINT ALL EMPLOYEES");
        System.out.println("3 - SEARCH EMPLOYEE BY ID");
        System.out.println("4 - SEARCH EMPLOYEES BY COMPANY NAME");
        System.out.println("5 - ADD COMPANY");
        System.out.println("6 - PRINT ALL COMPANIES");
        System.out.println("7 - SEARCH COMPANY BY ID");
        System.out.println("8 - PRINT EMPLOYEES BY COMPANY ID");
        System.out.println("9 - CHANGE EMPLOYEE COMPANY");
        System.out.println("10 - PRINT EMPLOYEE COMPANY");
        System.out.println("11 - COUNT EMPLOYEES BY COMPANY");
        System.out.println("12 - PRINT EMPLOYEES BY STATUS");
        System.out.println("13 - SEARCH EMPLOYEES BY DEPARTMENT");
        System.out.println("14 - DELETE EMPLOYEE");
        System.out.println("15 - DELETE COMPANY");
        System.out.println("16 - CHANGE EMPLOYEE STATUS");
        System.out.println("17 - FIND EMPLOYEE WITH HIGHEST SALARY");
        System.out.println("18 - CALCULATE TOTAL SALARY BY COMPANY");
        System.out.println("19 - CHANGE EMPLOYEE SALARY");
        System.out.println("20 - PRINT AVAILABLE STATUSES");
        System.out.println("21 - PRINT AVAILABLE DEPARTMENTS");
    }

    private static void addEmployee() {

        System.out.println("Enter employee name:");
        String name = scanner.nextLine();

        System.out.println("Enter employee surname:");
        String surname = scanner.nextLine();

        System.out.println("Enter employee ID:");
        String employeeID = scanner.nextLine();

        System.out.println("Enter employee salary:");

        int salary;

        try {
            salary = Integer.parseInt(scanner.nextLine());

            if (salary <= 0) {
                System.out.println("Salary must be greater than zero.");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid salary.");
            return;
        }

        System.out.println("Enter employee position:");
        String position = scanner.nextLine();

        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine();

        Company company;

        try {
            company = companyStorage.findById(companyId);

        } catch (CompanyNotFoundException e) {
            System.out.println(e.getMessage());
            System.out.println("Please add the company first.");
            return;
        }

        System.out.println("Enter employee status:");
        String status = scanner.nextLine().toUpperCase();

        EmployeeStatus employeeStatus;

        try {
            employeeStatus = EmployeeStatus.valueOf(status);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status.");
            return;
        }

        System.out.println("Enter department:");
        String departmentName = scanner.nextLine().toUpperCase();

        Department department;

        try {
            department = Department.valueOf(departmentName);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid department.");
            return;
        }

        Employee employee = new Employee(
                name,
                surname,
                employeeID,
                company,
                position,
                salary,
                employeeStatus,
                department
        );

        try {
            employeeStorage.add(employee);
            System.out.println("Employee successfully added!");

        } catch (DuplicateEmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchEmployeeByID() {

        System.out.println("Enter employee ID:");
        String employeeID = scanner.nextLine();

        try {
            Employee employee = employeeStorage.findById(employeeID);

            System.out.println("Employee found:");
            System.out.println(employee);

        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void searchEmployeeByCompany() {

        System.out.println("Enter company name:");
        String company = scanner.nextLine();

        employeeStorage.printByCompanyName(company);
    }

    private static void addCompany() {

        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine();

        try {
            companyStorage.findById(companyId);

            System.out.println("Company already exists.");
            return;

        } catch (CompanyNotFoundException e) {
            // Company does not exist.
        }

        System.out.println("Enter company name:");
        String name = scanner.nextLine();

        System.out.println("Enter industry:");
        String industry = scanner.nextLine();

        System.out.println("Enter country:");
        String country = scanner.nextLine();

        Company company = new Company(
                name,
                companyId,
                industry,
                country
        );

        companyStorage.add(company);

        System.out.println("Company successfully added!");
    }

    private static void searchCompanyByID() {

        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine();

        try {
            Company company = companyStorage.findById(companyId);

            System.out.println("Company found:");
            System.out.println(company);

        } catch (CompanyNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printEmployeesByCompanyID() {

        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine();

        try {
            Company company = companyStorage.findById(companyId);

            System.out.println("Company: " + company.getName());
            System.out.println();

            employeeStorage.printByCompanyId(companyId);

        } catch (CompanyNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void changeEmployeeCompany() {

        System.out.println("Enter employee ID:");
        String employeeID = scanner.nextLine();

        try {
            Employee employee = employeeStorage.findById(employeeID);

            System.out.println("Current company: " +
                    employee.getCompany().getName());

            System.out.println("Enter new company ID:");
            String companyId = scanner.nextLine();

            Company company = companyStorage.findById(companyId);

            employee.setCompany(company);

            System.out.println("Employee company successfully changed!");
            System.out.println("New company: " +
                    employee.getCompany().getName());

        } catch (EmployeeNotFoundException | CompanyNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printEmployeeCompany() {

        System.out.println("Enter employee ID:");
        String employeeID = scanner.nextLine();

        try {
            Employee employee = employeeStorage.findById(employeeID);

            System.out.println("Employee: " +
                    employee.getName() + " " + employee.getSurname());

            System.out.println();
            System.out.println("Company information:");
            System.out.println(employee.getCompany());

        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void countEmployeesByCompany() {

        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine();

        try {
            Company company = companyStorage.findById(companyId);

            int count = employeeStorage.countByCompanyId(companyId);

            System.out.println("Company: " + company.getName());
            System.out.println("Employees count: " + count);

        } catch (CompanyNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printEmployeesByStatus() {

        System.out.println("Enter status:");
        String statusName = scanner.nextLine().toUpperCase();

        try {
            EmployeeStatus status = EmployeeStatus.valueOf(statusName);

            System.out.println("\n" + statusName.charAt(0)
                    + statusName.substring(1).toLowerCase() + " employees:\n");

            employeeStorage.printEmployeesByStatus(status);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid employee status.");
        }
    }

    private static void printEmployeesByDepartment() {

        System.out.println("Enter department:");
        String departmentName = scanner.nextLine().toUpperCase();

        try {
            Department department = Department.valueOf(departmentName);

            System.out.println("\nEmployees in " + department + ":\n");

            employeeStorage.printByDepartment(department);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: Department " + departmentName + " does not exist.");
        }
    }

    private static void changeEmployeeStatus() {

        System.out.println("Enter employee ID:");
        String employeeID = scanner.nextLine();

        try {
            Employee employee = employeeStorage.findById(employeeID);

            System.out.println("Current status: " + employee.getStatus());

            System.out.println("Enter new status:");
            String status = scanner.nextLine().toUpperCase();

            EmployeeStatus newStatus = EmployeeStatus.valueOf(status);

            employee.setStatus(newStatus);

            System.out.println("Employee status successfully changed!");
            System.out.println("New status: " + employee.getStatus());

        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status.");
        }
    }

    private static void findEmployeeWithHighestSalary() {

        Employee employee = employeeStorage.getEmployeeWithHighestSalary();

        if (employee == null) {
            System.out.println("No employees found.");

        } else {
            System.out.println("Employee with highest salary:");
            System.out.println(employee);
        }
    }

    private static void deleteEmployee() {

        System.out.println("Enter employee ID:");
        String employeeID = scanner.nextLine();

        boolean deleted = employeeStorage.deleteById(employeeID);

        if (deleted) {
            System.out.println("Employee successfully deleted!");

        } else {
            System.out.println("Employee not found.");
        }
    }

    private static void deleteCompany() {

        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine();

        try {
            companyStorage.findById(companyId);

            int count = employeeStorage.countByCompanyId(companyId);

            if (count > 0) {
                System.out.println("Cannot delete company.");
                System.out.println("Company has " + count + " employees.");
                return;
            }

            companyStorage.deleteById(companyId);

            System.out.println("Company successfully deleted!");

        } catch (CompanyNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void calculateTotalSalaryByCompany() {

        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine();

        try {
            Company company = companyStorage.findById(companyId);

            long total = employeeStorage.calculateTotalSalaryByCompanyId(companyId);

            System.out.println("Company: " + company.getName());
            System.out.println("Total salary: " + total);

        } catch (CompanyNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }


    private static void changeEmployeeSalary() {

        System.out.println("Enter employee ID:");
        String employeeID = scanner.nextLine();

        try {
            Employee employee = employeeStorage.findById(employeeID);

            System.out.println("Current salary: " + employee.getSalary());

            System.out.println("Enter new salary:");
            int newSalary = Integer.parseInt(scanner.nextLine());

            employeeStorage.changeSalary(employeeID, newSalary);

            System.out.println("Salary successfully updated.");

        } catch (EmployeeNotFoundException | InvalidSalaryException e) {
            System.out.println(e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Invalid salary.");
        }finally {
            System.out.println("Operation finished.");
        }
    }

    private static void printAvailableStatuses() {

        System.out.println("Available statuses:");

        for (EmployeeStatus status : EmployeeStatus.values()) {
            System.out.println(status);
        }
    }

    private static void printAvailableDepartments() {

        System.out.println("Available departments:");

        for (Department department : Department.values()) {
            System.out.println(department);
        }
    }
}

