public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = isValidText(date)
                ? date.trim() : "Not assigned";
        this.time = isValidText(time)
                ? time.trim() : "Not assigned";
        this.room = isValidText(room)
                ? room.trim() : "Not assigned";
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Date: " + date +
                ", Time: " + time +
                ", Room: " + room;
    }
}
