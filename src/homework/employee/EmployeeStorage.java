package homework.employee;

import homework.employee.exception.EmployeeNotFoundException;
import homework.employee.exception.DuplicateEmployeeException;
import homework.employee.exception.InvalidSalaryException;

public class EmployeeStorage {

    private Employee[] employees = new Employee[10];
    private int size = 0;

    public void add(Employee employee) throws DuplicateEmployeeException {

        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equalsIgnoreCase(employee.getEmployeeID())) {
                throw new DuplicateEmployeeException(
                        "Employee with ID " + employee.getEmployeeID() + " already exists."
                );
            }
        }

        if (size == employees.length) {
            extend();
        }

        employees[size++] = employee;
    }

    private void extend() {
        Employee[] tmp = new Employee[employees.length + 10];

        for (int i = 0; i < employees.length; i++) {
            tmp[i] = employees[i];
        }

        employees = tmp;
    }

    public Employee getById(String id) {

        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equalsIgnoreCase(id)) {
                return employees[i];
            }
        }

        return null;
    }

    public Employee findById(String employeeID) throws EmployeeNotFoundException {

        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equalsIgnoreCase(employeeID)) {
                return employees[i];
            }
        }

        throw new EmployeeNotFoundException(
                "Employee with ID " + employeeID + " not found."
        );
    }

    public void printAll() {

        if (size == 0) {
            System.out.println("No employees found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println("Employee " + (i + 1) + ":");
            System.out.println(employees[i]);
            System.out.println();
        }
    }

    public void search(String keyword) {

        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getName().equalsIgnoreCase(keyword)
                    || employees[i].getSurname().equalsIgnoreCase(keyword)
                    || employees[i].getEmployeeID().equalsIgnoreCase(keyword)) {

                System.out.println(employees[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found.");
        }
    }

    public void printByCompanyName(String name) {

        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getName().equalsIgnoreCase(name)) {

                if (!found) {
                    System.out.println("Employees:");
                }

                System.out.println(employees[i].getName() + " "
                        + employees[i].getSurname() + " - "
                        + employees[i].getPosition());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found for company " + name + ".");
        }
    }

    public void printByCompanyId(String id) {

        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getCompanyId().equalsIgnoreCase(id)) {

                if (!found) {
                    System.out.println("Employees:");
                }

                System.out.println(employees[i].getName() + " "
                        + employees[i].getSurname() + " - "
                        + employees[i].getPosition());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found for company ID " + id + ".");
        }
    }

    public Employee searchByEmployeeID(String employeeID) {
        return getById(employeeID);
    }

    public int countByCompanyId(String id) {

        int count = 0;

        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getCompanyId().equalsIgnoreCase(id)) {
                count++;
            }
        }

        return count;
    }

    public void printByDepartment(Department department) {

        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getDepartment() == department) {

                System.out.println(
                        employees[i].getEmployeeID() + " - "
                                + employees[i].getName() + " "
                                + employees[i].getSurname()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in this department.");
        }
    }

    public long calculateTotalSalaryByCompanyId(String id) {

        long total = 0;

        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getCompanyId().equalsIgnoreCase(id)) {
                total += employees[i].getSalary();
            }
        }

        return total;
    }

    public Employee getEmployeeWithHighestSalary() {

        if (size == 0) {
            return null;
        }

        Employee highest = employees[0];

        for (int i = 1; i < size; i++) {
            if (employees[i].getSalary() > highest.getSalary()) {
                highest = employees[i];
            }
        }

        return highest;
    }

    public boolean deleteById(String id) {

        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equalsIgnoreCase(id)) {

                for (int j = i; j < size - 1; j++) {
                    employees[j] = employees[j + 1];
                }

                employees[size - 1] = null;
                size--;

                return true;
            }
        }

        return false;
    }

    public void printEmployeesByStatus(EmployeeStatus status) {

        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getStatus() == status) {

                System.out.println(employees[i].getEmployeeID() + " - "
                        + employees[i].getName() + " "
                        + employees[i].getSurname());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found with status " + status + ".");
        }
    }

    public void changeSalary(String employeeID, int newSalary)
            throws EmployeeNotFoundException, InvalidSalaryException {

        Employee employee = findById(employeeID);

        if (newSalary <= 0) {
            throw new InvalidSalaryException("Salary must be greater than 0.");
        }

        employee.setSalary(newSalary);
    }
}

