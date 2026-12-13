/**
 *  Provided test cases for EmergencyRoomScheduler class
 *  Never remove or modify this file!!!
 */

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class EmergencyRoomSchedulerTest {
    @Test
    public void testScheduleAndTreatPatients() {
        Patient p1 = new Patient("John", 2, 5);
        Patient p2 = new Patient("Alice", 1, 3);
        Patient p3 = new Patient("Bob", 3, 2);
        Patient p4 = new Patient("Jane", 4, 1);

        EmergencyRoomScheduler scheduler = new EmergencyRoomScheduler();
        scheduler.schedulePatient(p1);
        scheduler.schedulePatient(p2);
        scheduler.schedulePatient(p3);
        scheduler.schedulePatient(p4);

        // Treating patients in order of priority and severity
        Patient nextPatient = scheduler.getNextPatient();
        assertEquals("Jane", nextPatient.getName());

        nextPatient = scheduler.getNextPatient();
        assertEquals("Bob", nextPatient.getName());

        nextPatient = scheduler.getNextPatient();
        assertEquals("Alice", nextPatient.getName());

        nextPatient = scheduler.getNextPatient();
        assertEquals("John", nextPatient.getName());

        // Ensure the scheduler is empty
        assertTrue(scheduler.isEmpty());
    }
}
