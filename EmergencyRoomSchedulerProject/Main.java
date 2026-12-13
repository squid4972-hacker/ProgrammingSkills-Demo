import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmergencyRoomScheduler scheduler = new EmergencyRoomScheduler();
        System.out.println("Starting patient entry...");

        while (true) {
            System.out.println("Enter patient name (or type 'exit' to quit):");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("exit")) {
                break;                         
            }

            System.out.println("Enter patient arrival time (integer):");
            int arrivalTime = Integer.parseInt(scanner.nextLine());

            System.out.println("Enter patient severity (integer):");
            int severity = Integer.parseInt(scanner.nextLine());

            scheduler.schedulePatient(new Patient(name, arrivalTime, severity));
            System.out.println("Added patient: " + name);
        }

        System.out.println("All patients added. Treating patients...");

        while (!scheduler.isEmpty()) {
            Patient p = scheduler.getNextPatient();
            System.out.println("Treating patient: " + p.getName());
        }

        System.out.println("All patients treated. Program terminated.");
        scanner.close();
    }
}
