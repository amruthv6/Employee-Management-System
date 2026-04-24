import java.util.List;
import java.util.Scanner;

/**
 * Main class — the entry point of the Employee Management System.
 * Provides a menu-driven console interface for managing employees.
 *
 * Features:
 *  1. Add Employee
 *  2. Delete Employee
 *  3. Update Employee Details
 *  4. Search Employee (by ID, Name, or Department)
 *  5. Display All Employees
 *  6. Exit
 */
public class Main {

    // Scanner shared across all menu methods for reading user input
    private static Scanner scanner = new Scanner(System.in);

    // Single EmployeeManager instance (manages all employee data)
    private static EmployeeManager manager = new EmployeeManager();

    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        printWelcomeBanner();

        boolean running = true;

        // Main application loop — keeps running until user selects Exit
        while (running) {
            printMainMenu();
            int choice = readIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    deleteEmployee();
                    break;
                case 3:
                    updateEmployee();
                    break;
                case 4:
                    searchEmployee();
                    break;
                case 5:
                    displayAllEmployees();
                    break;
                case 6:
                    running = false;
                    printGoodbye();
                    break;
                default:
                    printError("Invalid choice. Please enter a number between 1 and 6.");
            }
        }

        scanner.close();
    }

    // ============================================================
    //  MENU: ADD EMPLOYEE
    // ============================================================

    /**
     * Prompts the user for employee details and adds a new employee.
     */
    private static void addEmployee() {
        printSectionHeader("ADD NEW EMPLOYEE");

        // Collect employee details from user
        String name        = readStringInput("Enter Name        : ");
        String department  = readStringInput("Enter Department  : ");
        String designation = readStringInput("Enter Designation : ");
        double salary      = readDoubleInput("Enter Salary      : ");
        String email       = readStringInput("Enter Email       : ");

        // Delegate to manager to create and store the employee
        Employee newEmp = manager.addEmployee(name, department, designation, salary, email);

        printSuccess("Employee added successfully!");
        System.out.println(newEmp);
    }

    // ============================================================
    //  MENU: DELETE EMPLOYEE
    // ============================================================

    /**
     * Prompts the user for an employee ID and deletes that employee.
     */
    private static void deleteEmployee() {
        printSectionHeader("DELETE EMPLOYEE");

        int id = readIntInput("Enter Employee ID to delete: ");

        // First show the employee's details so the user knows who they're deleting
        Employee emp = manager.findById(id);
        if (emp == null) {
            printError("No employee found with ID " + id + ".");
            return;
        }

        System.out.println("\nEmployee found:");
        System.out.println(emp);

        // Ask for confirmation before permanently deleting
        String confirm = readStringInput("\nAre you sure you want to delete this employee? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            boolean deleted = manager.deleteEmployee(id);
            if (deleted) {
                printSuccess("Employee with ID " + id + " has been deleted.");
            }
        } else {
            System.out.println("  Deletion cancelled.");
        }
    }

    // ============================================================
    //  MENU: UPDATE EMPLOYEE
    // ============================================================

    /**
     * Prompts the user for an employee ID and new field values, then updates the record.
     * Blank input for any field keeps the existing value.
     */
    private static void updateEmployee() {
        printSectionHeader("UPDATE EMPLOYEE DETAILS");

        int id = readIntInput("Enter Employee ID to update: ");

        // Verify the employee exists before asking for new values
        Employee emp = manager.findById(id);
        if (emp == null) {
            printError("No employee found with ID " + id + ".");
            return;
        }

        System.out.println("\nCurrent details:");
        System.out.println(emp);
        System.out.println("\n  (Press ENTER to keep the current value for any field)\n");

        // Collect new values; blank input = keep current
        String name        = readStringInput("New Name        [" + emp.getName()        + "]: ");
        String department  = readStringInput("New Department  [" + emp.getDepartment()  + "]: ");
        String designation = readStringInput("New Designation [" + emp.getDesignation() + "]: ");
        String salaryStr   = readStringInput("New Salary      [" + emp.getSalary()      + "]: ");
        String email       = readStringInput("New Email       [" + emp.getEmail()       + "]: ");

        // Parse salary only if something was entered
        double salary = 0;
        if (!salaryStr.trim().isEmpty()) {
            try {
                salary = Double.parseDouble(salaryStr.trim());
            } catch (NumberFormatException e) {
                printError("Invalid salary format. Salary will not be updated.");
            }
        }

        // Apply the updates via the manager
        Employee updated = manager.updateEmployee(id, name, department, designation, salary, email);

        printSuccess("Employee updated successfully!");
        System.out.println(updated);
    }

    // ============================================================
    //  MENU: SEARCH EMPLOYEE
    // ============================================================

    /**
     * Presents a sub-menu allowing the user to search by ID, Name, or Department.
     */
    private static void searchEmployee() {
        printSectionHeader("SEARCH EMPLOYEE");

        System.out.println("  Search by:");
        System.out.println("  [1] Employee ID");
        System.out.println("  [2] Name");
        System.out.println("  [3] Department");
        System.out.println("  [0] Back to Main Menu");
        System.out.println();

        int choice = readIntInput("Enter search option: ");

        switch (choice) {
            case 1:
                searchById();
                break;
            case 2:
                searchByName();
                break;
            case 3:
                searchByDepartment();
                break;
            case 0:
                return; // Go back
            default:
                printError("Invalid option.");
        }
    }

    /**
     * Searches for an employee by their unique ID and displays the result.
     */
    private static void searchById() {
        int id = readIntInput("Enter Employee ID: ");
        Employee emp = manager.findById(id);

        if (emp == null) {
            printError("No employee found with ID " + id + ".");
        } else {
            System.out.println("\nSearch result:");
            System.out.println(emp);
        }
    }

    /**
     * Searches for employees whose name contains the given keyword.
     */
    private static void searchByName() {
        String name = readStringInput("Enter name to search: ");
        List<Employee> results = manager.findByName(name);

        if (results.isEmpty()) {
            printError("No employees found matching name: \"" + name + "\".");
        } else {
            System.out.println("\n  Found " + results.size() + " result(s):\n");
            for (Employee emp : results) {
                System.out.println(emp);
                System.out.println();
            }
        }
    }

    /**
     * Searches for employees in a given department.
     */
    private static void searchByDepartment() {
        String dept = readStringInput("Enter department to search: ");
        List<Employee> results = manager.findByDepartment(dept);

        if (results.isEmpty()) {
            printError("No employees found in department: \"" + dept + "\".");
        } else {
            System.out.println("\n  Found " + results.size() + " result(s) in \"" + dept + "\":\n");
            for (Employee emp : results) {
                System.out.println(emp);
                System.out.println();
            }
        }
    }

    // ============================================================
    //  MENU: DISPLAY ALL EMPLOYEES
    // ============================================================

    /**
     * Retrieves and displays all employees currently stored in the system.
     */
    private static void displayAllEmployees() {
        printSectionHeader("ALL EMPLOYEES");

        List<Employee> allEmployees = manager.getAllEmployees();

        if (allEmployees.isEmpty()) {
            System.out.println("  No employees in the system.");
        } else {
            System.out.println("  Total Employees: " + manager.getTotalCount() + "\n");
            for (Employee emp : allEmployees) {
                System.out.println(emp);
                System.out.println(); // Blank line between records
            }
        }
    }

    // ============================================================
    //  UI HELPERS — Printing
    // ============================================================

    /** Prints the welcome banner shown when the application starts. */
    private static void printWelcomeBanner() {
        System.out.println("=======================================================");
        System.out.println("       EMPLOYEE MANAGEMENT SYSTEM                      ");
        System.out.println("       Java OOP Console Application                    ");
        System.out.println("=======================================================");
        System.out.println("  5 sample employees have been pre-loaded for you.");
        System.out.println("=======================================================\n");
    }

    /** Prints the main menu options. */
    private static void printMainMenu() {
        System.out.println("\n-------------------------------------------------------");
        System.out.println("  MAIN MENU");
        System.out.println("-------------------------------------------------------");
        System.out.println("  [1] Add Employee");
        System.out.println("  [2] Delete Employee");
        System.out.println("  [3] Update Employee Details");
        System.out.println("  [4] Search Employee");
        System.out.println("  [5] Display All Employees");
        System.out.println("  [6] Exit");
        System.out.println("-------------------------------------------------------");
    }

    /**
     * Prints a section header for each sub-menu.
     *
     * @param title the title to display in the header
     */
    private static void printSectionHeader(String title) {
        System.out.println("\n=======================================================");
        System.out.println("  " + title);
        System.out.println("=======================================================\n");
    }

    /**
     * Prints a success message.
     *
     * @param message the success message
     */
    private static void printSuccess(String message) {
        System.out.println("\n  [SUCCESS] " + message);
    }

    /**
     * Prints an error message.
     *
     * @param message the error message
     */
    private static void printError(String message) {
        System.out.println("\n  [ERROR] " + message);
    }

    /** Prints the goodbye message when the user exits. */
    private static void printGoodbye() {
        System.out.println("\n=======================================================");
        System.out.println("  Thank you for using the Employee Management System.");
        System.out.println("  Goodbye!");
        System.out.println("=======================================================\n");
    }

    // ============================================================
    //  UI HELPERS — Input Reading
    // ============================================================

    /**
     * Reads a non-empty string from the user.
     *
     * @param prompt the prompt to display before reading input
     * @return the string entered by the user (may be empty for update fields)
     */
    private static String readStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Reads an integer from the user. Keeps prompting until a valid integer is given.
     *
     * @param prompt the prompt to display before reading input
     * @return the valid integer entered by the user
     */
    private static int readIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                printError("Please enter a valid whole number.");
            }
        }
    }

    /**
     * Reads a positive double (decimal number) from the user.
     * Keeps prompting until a valid non-negative value is entered.
     *
     * @param prompt the prompt to display before reading input
     * @return the valid double value entered by the user
     */
    private static double readDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value < 0) {
                    printError("Salary cannot be negative. Please try again.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                printError("Please enter a valid numeric value (e.g., 55000.00).");
            }
        }
    }
}
