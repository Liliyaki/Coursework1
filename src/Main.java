//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EmployeeBook employeeBook = new EmployeeBook();
        boolean employee1 = employeeBook.addEmployee(new Employee(1, "Иван Иванович Иванов", 150));
        boolean employee2 = employeeBook.addEmployee(new Employee(5, "Петр Петрович Петров", 250));
        boolean employee3 = employeeBook.addEmployee(new Employee(2, "Степан Степанович Степанов", 50));
        boolean employee4 = employeeBook.addEmployee(new Employee(3, "Анатолий Иванович Полено", 20));
        boolean employee5 = employeeBook.addEmployee(new Employee(5, "Геннадий Петрович Букин", 40));
        boolean employee6 = employeeBook.addEmployee(new Employee(4, "Елена Владимировна Полено", 450));
        boolean employee7 = employeeBook.addEmployee(new Employee(3, "Дарья Евкакиевна Букина", 120));
        boolean employee8 = employeeBook.addEmployee(new Employee(2, "Евгений Варфоломеевич Степанов", 300));
        boolean employee9 = employeeBook.addEmployee(new Employee(4, "Дарья Евкакиевна Букина", 120));
        boolean employee10 = employeeBook.addEmployee(new Employee(1, "Светлана Геннадьевна Букина", 200));
        boolean employee11 = employeeBook.addEmployee(new Employee(3, "Роман Геннадьевич Букин", 110));
        System.out.println("Добавление сотрудника 11: " + employee11);
        employeeBook.printAllEmployees();
        Employee firstEmployee = employeeBook.getEmployeeById(3);
            firstEmployee.printShortInfo();
        Employee secondEmployee = employeeBook.getEmployeeById(4);
            secondEmployee.printShortInfo();
    }
}