

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Event> events = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n--- Выберите пункт из меню: ");
            System.out.println("1. Добавить событие");
            System.out.println("2. Редактировать событие");
            System.out.println("3. Удалить событие");
            System.out.println("4. Посмотреть весь список");
            System.out.println("5. Выйти");
            System.out.print("Выберите пункт: ");

            if (!sc.hasNextInt()) {
                System.out.println("Ошибка: введите число от 1 до 4!");
                sc.next(); // сброс некорректного ввода
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    AddEvent.add(events);
                    break;

                case 2:
                    EditEvent.editing(events);
                    break;

                case 3:
                    DeletEvent.delEvent(events);
                    break;
                case 4:
                    events.forEach(System.out::println);
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Не верный выбор");

            }

        }while (choice != 5);

        sc.close();
    }
}