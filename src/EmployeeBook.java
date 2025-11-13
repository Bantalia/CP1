
//7 Создайте класс EmployeeBook c полем типа Employee[10],
// которое будет выполнять роль хранилища для записей о сотрудниках.
public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public void printAllEmployees() {
        for (Employee emp : employees) {
            if (emp == null) break;
            System.out.println(emp);
        }
    }

    //Подсчитать среднее значение зарплат.
    public double averageSalary() {
        double sum = 0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp == null) break;
            sum += emp.getSalary();
            count++;
        }
        return count > 0 ? sum / count : 0;
    }

    //Вывести значения налогов. (PROPORTIONAL или PROGRESSIVE)
    public void printTaxes(String taxType) {
        for (Employee emp : employees) {
            if (emp == null) break;
            double tax = 0;
            switch (taxType) {
                case "PROPORTIONAL":
                    tax = emp.getSalary() * 0.13;
                    break;
                case "PROGRESSIVE":
                    double s = emp.getSalary();
                    if (s <= 150) tax = s * 0.13;
                    else if (s <= 350) tax = s * 0.17;
                    else tax = s * 0.21;
                    break;
                default:
                    System.out.println("Неверный тип налога");
                    return;
            }
            System.out.println(emp.getFullName() + " pays tax: " + tax);
        }
    }

    // Индексация зарплаты для сотрудников заданного отдела на заданный процент
    public void indexSalaryByDepartment(int department, double percent) {
        for (Employee emp : employees) {
            if (emp == null) break;
            if (emp.getDepartment() != department) continue;
            double oldSalary = emp.getSalary();
            if (oldSalary == 0) continue;  // Пропуск, если не меняем зарплату
            double newSalary = oldSalary * (1 + percent / 100);
            emp.setSalary(newSalary);
        }
    }

    // Вывести первого сотрудника отдела с зарплатой больше заданной, с выводом порядкового номера
    public void printFirstEmployeeAboveSalary(int department, double salaryThreshold) {
        for (int i = 0; i < employees.length; i++) {
            Employee emp = employees[i];
            if (emp == null) break;
            if (emp.getDepartment() == department && emp.getSalary() > salaryThreshold) {
                System.out.printf("Employee #%d: ", i + 1);
                emp.printShortInfo();
                break;
            }
        }
    }

    //Вывести первые employeeNumber сотрудников с зарплатой меньше wage (while + break)
    public void printFirstNEmployeesBelowSalary(double wage, int employeeNumber) {
        int count = 0;
        int i = 0;
        while (count < employeeNumber && i < employees.length) {
            Employee emp = employees[i];
            if (emp == null) break;
            if (emp.getSalary() < wage) {
                emp.printShortInfo();
                count++;
                if (count == employeeNumber) break;
            }
            i++;
        }
    }

    // Проверка, есть ли сотрудник в массиве (по equals и по зарплате)
    public boolean contains(Employee employee) {
        for (Employee emp : employees) {
            if (emp.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                {
                    return true;
                }
            }
        }
        return false;
    }

    // Получить сотрудника по id
    public Employee getEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp == null) break;
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }
}
