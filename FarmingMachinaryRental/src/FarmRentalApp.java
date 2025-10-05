import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Simple, efficient farm machinery rental console app.
 * Demonstrates OOP, collections, date/time, and clean code.
 */
public class FarmRentalApp {
    private final Map<String, Machine> machines = new LinkedHashMap<>();
    private final List<LogEntry> log = new ArrayList<>();
    private final Scanner input = new Scanner(System.in);
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        new FarmRentalApp().run();
    }

    private void run() {
        seedData();
        while (true) {
            showMenu();
            switch (input.nextLine().trim()) {
                case "1" -> listAll();
                case "2" -> listAvailable();
                case "3" -> rent();
                case "4" -> ret();
                case "5" -> history();
                case "6" -> { System.out.println("Goodbye!"); return; }
                default  -> System.out.println("Invalid—try again.");
            }
        }
    }

    private void showMenu() {
        System.out.println("""
            
            === Farm Rental Menu ===
            1. All machines
            2. Available only
            3. Rent machine
            4. Return machine
            5. View log history
            6. Exit
            Choose (1–6):""");
        System.out.print("> ");
    }

    private void seedData() {
        machines.put("M001", new Machine("M001", "Tractor"));
        machines.put("M002", new Machine("M002", "Harvester"));
        machines.put("M003", new Machine("M003", "Plow"));
        machines.put("M004", new Machine("M004", "Seeder"));
    }

    private void listAll() {
        System.out.println("\nAll Machines:");
        machines.values().forEach(m -> System.out.println("  " + m));
    }

    private void listAvailable() {
        System.out.println("\nAvailable Machines:");
        machines.values().stream()
                .filter(Machine::isAvailable)
                .forEach(m -> System.out.println("  " + m));
    }

    private void rent() {
        System.out.print("Enter ID to rent: ");
        String id = input.nextLine().trim();
        Machine m = machines.get(id);
        if (m == null) {
            System.out.println("Not found.");
        } else if (!m.isAvailable()) {
            System.out.println("Already rented.");
        } else {
            m.setAvailable(false);
            log.add(new LogEntry(id, "RENTED"));
            System.out.println("Rented: " + m.getName());
        }
    }

    private void ret() {
        System.out.print("Enter ID to return: ");
        String id = input.nextLine().trim();
        Machine m = machines.get(id);
        if (m == null) {
            System.out.println("Not found.");
        } else if (m.isAvailable()) {
            System.out.println("Not currently rented.");
        } else {
            m.setAvailable(true);
            log.add(new LogEntry(id, "RETURNED"));
            System.out.println("Returned: " + m.getName());
        }
    }

    private void history() {
        System.out.println("\nTransaction Log:");
        if (log.isEmpty()) {
            System.out.println("  (none yet)");
        } else {
            log.forEach(e -> System.out.println("  " + e));
        }
    }

    // ===== Inner classes =====

    private class Machine {
        private final String id, name;
        private boolean available = true;

        Machine(String id, String name) {
            this.id = id; this.name = name;
        }
        boolean isAvailable() { return available; }
        void setAvailable(boolean a) { available = a; }
        String getName() { return name; }

        @Override
        public String toString() {
            return id + ": " + name + " [" + (available ? "Free" : "Busy") + "]";
        }
    }

    private class LogEntry {
        private final String id, action;
        private final String time;

        LogEntry(String id, String action) {
            this.id = id;
            this.action = action;
            this.time = LocalDateTime.now().format(fmt);
        }

        @Override
        public String toString() {
            return time + " - " + id + " " + action;
        }
    }
}
