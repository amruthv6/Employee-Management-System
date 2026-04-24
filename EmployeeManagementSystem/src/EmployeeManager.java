import java.util.ArrayList;
import java.util.List;

/**
 * EmployeeManager class handles all CRUD operations for employees.
 * This class uses an ArrayList as the in-memory storage for Employee objects.
 * Demonstrates OOP concepts: abstraction, single responsibility principle.
 */
public class EmployeeManager {

    // ArrayList to store all employee records in memory
    private ArrayList<Employee> employeeList;

    // Counter to auto-generate unique IDs for new employees
    private int nextId;

    /**
     * Constructor initializes the employee list and sets the starting ID.
     */
    public EmployeeManager() {
        this.employeeList = new ArrayList<>();
        this.nextId = 1001; // Starting employee ID
        loadSampleData();   // Pre-load a few sample employees for demonstration
    }

    /**
     * Loads a few sample employees into the system on startup.
     * This makes it easier to demonstrate search, update, and delete features.
     */
    private void loadSampleData() {
        employeeList.add(new Employee(nextId++, "Alice Johnson",   "Engineering",  "Software Engineer",       75000.00, "alice@company.com"));
        employeeList.add(new Employee(nextId++, "Bob Smith",       "HR",           "HR Manager",              65000.00, "bob@company.com"));
        employeeList.add(new Employee(nextId++, "Carol Williams",  "Finance",      "Financial Analyst",       70000.00, "carol@company.com"));
        employeeList.add(new Employee(nextId++, "David Brown",     "Engineering",  "Senior Software Engineer",90000.00, "david@company.com"));
        employeeList.add(new Employee(nextId++, "Eve Martinez",    "Marketing",    "Marketing Manager",       68000.00, "eve@company.com"));
    }

    // ==================== ADD EMPLOYEE ====================

    /**
     * Adds a new employee to the system.
     *
     * @param name        Full name of the employee
     * @param department  Department of the employee
     * @param designation Job title of the employee
     * @param salary      Salary of the employee
     * @param email       Email address of the employee
     * @return the newly created Employee object
     */
    public Employee addEmployee(String name, String department, String designation, double salary, String email) {
        // Create a new Employee with an auto-generated ID
        Employee newEmployee = new Employee(nextId++, name, department, designation, salary, email);
        employeeList.add(newEmployee);
        return newEmployee;
    }

    // ==================== DELETE EMPLOYEE ====================

    /**
     * Deletes an employee from the system by their ID.
     *
     * @param id the ID of the employee to remove
     * @return true if employee was found and removed, false otherwise
     */
    public boolean deleteEmployee(int id) {
        // Iterate through the list and remove the employee with matching ID
        for (int i = 0; i < employeeList.size(); i++) {
            if (employeeList.get(i).getId() == id) {
                employeeList.remove(i);
                return true; // Successfully deleted
            }
        }
        return false; // Employee not found
    }

    // ==================== UPDATE EMPLOYEE ====================

    /**
     * Updates the details of an existing employee by their ID.
     * Only non-empty / positive values are updated; blank input keeps current value.
     *
     * @param id          ID of the employee to update
     * @param name        New name (or blank to keep current)
     * @param department  New department (or blank to keep current)
     * @param designation New designation (or blank to keep current)
     * @param salary      New salary (0 or negative to keep current)
     * @param email       New email (or blank to keep current)
     * @return the updated Employee, or null if not found
     */
    public Employee updateEmployee(int id, String name, String department,
                                   String designation, double salary, String email) {
        // Find the employee by ID
        Employee emp = findById(id);
        if (emp == null) {
            return null; // Employee not found
        }

        // Update only fields that have been provided (non-blank)
        if (name != null && !name.trim().isEmpty()) {
            emp.setName(name.trim());
        }
        if (department != null && !department.trim().isEmpty()) {
            emp.setDepartment(department.trim());
        }
        if (designation != null && !designation.trim().isEmpty()) {
            emp.setDesignation(designation.trim());
        }
        if (salary > 0) {
            emp.setSalary(salary);
        }
        if (email != null && !email.trim().isEmpty()) {
            emp.setEmail(email.trim());
        }

        return emp;
    }

    // ==================== SEARCH EMPLOYEE ====================

    /**
     * Searches for an employee by their unique ID.
     *
     * @param id the employee ID to search for
     * @return the Employee if found, null otherwise
     */
    public Employee findById(int id) {
        for (Employee emp : employeeList) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null; // Not found
    }

    /**
     * Searches for employees whose name contains the given keyword (case-insensitive).
     *
     * @param name the name keyword to search for
     * @return a list of matching employees
     */
    public List<Employee> findByName(String name) {
        List<Employee> results = new ArrayList<>();
        String lowerName = name.toLowerCase().trim();

        for (Employee emp : employeeList) {
            if (emp.getName().toLowerCase().contains(lowerName)) {
                results.add(emp);
            }
        }
        return results;
    }

    /**
     * Searches for employees belonging to a given department (case-insensitive).
     *
     * @param department the department name to search for
     * @return a list of matching employees
     */
    public List<Employee> findByDepartment(String department) {
        List<Employee> results = new ArrayList<>();
        String lowerDept = department.toLowerCase().trim();

        for (Employee emp : employeeList) {
            if (emp.getDepartment().toLowerCase().contains(lowerDept)) {
                results.add(emp);
            }
        }
        return results;
    }

    // ==================== DISPLAY ALL EMPLOYEES ====================

    /**
     * Returns the complete list of all employees.
     *
     * @return ArrayList containing all employees
     */
    public ArrayList<Employee> getAllEmployees() {
        return employeeList;
    }

    /**
     * Returns the total number of employees currently in the system.
     *
     * @return total employee count
     */
    public int getTotalCount() {
        return employeeList.size();
    }
}
