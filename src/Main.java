public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        // Тест 1: Добавление сотрудников
        System.out.println("=== Тест 1: Добавление сотрудников ===");
        for (int i = 1; i <= 11; i++) {
            Employee emp = new Employee(
                    "Сотрудник " + i,
                    (i % 5) + 1, // отделы 1-5
                    50 + (i * 30) // зарплаты от 80 до 350
            );
            boolean added = book.addEmployee(emp);
            System.out.println("Добавление сотрудника " + i + ": " + added);
        }

        // Тест 2: Вывод всех сотрудников
        System.out.println("\n=== Тест 2: Вывод всех сотрудников ===");
        book.printAllEmployees();

        // Тест 3: Средняя зарплата
        System.out.println("\n=== Тест 3: Средняя зарплата ===");
        System.out.println("Средняя зарплата: " + book.calculateAverageSalary());

        // Тест 4: Расчет налогов
        System.out.println("\n=== Тест 4: Пропорциональный налог ===");
        book.calculateTaxes("PROPORTIONAL");

        System.out.println("\n=== Тест 4.1: Прогрессивный налог ===");
        book.calculateTaxes("PROGRESSIVE");

        // Тест 5: Индексация зарплат
        System.out.println("\n=== Тест 5: Индексация зарплат отдела 3 ===");
        book.indexSalariesByDepartment(3, 10);

        // Тест 6: Поиск первого сотрудника с зарплатой больше указанной
        System.out.println("\n=== Тест 6: Поиск сотрудника с зарплатой > 200 ===");
        book.findFirstEmployeeWithSalaryAbove(3, 200);

        // Тест 7: Поиск сотрудников с зарплатой меньше указанной
        System.out.println("\n=== Тест 7: Поиск 3 сотрудников с зарплатой < 150 ===");
        book.findEmployeesWithSalaryBelow(150, 3);

        // Тест 8: Проверка наличия сотрудника по зарплате
        System.out.println("\n=== Тест 8: Проверка наличия сотрудника ===");
        Employee testEmployee = new Employee("Тестовый", 1, 140);
        System.out.println("Есть ли сотрудник с зарплатой 140: " +
                book.containsEmployeeBySalary(testEmployee));

        // Тест 9: Поиск по id
        System.out.println("\n=== Тест 9: Поиск по id ===");
        Employee found = book.findEmployeeById(5);
        if (found != null) {
            System.out.println("Найден сотрудник с id 5: " + found);
        } else {
            System.out.println("Сотрудник с id 5 не найден");
        }

        // Тест 10: Проверка граничных случаев
        System.out.println("\n=== Тест 10: Граничные случаи ===");

        // Пустой массив
        EmployeeBook emptyBook = new EmployeeBook();
        System.out.println("Средняя зарплата в пустом массиве: " + emptyBook.calculateAverageSalary());

        // Поиск несуществующего сотрудника
        System.out.println("Поиск сотрудника с id 100: " + emptyBook.findEmployeeById(100));

        // Индексация в пустом массиве
        emptyBook.indexSalariesByDepartment(1, 10);
    }
}
