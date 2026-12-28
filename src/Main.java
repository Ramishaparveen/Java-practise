
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        // 1. Create ArrayList
        ArrayList<Employee> employees = new ArrayList<>();

        // 2. Create five employee objects

        Employee e1 = new Employee(
                101,
                "Rami",
                "rami@company.com",
                Department.IT,
                new ArrayList<>(List.of("Java", "SQL"))
        );

        Employee e2 = new Employee(
                102,
                "Siva",
                "siva@gmail.com",
                Department.HR,
                new ArrayList<>(List.of("Communication", "Excel"))
        );

        Employee e3 = new Employee(
                103,
                "Preethi",
                "preethi@company.com",
                Department.IT,
                new ArrayList<>(List.of("Python", "Java"))
        );

        Employee e4 = new Employee(
                104,
                "Nishu",
                "nishu@company.com",
                Department.FINANCE,
                new ArrayList<>(List.of("Excel"))
        );

        Employee e5 = new Employee(
                105,
                "Kishan",
                "kishan@company.com",
                Department.MARKETING,
                new ArrayList<>(List.of("Communication"))
        );

        // 3. Add employees to ArrayList

        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);
        employees.add(e5);

        // 4. Display employee details

        System.out.println("===== Employee Management System =====");

        for (Employee emp : employees) {

            if (emp.getId() == 101 || emp.getId() == 102) {

                System.out.println("\nEmployee: " + emp.getName());
                System.out.println("Department: " + emp.getDepartment());
                System.out.println("Skills: " + emp.getSkills());
            }
        }

        // 5. Display total employees

        System.out.println("\nTotal Employees: " + employees.size());

        // 6. Find employees in IT department

        System.out.println("\nEmployees in IT Department:");

        for (Employee emp : employees) {

            if (emp.getDepartment() == Department.IT) {
                System.out.println(emp.getName());
            }
        }

        // 7. Find unique skills using HashSet

        Set<String> uniqueSkills = new HashSet<>();

        for (Employee emp : employees) {
            uniqueSkills.addAll(emp.getSkills());
        }

        System.out.println("\nUnique Skills:");

        System.out.println(String.join(", ", uniqueSkills));

        // 8. Convert employee names to uppercase

        System.out.println("\nEmployee Name in Uppercase:");

        System.out.println(e1.getName().toUpperCase());

        // 9. Validate email addresses

        System.out.println("\nEmail Validation:");

        for (Employee emp : employees) {

            if (emp.getId() == 101 || emp.getId() == 102) {

                if (emp.getEmail().endsWith("@company.com")) {
                    System.out.println(emp.getEmail() + " - Valid");
                } else {
                    System.out.println(emp.getEmail() + " - Invalid");
                }
            }
        }

        // 10. Search employee by name

        String keyword = "ram";

        System.out.println("\nSearch Employee by Name: \"" + keyword + "\"");

        System.out.println("\nResult:");

        for (Employee emp : employees) {

            if (emp.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(emp.getName());
            }
        }

        // 11. Remove leading and trailing spaces

        System.out.println("\nTrim Employee Name:");

        String employeeName = "   Rami   ";

        System.out.println("Before: [" + employeeName + "]");

        System.out.println("After: [" + employeeName.trim() + "]");

    }
}
