package Hospital_Appointment;

public interface IAppointment {
    Doctor getDoctor();
    TimeSlot getSlot();
    boolean isCancelled();
    void cancel();
}