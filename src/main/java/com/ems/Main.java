package com.ems;

public class Main {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Ali Khan", 80_000);
        Employee emp2 = new Employee("Sara Ahmed", 120_000);

        printSummary(emp1);
        printSummary(emp2);
    }

    private static void printSummary(Employee emp) {
        System.out.printf(
                "Employee: %s | Monthly: Rs. %.2f | Annual: Rs. %.2f | Bonus: Rs. %.2f%n",
                emp.getName(),
                emp.getMonthlySalary(),
                emp.calculateAnnualSalary(),
                emp.calculateBonus()
        );
    }
}
