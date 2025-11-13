public class Employee {
    private static int counter = 1; // статический счетчик для id
    private final int id;
    private String fullName;
    private int department; // 1..5
    private double salary; // 50..450

    public Employee(String fullName, int department, double salary) {
        this.id = counter++;
        this.fullName = fullName;
        setDepartment(department);
        setSalary(salary);
    }

    // 4. Создаём геттеры и сеттеры
    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getDepartment() {
        return department;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    // 6. Реализуем вывод информации

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Employee employee = (Employee) o;
        return Double.compare(employee.salary, salary) == 0;
    }

    @Override
    public String toString() {
        return id + " " + " Ф.И.О.- " + " " + this.fullName + " " + " Отдел № " + " " + this.department + " " + " Зарплата " + " " + this.salary;
    }

    public void printShortInfo() {
        System.out.println("Ф.И.О. " + fullName + " Зарплата " + salary);

    }
}
