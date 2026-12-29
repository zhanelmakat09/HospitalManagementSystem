public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = "Not assigned";
        this.time = "Not assigned";
        this.room = "Not assigned";
        setDate(date);
        setTime(time);
        setRoom(room);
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

    public boolean setDate(String date) {
        if (!Person.isValidText(date)) {
            return false;
        }
        this.date = date;
        return true;
    }

    public boolean setTime(String time) {
        if (!Person.isValidText(time)) {
            return false;
        }
        this.time = time;
        return true;
    }

    public boolean setRoom(String room) {
        if (!Person.isValidText(room)) {
            return false;
        }
        this.room = room;
        return true;
    }

    @Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }
}
