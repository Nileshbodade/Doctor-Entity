
package Hospital_Appointment;

public class StandardSlotValidator implements ISlotValidator {
    @Override
    public void validate(TimeSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot cannot be null");
        }
        if (slot.startTime == null || slot.endTime == null) {
            throw new IllegalArgumentException("Times cannot be null");
        }
        if (!slot.startTime.before(slot.endTime)) {
            throw new IllegalArgumentException("Invalid slot: start time must be before end time");
        }
    }
}