import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class EditEvent {
    private static final Scanner scanner = new Scanner(System.in);

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public static void editing(List<Event> events) {
        if (events.isEmpty()) {
            System.out.println("Нет мероприятий.");
            return;
        }


        System.out.println("Текущие мероприятия:");
        events.forEach(System.out::println);

        System.out.print("Введите ID мероприятия для редактирования: \n ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Optional<Event> eventOpt = events.stream()
                .filter(e -> e.getId() == id)
                .findFirst();

        if (eventOpt.isEmpty()) {
            System.out.println("Мероприятие с ID " + id + " не найдено.");
            return;
        }

        Event event = eventOpt.get();

        // Редактирование названия
        System.out.println("Текущее название: " + event.getName());
        System.out.print("Введите новое название или нажмите Enter, чтобы оставить как есть: \n");

        String newName = scanner.nextLine().trim();
        if (!newName.isEmpty()) {
            event.setName(newName);
        }

        // Редактирование даты и времени
        while (true) {
            System.out.print("Введите новую дату и время в формате 'dd.mm.yyyy HH:mm' (или 'отмена' для пропуска): \n ");
            String input = scanner.nextLine().trim();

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




        System.out.print("Введите новое количество участников (Enter — пропустить): \n");

        String newCount = scanner.nextLine().trim();

        if (!newCount.isEmpty()) {
            try {
                int count = Integer.parseInt(newCount);
                if (count >= 0) {
                    event.setCountParticipants(count);
                }
            } catch (NumberFormatException ignored) {
                System.out.println("Неверное число.");
            }
        }

        System.out.println("Введите новый адрес мероприятия (Enter — пропустить): \n");
        String place = scanner.nextLine().trim();
        if(!place.isEmpty()){
            event.setAddress(place);
        }
        events.forEach(System.out::println);
    }
}
