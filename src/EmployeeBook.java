import java.util.Objects;

public class EmployeeBook {
    private final Employee[] employees;

    public EmployeeBook() {
        this.employees = new Employee[10];
    }

    // Метод для добавления сотрудника
    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    // Получить список всех сотрудников
    public void printAllEmployees() {
        System.out.println("Список всех сотрудников:");
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.toString());
            }
        }
    }

    // Подсчитать среднее значение зарплат
    public double calculateAverageSalary() {
        int sum = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                sum += employee.getSalary();
                count++;
            }
        }
        return count > 0 ? (double) sum / count : 0;
    }

    // Вывести значения налогов
    public void calculateTaxes(String taxType) {
        double totalTax = 0;

        for (Employee employee : employees) {
            if (employee != null) {
                int salary = employee.getSalary();
                double tax = 0;

                switch (taxType.toUpperCase()) {
                    case "PROPORTIONAL":
                        tax = salary * 0.13;
                        break;
                    case "PROGRESSIVE":
                        if (salary <= 150) {
                            tax = salary * 0.13;
                        } else if (salary <= 350) {
                            tax = salary * 0.17;
                        } else {
                            tax = salary * 0.21;
                        }
                        break;
                    default:
                        System.out.println("Неизвестный тип налога");
                        return;
                }
                totalTax += tax;
                System.out.printf("Сотрудник: %s, зарплата: %d, налог: %.2f%n",
                        employee.getFullName(), salary, tax);
            }
        }
        System.out.printf("Общая сумма налогов: %.2f%n", totalTax);
    }

    // Индексация зарплат по отделу
    public void indexSalariesByDepartment(int department, int percent) {
        System.out.printf("Индексация зарплат на %d%% для отдела %d:%n", percent, department);
        for (Employee employee : employees) {
            if (employee != null) {
                if (employee.getDepartment() != department) {
                    continue;
                }
                int oldSalary = employee.getSalary();
                int newSalary = oldSalary + (oldSalary * percent / 100);
                employee.setSalary(newSalary);
                System.out.printf("Сотрудник %s: %d -> %d%n",
                        employee.getFullName(), oldSalary, newSalary);
            }
        }
    }

    // Поиск первого сотрудника с зарплатой больше указанной
    public void findFirstEmployeeWithSalaryAbove(int department, int wage) {
        System.out.printf("Поиск первого сотрудника отдела %d с зарплатой > %d:%n", department, wage);
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null &&
                    employees[i].getDepartment() == department &&
                    employees[i].getSalary() > wage) {
                System.out.print("Найден на позиции " + i + ": ");
                employees[i].printShortInfo();
                break;
            }
        }
    }

    // Поиск сотрудников с зарплатой меньше указанной
    public void findEmployeesWithSalaryBelow(int wage, int employeeNumber) {
        System.out.printf("Поиск первых %d сотрудников с зарплатой < %d:%n", employeeNumber, wage);
        int found = 0;
        int index = 0;
        while (found < employeeNumber && index < employees.length) {
            if (employees[index] != null && employees[index].getSalary() < wage) {
                System.out.print("Найден на позиции " + index + ": ");
                employees[index].printShortInfo();
                found++;
            }
            index++;
            if (index == employees.length && found < employeeNumber) {
                System.out.println("Достигнут конец массива, найдено только " + found + " сотрудников");
                break;
            }
        }
    }

    // Проверка наличия сотрудника по зарплате
    public boolean containsEmployeeBySalary(Employee searchEmployee) {
        for (Employee employee : employees) {
            if (employee != null && employee.equals(searchEmployee)) {
                return true;
            }
        }
        return false;
    }

    // Поиск сотрудника по id
    public Employee findEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    // Дополнительный метод для получения количества сотрудников
    public int getEmployeeCount() {
        int count = 0;
        for (Employee employee : employees) {
            if (employee != null) count++;
        }
        return count;
    }
}
