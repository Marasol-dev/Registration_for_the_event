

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

        System.out.println("=== ДОБАВЛЕНИЕ МЕРОПРИЯТИЙ ===");

        // Добавляем первое мероприятие
        System.out.println("\n--- Мероприятие 1 ---");
        AddEvent.add(events);

        // Добавляем второе мероприятие
        System.out.println("\n--- Мероприятие 2 ---");
        AddEvent.add(events);

        // Показываем все добавленные мероприятия
        System.out.println("\n=== ВСЕ ДОБАВЛЕННЫЕ МЕРОПРИЯТИЯ ===");
        for (Event event : events) {
            System.out.println(event);
        }
        System.out.println("\n--- сделайте изменения: ");
        EditEvent.editing(events);



    }
}