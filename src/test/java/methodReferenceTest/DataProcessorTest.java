package methodReferenceTest;

import methodReference.Employee;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static methodReference.DataProcessor.process;

    public class DataProcessorTest {

        @Test
        public void dataProcessorTesting() {
            List<Employee> employees = List.of(
                    new Employee("Arpi", 22, 2000, 1),
                    new Employee("Anna", 64, 1200, 30),
                    new Employee("Mane", 35, 2800, 3)
            );

            List<String> employeeNames = process(employees, Employee::extractEmployeeName);
            Assert.assertEquals(employeeNames, List.of("Arpi", "Anna", "Mane"));

            List<String> levels = process(employees, Employee::seniorityLevel);
            Assert.assertEquals(levels, List.of("Mid", "Senior", "Mid"));

            List<String> salaries = process(employees, Employee::salarySummary);
            Assert.assertEquals(salaries, List.of("Arpi: $2000", "Anna: $1200", "Mane: $2800"));

            List<Double> bonuses = process(employees, Employee::calculateBonus);
            Assert.assertEquals(bonuses, List.of(0.0, 120.0, 280.0));

            List<String> reducedEmployees = process(employees, Employee::ageVerification);
            Assert.assertEquals(reducedEmployees, List.of("is not reduced", "is being reduced", "is not reduced"));
        }
    }
