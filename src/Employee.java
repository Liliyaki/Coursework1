public class Employee {
    public Employee(int department, String name, int salary) {
        this.department = department;
        this.name = name;
        this.salary = salary;
        this.id = counter++;
    }

    private int department;
    private String name;
    private int salary;
    private int id;
    private static int counter = 1;

    public int getDepartment() {
        return this.department;
    }

    public String getName() {
        return this.name;
    }

    public int getSalary() {
        return this.salary;
    }
    public int getId() {
        return this.id;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee employee = (Employee) o;
        return salary == employee.salary;
    }

    public String toString() {
        return "Отдел- " + this.department + ". Ф.И.О. сотрудника - " + this.name + ". Зарплата - " + this.salary + ". id- " + this.id;
    }

    public void printShortInfo() {
        System.out.println("Ф.И.О. сотрудника - " +this.name + ". Зарплата сотрудника - " + this.salary);
    }
}
