import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class AddEvent {


    private static Scanner csr = new Scanner(System.in);

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");



    public static void add(List<Event> events) {

        while (true) {
            System.out.println("Режим добавления");
            String idStr = readLine("Напишите id мероприятия Для выхода из меню напишите - (0 — выход)");

            if (idStr.equals("0")) {
                System.out.println("Выход из режима добавления");
                return;
            }


            int id = Integer.parseInt(idStr);



            System.out.println("Введите название мероприятия ");
            String name = csr.nextLine();

            LocalDateTime newDateTime = null;
            while (newDateTime ==  null) {
                String dateString = readLine("Введите дату и время (пример: 25.11.2025 21:09): ");
                try {
                    newDateTime = LocalDateTime.parse(dateString, FORMATTER);

                }catch (Exception e){
                    System.out.println("Неверный формат (пример: 25.11.2025 21:09):");
                }
            }




            System.out.println("Введите кол-во людей на мероприятии");
            int count = csr.nextInt();
            csr.nextLine();

            System.out.println("Введите адрес мероприятия ");
            String adress = csr.nextLine();


            Event event = new Event(id, name, newDateTime, count, adress);
            events.add(event);
            System.out.println("Мероприятие добавлено!");
        }
    }
    private static String readLine(String prompt) {
        System.out.print(prompt + "\n> ");
        return csr.nextLine().trim();
    }
}
