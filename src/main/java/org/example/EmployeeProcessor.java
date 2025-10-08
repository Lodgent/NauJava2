package org.example;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeProcessor {
    public static void main(String[] args) {
        // 3 задание
        System.out.println("Задание №3");
        EmployeeProcessor processor = new EmployeeProcessor();
        List<String> result = processor.transformToNameDepartment();
        processor.printResult(result);
    }

    private List<Employee> employees;

    public EmployeeProcessor() {
        employees = new ArrayList<>();
        initEmployees();
    }

    private void initEmployees() {
        employees.add(new Employee("Иванов И.И.", 35, "Отдел 131", 85000.00));
        employees.add(new Employee("Петров П.П.", 29, "Отдел 234", 72000.00));
        employees.add(new Employee("Сидорова С.С.", 42, "Отдел 11", 95000.00));
        employees.add(new Employee("Козлов К.К.", 31, "Отдел 33", 88000.00));
        employees.add(new Employee("Михайлова М.М.", 27, "Отдел 112", 78000.00));
    }

    public List<String> transformToNameDepartment() {
        return employees.stream()
                .map(e -> e.getFullName() + " - " + e.getDepartment())
                .collect(Collectors.toList());
    }

    public void printResult(List<String> result) {
        System.out.println("Результаты обработки:");
        for (String line : result) {
            System.out.println(line);
        }
    }

}
