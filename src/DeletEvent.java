import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class DeletEvent {
    public static Scanner sc = new Scanner(System.in);

    public static void delEvent(List<Event> events) {


        while (true) {
            events.forEach(System.out::println);
            String idStr = readLine("Текущие мероприятия, выбирите нужное для удоления, либо введите - (0 — выход)а" );

            if (idStr.equals("0")) {
                System.out.println("Выход из режима удаления.");
                return;
            }
            List<Event> collect = events.stream()
                    .filter(event -> event.getId() != Integer.parseInt(idStr))
                    .toList();

            events.clear();
            events.addAll(collect);

        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt + "\n> ");
        return sc.nextLine().trim();
    }
}
