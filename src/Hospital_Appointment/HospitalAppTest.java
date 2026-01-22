package Hospital_Appointment;

import java.util.Calendar;
import java.util.Date;

public class HospitalAppTest {

    public static void main(String[] args) {
        // SRP: Create the validator separately
        ISlotValidator validator = new StandardSlotValidator();
        AppointmentService service = new AppointmentService(validator);

        Doctor doctor = new Doctor(1, "Dr. Sharma", "Cardiology");
        Patient patient1 = new Patient(101, "Ramesh");
        Patient patient2 = new Patient(102, "Suresh");

        TimeSlot slot1 = createSlot(10, 11);
        TimeSlot slot2 = createSlot(10, 11);

        // Booking using the Appointment object which implements IAppointment
        IAppointment appt1 = new Appointment(doctor, patient1, slot1);
        service.bookAppointment(appt1);

        // Conflict test
        try {
            IAppointment appt2 = new Appointment(doctor, patient2, slot2);
            service.bookAppointment(appt2);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        service.cancelAppointment(doctor, slot1);
    }

    private static TimeSlot createSlot(int startHour, int endHour) {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, startHour);
        cal.set(Calendar.MINUTE, 0);
        Date start = cal.getTime();
        cal.set(Calendar.HOUR_OF_DAY, endHour);
        Date end = cal.getTime();
        return new TimeSlot(start, end);
    }
}