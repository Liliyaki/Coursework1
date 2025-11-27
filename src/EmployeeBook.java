public class EmployeeBook {
    private final Employee[] employees;

    public EmployeeBook() {
        this.employees = new Employee[10];
    }

    public void printAllEmployees() {
        System.out.println("Список всех сотрудников: ");
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.toString());
            }
        }
    }
    public double averageSalary () {
        int count = 0;
        double totalSalary = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                totalSalary += employee.getSalary();
                count++;
            } else {
                break;
            }
        }
        if (count == 0) {
            return 0;
        }
        return totalSalary/count;
    }
    public void printTaxes(String taxType) {
        for (Employee employee : employees) {
            if (employee != null) {
                double tax = calculateTax(employee.getSalary(), taxType);
                System.out.println("Сотрудник: " + employee.getName() +
                        ", Зарплата: " + employee.getSalary() +
                        ", Налог: " + tax);
            } else {
                break;
            }
        }
    }

    private double calculateTax(double salary, String taxType) {
        switch (taxType) {
            case "PROPORTIONAL":
                return salary * 0.13;
            case "PROGRESSIVE":
                if (salary <= 150) {
                    return salary * 0.13;
                } else if (salary <= 350) {
                    return salary * 0.17;
                } else {
                    return salary * 0.21;
                }
            default:
                return 0;
        }
    }
    public void indexDepartmentSalaries(int department, double percentage) {
        for (Employee employee : employees) {
            if (employee == null) {
                continue;
            }

            if (employee.getDepartment() != department) {
                continue;
            }

            double newSalary = employee.getSalary() * (1 + percentage / 100);
            employee.setSalary((int) newSalary);
        }
    }
    public void findEmployeeInDepartmentWithSalary(int department, double minSalary) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }

            if (employees[i].getDepartment() == department && employees[i].getSalary() > minSalary) {
                System.out.print("Порядковый номер в списке: " + i + ", ");
                employees[i].printShortInfo();
                break;
            }
        }
    }
    public void findEmployeesWithSalaryLessThan(double wage, int employeeNumber) {
        int count = 0;
        int index = 0;

        while (index < employees.length) {
            if (employees[index] == null) {
                break;
            }

            if (employees[index].getSalary() < wage) {
                employees[index].printShortInfo();
                count++;

                if (count >= employeeNumber) {
                    break;
                }
            }

            index++;
        }
    }
    public boolean containsEmployeeBySalary(Employee employee) {
        for (Employee emp : employees) {
            if (emp == null) {
                break;
            }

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
                return true;
            }
        }
        return false;
    }
    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee == null) {
                break;
            }

            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

}
