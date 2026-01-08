package org.example;

import org.example.models.Employee;
import org.example.models.Job;
import org.example.service.impl.EmployeeImpl;
import org.example.service.impl.JobImpl;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {

        EmployeeImpl employeeService = new EmployeeImpl();
        JobImpl jobService = new JobImpl();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println("1 - Создать таблицу сотрудников");
            System.out.println("2 - Добавить сотрудника");
            System.out.println("3 - Показать всех сотрудников");
            System.out.println("4 - Обновить сотрудника");
            System.out.println("5 - Найти сотрудника по email");
            System.out.println("6 - Показать сотрудника по ID");
            System.out.println("7 - Показать сотрудников по позиции");
            System.out.println("8 - Создать таблицу должностей");
            System.out.println("9 - Добавить должность");
            System.out.println("10 - Показать должность по ID");
            System.out.println("11 - Получить должность сотрудника");
            System.out.println("12 - Сортировка должностей по опыту");
            System.out.println("13 - Удалить колонку description из jobs");
            System.out.println("0 - Выход");

            int choice = scanner.nextInt();
            scanner.nextLine(); // убираем остаток строки

            switch (choice) {
                case 1 -> employeeService.createEmployee();
                case 2 -> {
                    System.out.println("Введите имя:");
                    String firstName = scanner.nextLine();
                    System.out.println("Введите фамилию:");
                    String lastName = scanner.nextLine();
                    System.out.println("Введите возраст:");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите email:");
                    String email = scanner.nextLine();
                    System.out.println("Введите job_id:");
                    int jobId = scanner.nextInt();
                    scanner.nextLine();

                    Employee emp = new Employee();
                    emp.setFirstName(firstName);
                    emp.setLastName(lastName);
                    emp.setAge(age);
                    emp.setEmail(email);
                    emp.setJobId(jobId);

                    employeeService.addEmployee(emp);
                }
                case 3 -> {
                    System.out.println("Все сотрудники:");
                    for (Employee e : employeeService.getAllEmployees()) {
                        System.out.println(e);
                    }
                }
                case 4 -> {
                    System.out.println("Введите ID сотрудника для обновления:");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Новое имя:");
                    String firstName = scanner.nextLine();
                    System.out.println("Новая фамилия:");
                    String lastName = scanner.nextLine();
                    System.out.println("Новый возраст:");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Новый email:");
                    String email = scanner.nextLine();
                    System.out.println("Новый job_id:");
                    int jobId = scanner.nextInt();
                    scanner.nextLine();

                    Employee emp = new Employee();
                    emp.setFirstName(firstName);
                    emp.setLastName(lastName);
                    emp.setAge(age);
                    emp.setEmail(email);
                    emp.setJobId(jobId);

                    employeeService.updateEmployee(id, emp);
                }
                case 5 -> {
                    System.out.println("Введите email для поиска:");
                    String email = scanner.nextLine();
                    Employee e = employeeService.findByEmail(email);
                    System.out.println(e != null ? e : "Сотрудник не найден");
                }
                case 6 -> {
                    System.out.println("Введите ID сотрудника:");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    Map<Employee, Job> map = employeeService.getEmployeeById(id);
                    map.forEach((emp, job) -> System.out.println(emp + " | " + job));
                }
                case 7 -> {
                    System.out.println("Введите позицию для поиска:");
                    String pos = scanner.nextLine();
                    List<Employee> list = employeeService.getEmployeeByPosition(pos);
                    list.forEach(System.out::println);
                }
                case 8 -> jobService.createJobTable();
                case 9 -> {
                    System.out.println("Введите должность:");
                    String position = scanner.nextLine();
                    System.out.println("Введите профессию:");
                    String profession = scanner.nextLine();
                    System.out.println("Введите описание:");
                    String desc = scanner.nextLine();
                    System.out.println("Введите опыт:");
                    int exp = scanner.nextInt();
                    scanner.nextLine();

                    Job job = new Job();
                    job.setPosition(position);
                    job.setProfession(profession);
                    job.setDescription(desc);
                    job.setExperience(exp);

                    jobService.addJob(job);
                }
                case 10 -> {
                    System.out.println("Введите ID должности:");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    Job job = jobService.getJobById(id);
                    System.out.println(job != null ? job : "Должность не найдена");
                }
                case 11 -> {
                    System.out.println("Введите ID сотрудника:");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    Job job = jobService.getJobByEmployeeId(id);
                    System.out.println(job != null ? job : "Должность не найдена");
                }
                case 12 -> {
                    System.out.println("Введите 'asc' или 'desc':");
                    String order = scanner.nextLine();
                    List<Job> jobs = jobService.sortByExperience(order);
                    jobs.forEach(System.out::println);
                }
                case 13 -> jobService.deleteDescriptionColumn();
                case 0 -> {
                    System.out.println("Выход...");
                    return;
                }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }
    }

