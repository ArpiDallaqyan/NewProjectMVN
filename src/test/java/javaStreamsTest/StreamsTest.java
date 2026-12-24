package javastreamsTest;

import javaStreams.Apartment;
import methodReference.Employee;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class StreamsTest {
    @Test
    public void javaStreamsTest() {
        List<Integer> numbers = List.of(15, 26, 3, 24, 51, 1, 98);

        List<Integer> filteredNumbers = new ArrayList<>(
                numbers.stream()
                        .filter(number -> number % 2 == 0)
                        .map(number -> number * 10)
                        .toList()
        );

        System.out.println(filteredNumbers);

        List<Employee> employees = List.of(new Employee("Ani", 19, 100000, 1),
                new Employee("Anna", 35, 300000, 6),
                new Employee("Mark", 25, 200000, 3),
                new Employee("Liana", 28, 160000, 2));

        List<String> names = new ArrayList<>(
                employees.stream()
                        .map(Employee::getName)
                        .map(String::trim)
                        .map(String::toUpperCase)
                        .sorted()
                        .toList());

        System.out.println(names);

        List<Apartment> apartments = List.of(
                new Apartment("Northern Ave 12, Centre, Yerevan", 3, true),
                new Apartment("Komitas Ave 45, Arabkir, Yerevan", 2, true),
                new Apartment("Tumanyan St 28, Centre, Yerevan", 4, false),
                new Apartment("Gai Ave 19, Nor Nork, Yerevan", 2, false),
                new Apartment("Mashtots Ave 50, Centre, Yerevan", 1, true),
                new Apartment("Baghramyan Ave 7, Shengavit, Yerevan", 3, true)
        );

        List<String> centerBalconyAddresses = new ArrayList<>(
                apartments
                .stream()
                .filter(Apartment::isBalconyPresence)
                .map(Apartment::getAddress)
                .filter(address -> address.contains("Centre"))
                        .toList());

        System.out.println(centerBalconyAddresses);

    }
}