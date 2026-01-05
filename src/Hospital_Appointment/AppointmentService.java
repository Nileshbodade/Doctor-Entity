package Hospital_Appointment;

import java.util.ArrayList;
import java.util.List;

public class AppointmentService {

    private List<Appointment> appointments = new ArrayList<Appointment>();

    // ================= BOOK APPOINTMENT =================
    public synchronized void bookAppointment(
            Doctor doctor,
            Patient patient,
            TimeSlot slot) {

        validateSlot(slot);

        for (Appointment appt : appointments) {
            if (!appt.isCancelled()
                    && appt.getDoctor().getId() == doctor.getId()
                    && appt.getSlot().overlaps(slot)) {

                throw new RuntimeException(
                        "Slot already booked for this doctor");
            }
        }

        Appointment appointment = new Appointment(doctor, patient, slot);
        appointments.add(appointment);

        System.out.println("Appointment booked successfully");
    }

    // ================= CANCEL APPOINTMENT =================
    public synchronized void cancelAppointment(
            Doctor doctor,
            TimeSlot slot) {

        for (Appointment appt : appointments) {
            if (appt.getDoctor().getId() == doctor.getId()
                    && appt.getSlot().overlaps(slot)
                    && !appt.isCancelled()) {

                appt.cancel();
                System.out.println(" Appointment cancelled");
                return;
            }
        }

        throw new RuntimeException(" Appointment not found");
    }

    // ================= SLOT VALIDATION =================
    private void validateSlot(TimeSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot cannot be null");
        }
        if (!slot.startTime.before(slot.endTime)) {
            throw new IllegalArgumentException(
                    "Invalid slot: start time must be before end time");
        }
    }
}
