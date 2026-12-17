package com.ems;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmployeeTest {

    private static final double DELTA = 0.001;

    @Test
    void testCalculateAnnualSalary() {
        Employee emp = new Employee("Ali Khan", 75_000);
        assertEquals(900_000.0, emp.calculateAnnualSalary(), DELTA);
    }

    @Test
    void testBonusBelowThreshold() {
        Employee emp = new Employee("Bilal Raza", 80_000);
        assertEquals(8_000.0, emp.calculateBonus(), DELTA);
    }

    @Test
    void testBonusAtThreshold() {
        Employee emp = new Employee("Sara Ahmed", 100_000);
        assertEquals(15_000.0, emp.calculateBonus(), DELTA);
    }

    @Test
    void testBonusAboveThreshold() {
        Employee emp = new Employee("Zainab Tariq", 150_000);
        assertEquals(22_500.0, emp.calculateBonus(), DELTA);
    }

    @Test
    void testZeroSalaryIsAllowed() {
        Employee emp = new Employee("Intern", 0);
        assertEquals(0.0, emp.calculateAnnualSalary(), DELTA);
        assertEquals(0.0, emp.calculateBonus(), DELTA);
    }

    @Test
    void testInvalidNegativeSalaryInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Invalid", -10_000));
    }

    @Test
    void testInvalidNegativeSalaryInSetter() {
        Employee emp = new Employee("Valid", 50_000);
        assertThrows(IllegalArgumentException.class, () -> emp.setMonthlySalary(-1));
    }

    @Test
    void testInvalidNonFiniteSalary() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("NaN", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new Employee("Inf", Double.POSITIVE_INFINITY));
    }
}
