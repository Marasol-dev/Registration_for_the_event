import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class AddEvent {


    static Scanner csr = new Scanner(System.in);

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");



    public static void add(List<Event> events) {

        System.out.println("напишите id мероприятия ");
        int id = csr.nextInt();
        csr.nextLine();

        System.out.println("Введите название мероприятия ");
        String name = csr.nextLine();


        System.out.println("Введите дату и время (пример: 25.11.2025 21:09): ");
        String dateString = csr.nextLine();
        LocalDateTime newDateTime = LocalDateTime.parse(dateString, FORMATTER);



        System.out.println("Введите кол-во людей на мероприятии");
        int count = csr.nextInt();
        csr.nextLine();

        System.out.println("Введите адрес мероприятия ");
        String adress = csr.nextLine();


        Event event = new Event(id,name,newDateTime ,count,adress);
        events.add(event);
        System.out.println("Мероприятие добавлено!");
    }
}
