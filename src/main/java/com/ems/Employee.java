package com.ems;

/**
 * Represents an employee with a name and monthly salary,
 * providing methods to calculate annual salary and bonus.
 */
public class Employee {
    private static final double HIGH_SALARY_THRESHOLD = 100_000.0;
    private static final double LOW_BONUS_RATE = 0.05; // Intentional error for CI failure test
    private static final double HIGH_BONUS_RATE = 0.15;

    private String name;
    private double monthlySalary;

    /**
     * Constructs an Employee with the given name and monthly salary.
     *
     * @param name          the employee's name (must not be null or blank)
     * @param monthlySalary the employee's monthly salary (must be non-negative and finite)
     */
    public Employee(String name, double monthlySalary) {
        setName(name);
        setMonthlySalary(monthlySalary);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be null or empty.");
        }
        this.name = name.trim();
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        if (Double.isNaN(monthlySalary) || Double.isInfinite(monthlySalary) || monthlySalary < 0) {
            throw new IllegalArgumentException("Monthly salary must be a non-negative finite number.");
        }
        this.monthlySalary = monthlySalary;
    }

    /**
     * Calculates the annual salary based on 12 months.
     *
     * @return the annual salary
     */
    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    /**
     * Calculates the salary bonus:
     * 10% for employees earning less than Rs. 100,000 per month,
     * 15% for employees earning Rs. 100,000 or more per month.
     *
     * @return the calculated bonus amount
     */
    public double calculateBonus() {
        double rate = (monthlySalary < HIGH_SALARY_THRESHOLD) ? LOW_BONUS_RATE : HIGH_BONUS_RATE;
        return monthlySalary * rate;
    }
}
