package Hospital_Appointment;

import java.util.Calendar;
import java.util.Date;

public class HospitalAppTest {

    public static void main(String[] args) {

        AppointmentService service = new AppointmentService();

        Doctor doctor = new Doctor(1, "Dr. Sharma", "Cardiology");
        Patient patient1 = new Patient(101, "Ramesh");
        Patient patient2 = new Patient(102, "Suresh");
        Patient patient3 = new Patient(104, "Nilesh");

        TimeSlot slot1 = createSlot(10, 11);
        TimeSlot slot2 = createSlot(10, 11);
        TimeSlot slot3 = createSlot(11, 12);

        // Booking
        service.bookAppointment(doctor, patient1, slot1);

        // Conflict test
        try {
            service.bookAppointment(doctor, patient2, slot2);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            service.bookAppointment(doctor, patient3, slot3);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Cancellation
        service.cancelAppointment(doctor, slot1);

        // Re-book after cancellation
        service.bookAppointment(doctor, patient2, slot2);
    }

    private static TimeSlot createSlot(int startHour, int endHour) {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, startHour);
        Date start = cal.getTime();

        cal.set(Calendar.HOUR_OF_DAY, endHour);
        Date end = cal.getTime();

        return new TimeSlot(start, end);
    }
}
