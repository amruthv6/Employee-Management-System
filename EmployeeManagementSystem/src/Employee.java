/**
 * Employee class representing a single employee entity.
 * Demonstrates OOP concepts: encapsulation with private fields and public getters/setters.
 */
public class Employee {

    // Unique identifier for each employee
    private int id;

    // Employee's full name
    private String name;

    // Employee's department (e.g., HR, IT, Finance)
    private String department;

    // Employee's designation/job title
    private String designation;

    // Employee's salary
    private double salary;

    // Employee's email address
    private String email;

    /**
     * Constructor to create a new Employee with all required fields.
     *
     * @param id          Unique employee ID
     * @param name        Full name of the employee
     * @param department  Department the employee belongs to
     * @param designation Job title/designation of the employee
     * @param salary      Salary of the employee
     * @param email       Email address of the employee
     */
    public Employee(int id, String name, String department, String designation, double salary, String email) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.email = email;
    }

    // ==================== Getters ====================

    /** @return the employee ID */
    public int getId() {
        return id;
    }

    /** @return the employee's name */
    public String getName() {
        return name;
    }

    /** @return the employee's department */
    public String getDepartment() {
        return department;
    }

    /** @return the employee's designation */
    public String getDesignation() {
        return designation;
    }

    /** @return the employee's salary */
    public double getSalary() {
        return salary;
    }

    /** @return the employee's email address */
    public String getEmail() {
        return email;
    }

    // ==================== Setters ====================

    /** @param name the new name to set */
    public void setName(String name) {
        this.name = name;
    }

    /** @param department the new department to set */
    public void setDepartment(String department) {
        this.department = department;
    }

    /** @param designation the new designation to set */
    public void setDesignation(String designation) {
        this.designation = designation;
    }

    /** @param salary the new salary to set */
    public void setSalary(double salary) {
        this.salary = salary;
    }

    /** @param email the new email to set */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns a formatted string representation of the employee.
     * Used when displaying employee details to the user.
     *
     * @return formatted employee details
     */
    @Override
    public String toString() {
        return String.format(
            "+-------------------------------------------------+\n" +
            "| ID          : %-32d |\n" +
            "| Name        : %-32s |\n" +
            "| Department  : %-32s |\n" +
            "| Designation : %-32s |\n" +
            "| Salary      : %-32.2f |\n" +
            "| Email       : %-32s |\n" +
            "+-------------------------------------------------+",
            id, name, department, designation, salary, email
        );
    }
}
