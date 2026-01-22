package Hospital_Appointment;

import java.util.ArrayList;
import java.util.List;

public class AppointmentService {

    // DIP: Depend on the interface, not the concrete Appointment class
    private final List<IAppointment> appointments = new ArrayList<>();
    private final ISlotValidator validator;

    // DIP: The validator is "injected" through the constructor
    public AppointmentService(ISlotValidator validator) {
        this.validator = validator;
    }

    public synchronized void bookAppointment(IAppointment newAppt) {
        // SRP: Validation is handled by a dedicated object
        validator.validate(newAppt.getSlot());

        for (IAppointment appt : appointments) {
            if (!appt.isCancelled()
                    && appt.getDoctor().getId() == newAppt.getDoctor().getId()
                    && appt.getSlot().overlaps(newAppt.getSlot())) {

                throw new RuntimeException("Slot already booked for this doctor");
            }
        }

        appointments.add(newAppt);
        System.out.println("Appointment booked successfully");
    }

    public synchronized void cancelAppointment(Doctor doctor, TimeSlot slot) {
        for (IAppointment appt : appointments) {
            if (appt.getDoctor().getId() == doctor.getId()
                    && appt.getSlot().overlaps(slot)
                    && !appt.isCancelled()) {

                appt.cancel();
                System.out.println("Appointment cancelled");
                return;
            }
        }
        throw new RuntimeException("Appointment not found");
    }
}