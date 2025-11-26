import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class EditEvent {
    private static final Scanner scanner = new Scanner(System.in);

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public static void editing(List<Event> events) {
        while (true) {
            System.out.println("Текущие мероприятия:");
            events.forEach(System.out::println);

            String idStr = readLine("Введите ID мероприятия для редактирования (0 — выход): ");
            if (idStr.equals("0")) {
                System.out.println("Выход из режима редактирования.");
                return;
            }

            int id;
            try {
                id = Integer.parseInt(idStr);
            } catch (NumberFormatException e) {
                System.out.println("Неверный ID. Ожидалось целое число.");
                continue;
            }

            Optional<Event> eventOpt = events.stream()
                    .filter(e -> e.getId() == id)
                    .findFirst();

            if (eventOpt.isEmpty()) {
                System.out.println("Мероприятие с ID " + id + " не найдено.");
                continue;
            }

            Event event = eventOpt.get();

            // Редактирование названия
            String newName = readLine("Текущее название: " + event.getName() +
                    "\nВведите новое название или Enter, чтобы оставить: ");
            if (!newName.isEmpty()) {
                event.setName(newName);
            }

            // Редактирование даты
            while (true) {
                String input = readLine("Новая дата (dd.MM.yyyy HH:mm) или 'отмена': ");
                if (input.equalsIgnoreCase("отмена")) {
                    break;
                }
                try {
                    LocalDateTime newDateTime = LocalDateTime.parse(input, FORMATTER);
                    event.setLocalDateTime(newDateTime);
                    break;
                } catch (Exception e) {
                    System.out.println("Неверный формат. Пример: 10.11.2025 15:30");
                }
            }

            // Редактирование количества участников
            String newCount = readLine("Новое количество участников (Enter — пропустить): ");
            if (!newCount.isEmpty()) {
                try {
                    int count = Integer.parseInt(newCount);
                    if (count >= 0) {
                        event.setCountParticipants(count);
                    } else {
                        System.out.println("Количество не может быть отрицательным.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Неверное число.");
                }
            }

            // Редактирование адреса
            String newAddress = readLine("Новый адрес (Enter — пропустить): ");
            if (!newAddress.isEmpty()) {
                event.setAddress(newAddress);
            }

            System.out.println("Мероприятие обновлено!");
            System.out.println(event);
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt + "\n> ");
        return scanner.nextLine().trim();
    }
}
