import java.time.LocalDateTime;
import java.util.Objects;

public class Event {
    private int id;
    private String name;
    private LocalDateTime localDateTime;
    private int countParticipants;
    private String address;

    public Event(int id, String name, LocalDateTime localDateTime, int countParticipants, String address) {
        this.id = id;
        this.name = name;
        this.localDateTime = localDateTime;
        this.countParticipants = countParticipants;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    public int getCountParticipants() {
        return countParticipants;
    }

    public void setCountParticipants(int countParticipants) {
        this.countParticipants = countParticipants;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Event event = (Event) o;
        return id == event.id && countParticipants == event.countParticipants && Objects.equals(name, event.name) && Objects.equals(localDateTime, event.localDateTime) && Objects.equals(address, event.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, localDateTime, countParticipants, address);
    }

    @Override
    public String toString() {
        return "Event{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", localDateTime=" + localDateTime +
                ", countParticipants=" + countParticipants +
                ", address='" + address + '\'' +
                '}';
    }
}
