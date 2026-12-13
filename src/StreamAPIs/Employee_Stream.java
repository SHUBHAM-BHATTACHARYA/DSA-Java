package StreamAPIs;

import StreamAPIs.Entity.Employee;

import java.util.*;
import java.util.stream.Collectors;

public class Employee_Stream {

    public static void Group_Employees_by_city(List<Employee> employees){
        Map<String, List<Employee>> empByCity = employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity));
        System.out.println(empByCity);

        // Employee::getCity is a method reference (shorthand for emp -> emp.getCity())
    }

    public static void Group_Employees_by_age(List<Employee> employees){
        Map<Integer, List<Employee>> empByAge = employees.stream()
                .collect(Collectors.groupingBy(Employee::getAge));
        System.out.println(empByAge);
    }

    public static void Count_of_Male_and_Female_Employees(List<Employee> employees){
        Map<String, Long> noOfMaleAndFemaleEmployees = employees.stream()
                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
        System.out.println(noOfMaleAndFemaleEmployees);
    }

    public static void Count_of_male_and_female_present_in_each_department(List<Employee> employees){
        Map<String, Map<String, Long>> genderMapInDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDeptName, Collectors.groupingBy(Employee::getGender, Collectors.counting())));
        System.out.println(genderMapInDept);
    }

    public static void Names_of_all_distinct_departments(List<Employee> employees){
        List<String> distinctDept = employees.stream()
                .map(Employee::getDeptName)
                .distinct()
                .collect(Collectors.toList());
        System.out.println(distinctDept);
    }

    public static void Employee_Age_Greater_Than_28(List<Employee> employees){
        List<Employee> employeeAgeGreater28 = employees.stream()
                .filter(employee -> employee.getAge() > 28)
                .collect(Collectors.toList());
        System.out.println(employeeAgeGreater28);
    }

    public static void Find_Maximum_Age_Employee(List<Employee> employees){
        Optional<Employee> maxAgeEmployee = employees.stream()
                .max(Comparator.comparingInt(Employee::getAge));
        System.out.println(maxAgeEmployee);
    }

    public static void Average_Age_Male_And_Female_Employees(List<Employee> employees){
        Map<String, Double> avgAge = employees.stream()
                        .collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingInt(Employee::getAge)));
        System.out.println(avgAge);
    }

    public static void Average_Age_Male_And_Female_Employees_Each_Department(List<Employee> employees){
        Map<String, Map<String, Double>> avgAgeDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDeptName, Collectors.groupingBy(Employee::getGender, Collectors.averagingInt(Employee::getAge))));
        System.out.println(avgAgeDepartment);
    }

    public static void Number_Employees_Each_Department(List<Employee> employees){
        Map<String, Long> avgAgeDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDeptName, Collectors.counting()));
        System.out.println(avgAgeDepartment);
    }

    public static void Find_Longest_Serving_Employees(List<Employee> employees){
        // Approach1
        Optional<Employee> seniorEmployee = employees.stream()
                        .min(Comparator.comparingInt(Employee::getYearOfJoining));
        System.out.println(seniorEmployee);

        // Approach2
        Optional<Employee> seniorEmployee2 = employees.stream()
                        .sorted(Comparator.comparingInt(Employee::getYearOfJoining))
                                .findFirst();
        System.out.println(seniorEmployee2);
    }

    public static void Find_Longest_Serving_Employees_Department(List<Employee> employees){
        Map<String, Optional<Employee>> seniorEmployee = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDeptName, Collectors.minBy(Comparator.comparing(Employee::getYearOfJoining))));
        System.out.println(seniorEmployee);
    }


    public static void main(String args[]){

        // Creating list of Employee objects
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Yanksha", 28, 123, "F", "HR", "Blore", 2020));
        employees.add(new Employee(2, "Francesca", 29, 120, "F", "HR", "Hyderabad", 2015));
        employees.add(new Employee(3, "Ramesh", 30, 115, "M", "HR", "Chennai", 2014));
        employees.add(new Employee(4, "Melanie", 32, 125, "F", "HR", "Chennai", 2013));

        employees.add(new Employee(5, "Padma", 22, 150, "F", "IT", "Noida", 2013));
        employees.add(new Employee(6, "Milad", 27, 140, "M", "IT", "Gurugram", 2017));
        employees.add(new Employee(7, "Uzma", 26, 130, "F", "IT", "Pune", 2016));
        employees.add(new Employee(8, "Ali", 23, 145, "M", "IT", "Trivandam", 2015));
        employees.add(new Employee(9, "Ram", 25, 160, "M", "IT", "Blore", 2010));

        // Group the Employees by city
        Group_Employees_by_city(employees);

        // Group the Employees by age
        Group_Employees_by_age(employees);

        // Find the count of male and female employees present in the organization
        Count_of_Male_and_Female_Employees(employees);

        // Find the count of male and female present in each department
        Count_of_male_and_female_present_in_each_department(employees);

        // Print the names of all distinct departments in the organization
        Names_of_all_distinct_departments(employees);

        // Print employee details whose age is greater than 28 in the organisation
        Employee_Age_Greater_Than_28(employees);

        // Find maximum age/oldest of employee in the organisation
        Find_Maximum_Age_Employee(employees);

        // Print Average age of Male and Female Employees in the organisation
        Average_Age_Male_And_Female_Employees(employees);

        // Print Average age of Male and Female Employees in each department
        Average_Age_Male_And_Female_Employees_Each_Department(employees);

        //Print the number of employees in each department
        Number_Employees_Each_Department(employees);

        // Find longest serving employees in the organization
        Find_Longest_Serving_Employees(employees);

        // Find longest serving employee in each department
        Find_Longest_Serving_Employees_Department(employees);
    }
}
