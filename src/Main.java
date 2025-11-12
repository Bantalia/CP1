//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        // Наполняем 11 сотрудниками, выводим результат
        for (int i = 1; i <= 11; i++) {
            Employee e = new Employee("Employee " + i, i % 5 + 1, 50 + (i * 10));
            boolean added = book.addEmployee(e);
            System.out.println("Adding Employee " + i + ": " + added);
        }
// Проверьте корректность работы всех методов.
        System.out.println("\nСписок всех сотрудников:");
        book.printAllEmployees();

        System.out.println("\nСредняя зарплата: " + book.averageSalary());

        System.out.println("\nНалоги (PROPORTIONAL):");
        book.printTaxes("PROPORTIONAL");

        System.out.println("\nНалоги (PROGRESSIVE):");
        book.printTaxes("PROGRESSIVE");

              Employee testEmployee = new Employee("Test", 1, 100);
        System.out.println("\nПроверка наличия сотрудника с зарплатой 100: " + book.contains(testEmployee));

        System.out.println("\nПоиск сотрудника по id = 5:");
        Employee empById = book.getEmployeeById(5);
        System.out.println(empById != null ? empById : "Сотрудник не найден");
    }
}