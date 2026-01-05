package Hospital_Appointment;

public class Appointment {
    private Doctor doctor;
    private Patient patient;
    private TimeSlot slot;
    private boolean cancelled;

    public Appointment(Doctor doctor, Patient patient, TimeSlot slot) {
        this.doctor = doctor;
        this.patient = patient;
        this.slot = slot;
        this.cancelled = false;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public TimeSlot getSlot() {
        return slot;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void cancel() {
        this.cancelled = true;
    }
}
