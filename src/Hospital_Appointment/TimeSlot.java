package Hospital_Appointment;

import java.util.Date;

public class TimeSlot {
    Date startTime;
    Date endTime;

    public TimeSlot(Date startTime, Date endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public boolean overlaps(TimeSlot other) {
        return startTime.before(other.endTime) &&
                endTime.after(other.startTime);
    }
}
