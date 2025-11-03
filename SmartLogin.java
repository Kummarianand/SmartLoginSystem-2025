import java.util.*;

public class SmartLogin {
    static String savedUsername = "";
    static String savedPassword = "";
    static int savedAge = 0;

    // Each user’s task list
    static ArrayList<String> tasks = new ArrayList<>();
    static Set<Integer> completedTasks = new HashSet<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====== SMART LOGIN & TASK MANAGER SYSTEM ======");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    register(sc);
                    break;
                case 2:
                    login(sc);
                    break;
                case 3:
                    System.out.println(" Exiting... Thank you for using SmartLogin!");
                    break;
                default:
                    System.out.println(" Invalid choice! Try again.");
            }

        } while (choice != 3);
    }

    // ---------------- REGISTER ----------------
    public static void register(Scanner sc) {
        System.out.println("\n--- USER REGISTRATION ---");
        String username, password;
        int age;

        do {
            System.out.print("Enter username: ");
            username = sc.nextLine();
            if (username.isEmpty()) System.out.println(" Username cannot be empty!");
        } while (username.isEmpty());

        do {
            System.out.print("Enter password (min 6 characters): ");
            password = sc.nextLine();
            if (password.length() < 6) System.out.println(" Password too short!");
        } while (password.length() < 6);

        do {
            System.out.print("Enter age (must be 18+): ");
            while (!sc.hasNextInt()) {
                System.out.println(" Please enter a valid number!");
                sc.next();
            }
            age = sc.nextInt();
            sc.nextLine();
            if (age < 18) System.out.println(" You must be at least 18 years old!");
        } while (age < 18);

        savedUsername = username;
        savedPassword = password;
        savedAge = age;

        System.out.println(" Registration Successful! You can now log in.");
    }

    // ---------------- LOGIN ----------------
    public static void login(Scanner sc) {
        if (savedUsername.isEmpty()) {
            System.out.println(" No registered user found. Please register first.");
            return;
        }

        System.out.println("\n--- USER LOGIN ---");
        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < 3 && !loggedIn) {
            System.out.print("Enter username: ");
            String user = sc.nextLine();
            System.out.print("Enter password: ");
            String pass = sc.nextLine();

            if (user.equals(savedUsername) && pass.equals(savedPassword)) {
                System.out.println(" Login Successful! Welcome, " + savedUsername + ".");
                loggedIn = true;
                showUserDashboard(sc);
            } else {
                attempts++;
                System.out.println(" Invalid credentials. Attempts left: " + (3 - attempts));
            }
        }

        if (!loggedIn) System.out.println(" Too many failed attempts. Account locked temporarily.");
    }

    // ---------------- DASHBOARD ----------------
    public static void showUserDashboard(Scanner sc) {
        int option;
        do {
            System.out.println("\n=== USER DASHBOARD ===");
            System.out.println("1. View Profile");
            System.out.println("2. Manage Tasks");
            System.out.println("3. Change Password");
            System.out.println("4. Logout");
            System.out.print("Choose an option: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    viewProfile();
                    break;
                case 2:
                    taskManager(sc);
                    break;
                case 3:
                    changePassword(sc);
                    break;
                case 4:
                    System.out.println(" Logged out successfully.");
                    break;
                default:
                    System.out.println(" Invalid choice, try again!");
            }
        } while (option != 4);
    }

    // ---------------- PROFILE ----------------
    public static void viewProfile() {
        System.out.println("\n PROFILE INFORMATION");
        System.out.println("Username: " + savedUsername);
        System.out.println("Age: " + savedAge);
        System.out.println("Total Tasks: " + tasks.size());
        System.out.println("Completed Tasks: " + completedTasks.size());
    }

    // ---------------- TASK MANAGER ----------------
    public static void taskManager(Scanner sc) {
        int choice;
        do {
            System.out.println("\n TASK MANAGER");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Back to Dashboard");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter new task: ");
                    String task = sc.nextLine();
                    tasks.add(task);
                    System.out.println(" Task added successfully!");
                    break;
                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("📭 No tasks found.");
                    } else {
                        System.out.println(" Your Tasks:");
                        for (int i = 0; i < tasks.size(); i++) {
                            String status = completedTasks.contains(i) ? "✅ (Done)" : "❌ (Pending)";
                            System.out.println((i + 1) + ". " + tasks.get(i) + " " + status);
                        }
                    }
                    break;
                case 3:
                    if (tasks.isEmpty()) {
                        System.out.println(" No tasks to mark!");
                        break;
                    }
                    System.out.print("Enter task number to mark as completed: ");
                    int taskNum = sc.nextInt() - 1;
                    if (taskNum >= 0 && taskNum < tasks.size()) {
                        completedTasks.add(taskNum);
                        System.out.println(" Task marked as completed!");
                    } else {
                        System.out.println(" Invalid task number!");
                    }
                    break;
                case 4:
                    if (tasks.isEmpty()) {
                        System.out.println(" No tasks to delete!");
                        break;
                    }
                    System.out.print("Enter task number to delete: ");
                    int deleteNum = sc.nextInt() - 1;
                    if (deleteNum >= 0 && deleteNum < tasks.size()) {
                        tasks.remove(deleteNum);
                        completedTasks.remove(deleteNum);
                        System.out.println(" Task deleted successfully!");
                    } else {
                        System.out.println(" Invalid task number!");
                    }
                    break;
                case 5:
                    System.out.println("↩ Returning to Dashboard...");
                    break;
                default:
                    System.out.println(" Invalid choice! Try again.");
            }
        } while (choice != 5);
    }

    // ---------------- CHANGE PASSWORD ----------------
    public static void changePassword(Scanner sc) {
        System.out.print("\nEnter current password: ");
        String oldPass = sc.nextLine();
        if (!oldPass.equals(savedPassword)) {
            System.out.println(" Incorrect current password!");
            return;
        }

        String newPass;
        do {
            System.out.print("Enter new password (min 6 chars): ");
            newPass = sc.nextLine();
            if (newPass.length() < 6)
                System.out.println(" Password too short!");
        } while (newPass.length() < 6);

        savedPassword = newPass;
        System.out.println(" Password updated successfully!");
    }
}
