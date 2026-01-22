
package Hospital_Appointment;

public class Appointment implements IAppointment {
    private final Doctor doctor;
    private final Patient patient;
    private final TimeSlot slot;
    private boolean cancelled;

    public Appointment(Doctor doctor, Patient patient, TimeSlot slot) {
        this.doctor = doctor;
        this.patient = patient;
        this.slot = slot;
        this.cancelled = false;
    }

    @Override public Doctor getDoctor() { return doctor; }
    @Override public TimeSlot getSlot() { return slot; }
    @Override public boolean isCancelled() { return cancelled; }
    @Override public void cancel() { this.cancelled = true; }

    public Patient getPatient() { return patient; }
}