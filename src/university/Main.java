package university;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Faculty faculty = new Faculty("Факультет компьютерных наук");
        Institute institute = new Institute("Кафедра программирования", "г. Воронеж, Университетская площадь, 1");
        faculty.addInstitute(institute);

        System.out.println("=== Регистрация сотрудников ===");
        System.out.print("Введите ФИО декана: ");
        String deanName = readLineOrDefault(scanner, "Иванов Иван Иванович");
        System.out.print("Введите e-mail декана: ");
        String deanEmail = readLineOrDefault(scanner, "dean@university.ru");

        AdministrativeEmployee dean = new AdministrativeEmployee(1001, deanName, deanEmail);
        faculty.setDean(dean);

        System.out.print("Введите ФИО научного сотрудника: ");
        String researcherName = readLineOrDefault(scanner, "Петров Пётр Петрович");
        System.out.print("Введите e-mail научного сотрудника: ");
        String researcherEmail = readLineOrDefault(scanner, "researcher@university.ru");
        System.out.print("Введите область исследований: ");
        String researchArea = readLineOrDefault(scanner, "Информационные технологии");

        ResearchAssociate researcher = new ResearchAssociate(
                1002, researcherName, researcherEmail, researchArea, List.of(institute));

        Lecturer lecturer = new Lecturer(
                1003, "Сидорова Анна Сергеевна", "lecturer@university.ru",
                "Программная инженерия", List.of(institute));

        Course course = new Course(501, "Объектно-ориентированное программирование", 4.0f);
        lecturer.teach(course);

        Project project = new Project(
                "Разработка университетской информационной системы",
                LocalDate.of(2026, 9, 1),
                LocalDate.of(2027, 5, 31));
        Participation participation = researcher.participateIn(project, 120);

        System.out.println("Количество сотрудников: " + Employee.getCounter());
        System.out.println("Факультет: " + faculty.getName());
        System.out.println("Декан: " + faculty.getDean());
        System.out.println("Кафедра: " + institute.getName());
        System.out.println("Адрес кафедры: " + institute.getAddress());
        System.out.println("Научный сотрудник: " + researcher);
        System.out.println("Область исследований: " + researcher.getFieldOfStudy());
        System.out.println("Преподаватель: " + lecturer);
        System.out.println("Ведёт курс: " + course.getName() + ", часов в неделю: " + course.getWeeklyDuration());
        System.out.println("Проект: " + project.getName());
        System.out.println("Период проекта: " + project.getStart() + " — " + project.getEnd());
        System.out.println("Часы участия научного сотрудника: " + participation.getHours());

        scanner.close();
    }

    private static String readLineOrDefault(Scanner scanner, String defaultValue) {
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? defaultValue : value;
    }
}
