import java.util.Scanner;

public class Main {
    private static Area gym = new GymArea();
    private static Area pool = new SwimmingArea();
    private static Area active = gym;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter option: ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) { System.out.println("Invalid input"); continue; }
            char cmd = Character.toUpperCase(line.charAt(0));
            switch (cmd) {
                case 'S':
                    handleSelect(sc);
                    break;
                case 'W':
                    int add = promptForInt(sc, "Enter number to add: ");
                    active.addOccupants(add);
                    System.out.println("Added " + add + " occupants to " + active.getName());
                    break;
                case 'X':
                    int rem = promptForInt(sc, "Enter number to remove: ");
                    active.removeOccupants(rem);
                    System.out.println("Removed " + rem + " occupants from " + active.getName());
                    break;
                case 'Y':
                    int on = promptForLight(sc, "Enter light number to switch ON (1-3): ");
                    active.setLight(on, true);
                    System.out.println("Light " + on + " switched ON in " + active.getName());
                    break;
                case 'Z':
                    int off = promptForLight(sc, "Enter light number to switch OFF (1-3): ");
                    active.setLight(off, false);
                    System.out.println("Light " + off + " switched OFF in " + active.getName());
                    break;
                case 'R':
                    reportStatus();
                    break;
                case 'Q':
                    running = false;
                    System.out.println("Quitting program. Goodbye.");
                    break;
                default:
                    System.out.println("Unknown option");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\nMain Menu:\n S - Select active area (G = Gym, P = Swimming)\n W - Add occupants\n X - Remove occupants\n Y - Switch ON light (1-3)\n Z - Switch OFF light (1-3)\n R - Report status\n Q - Quit\n");
        System.out.println("Active area: " + active.getName());
    }

    private static void handleSelect(Scanner sc) {
        while (true) {
            System.out.print("Select area (G=Gym, P=Swimming): ");
            String s = sc.nextLine().trim();
            if (s.isEmpty()) { System.out.println("Invalid input"); continue; }
            char c = Character.toUpperCase(s.charAt(0));
            if (c == 'G') { active = gym; System.out.println("Active area set to Gym"); break; }
            if (c == 'P') { active = pool; System.out.println("Active area set to Swimming"); break; }
            System.out.println("Please enter G or P");
        }
    }

    private static int promptForInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (v < 0) { System.out.println("Please enter a non-negative integer"); continue; }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer, try again.");
            }
        }
    }

    private static int promptForLight(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (v < 1 || v > 3) { System.out.println("Light must be 1, 2 or 3"); continue; }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer, try again.");
            }
        }
    }

    private static void reportStatus() {
        System.out.println(gym.status());
        System.out.println(pool.status());
    }
}
