/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package advancedtaskmanager;

//importing JOptionpPane
import javax.swing.JOptionPane;
import java.time.LocalTime;
/**
 *
 * @author yolan
 */
public class AdvancedTaskManager {


    // Define arrays to store task information as static fields
    private static String[] developers = new String[100]; // Example: Maximum 100 developers
    private static String[] taskNames = new String[100];
    private static String[] taskIDs = new String[100];
    private static double[] taskDurations = new double[100];
    private static String[] taskStatuses = new String[100];

    // Main method to start the application
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Welcome to EasyKanban");

        // Register a new user
        String fname = JOptionPane.showInputDialog("Enter your first name:");
        String lname = JOptionPane.showInputDialog("Enter your last name:");
        String uname = registerUser();

        // Login the user
        boolean loginSuccessful = loginUser(uname);

        if (loginSuccessful) {
            JOptionPane.showMessageDialog(null, "Login successful. Welcome to EasyKanban, " + fname + " " + lname + "!", "Login Successful", JOptionPane.INFORMATION_MESSAGE);

            // Add tasks using user input
            addTasksFromUserInput();

            // Display added tasks (for demonstration)
            displayTasks();

            // Display the developer and duration of the longest task
            displayLongestTask();

            // Search for a task by name and display its details
            searchAndDisplayTask();

            // Search for tasks by developer and display their names and statuses
            searchAndDisplayTasksByDeveloper();

            // Delete a task by task name
            deleteTaskByName();

            // Display tasks after deletion (for demonstration)
            displayTasks();
        } else {
            JOptionPane.showMessageDialog(null, "Login failed. Please check your username and password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }

        // Exiting the application
        JOptionPane.showMessageDialog(null, "Exiting the application", "Exit", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
    
    static class Login {

    public String checkUserName(String uname) {
        boolean containsUnderScore = false;
        boolean shorterThanFive = false;

        for (int i = 0; i < uname.length(); i++) {
            char ch = uname.charAt(i);
            if (ch == '_') {
                containsUnderScore = true;
            }
        }

        if (uname.length() <= 5) {
            shorterThanFive = true;
        }

        if (containsUnderScore && shorterThanFive) {
            return "";
        } else {
            StringBuilder errUser = new StringBuilder("Incorrect username:");
            if (!containsUnderScore) {
                errUser.append("\n- There must be at least one underscore.");
            }
            if (!shorterThanFive) {
                errUser.append("\n- Username must have less than 5 characters.");
            }
            return errUser.toString();
        }
    }

    public boolean checkPasswordComplexity(String pword) {
        boolean containsCap = false;
        boolean containsSpec = false;
        boolean containsNum = false;
        boolean longerThanEight = pword.length() >= 8;

        for (int i = 0; i < pword.length(); i++) {
            char ch = pword.charAt(i);
            if (Character.isUpperCase(ch)) {
                containsCap = true;
            }
            if (!Character.isLetterOrDigit(ch)) {
                containsSpec = true;
            }
            if (Character.isDigit(ch)) {
                containsNum = true;
            }
        }

        return containsCap && containsSpec && containsNum && longerThanEight;
    }

    public boolean loginUser(String uname, String pword) {
        // Simulating a valid login (for demonstration purposes)
        return uname.equals("demo_user") && pword.equals("Demo@123"); // Replace with actual login logic
    }
}

    // Method to register a new user
    private static String registerUser() {
        Login login = new Login();

        String uname;
        String errUser;
        do {
            uname = JOptionPane.showInputDialog("Create your username. Username must contain an underscore and be no more than 5 characters long:");
            errUser = login.checkUserName(uname);
            if (!errUser.isEmpty()) {
                JOptionPane.showMessageDialog(null, errUser, "Invalid Username", JOptionPane.ERROR_MESSAGE);
            }
        } while (!errUser.isEmpty());

        boolean isPasswordComplex;
        do {
            String password = JOptionPane.showInputDialog("Enter your password. Password must be at least 8 characters long, contain a capital letter, a number, and a special character:");
            isPasswordComplex = login.checkPasswordComplexity(password);
            if (isPasswordComplex) {
                JOptionPane.showMessageDialog(null, "Password successfully captured.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Password does not meet complexity requirements. Please try again.", "Invalid Password", JOptionPane.ERROR_MESSAGE);
            }
        } while (!isPasswordComplex);

        return uname;
    }

    // Method to login a user
    private static boolean loginUser(String uname) {
        Login login = new Login();

        String loginPword = JOptionPane.showInputDialog("Enter your password for login:");
        return login.loginUser(uname, loginPword);
    }

    // Method to add tasks using user input
    private static void addTasksFromUserInput() {
        boolean continueAdding = true;
        int index = 0;

        while (continueAdding && index < developers.length) {
            String developer = JOptionPane.showInputDialog(null, "Enter developer's name for task " + (index + 1) + ":");
            String taskName = JOptionPane.showInputDialog(null, "Enter task name for task " + (index + 1) + ":");
            String taskID = JOptionPane.showInputDialog(null, "Enter task ID for task " + (index + 1) + ":");
            String taskDurationInput = JOptionPane.showInputDialog(null, "Enter task duration (hours) for task " + (index + 1) + ":");
            double taskDuration = Double.parseDouble(taskDurationInput); // Assuming valid input
            String taskStatus = selectTaskStatus();

            // Add task to arrays
            addTask(developer, taskName, taskID, taskDuration, index);

            // Store task status separately (if needed for reporting or other purposes)
            taskStatuses[index] = taskStatus;

            // Ask if user wants to continue adding tasks
            int choice = JOptionPane.showConfirmDialog(null, "Do you want to add another task?", "Add Another Task", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.NO_OPTION) {
                continueAdding = false;
            }

            index++;
        }
    }

    // Method to add a task to arrays
    public static void addTask(String developer, String taskName, String taskID, double taskDuration, int index) {
        developers[index] = developer;
        taskNames[index] = taskName;
        taskIDs[index] = taskID;
        taskDurations[index] = taskDuration;
    }

        // Getters to allow the test file to access task information
    public static String[] getDevelopers() {
        return developers;
    }

    public static String[] getTaskNames() {
       return taskNames;
    }

    public static String[] getTaskIDs() {
       return taskIDs;
    }

    public static double[] getTaskDurations() {
        return taskDurations;
    }  
    
    // Method to display tasks (for demonstration)
    private static void displayTasks() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tasks:\n");
        for (int i = 0; i < developers.length; i++) {
            if (developers[i] != null) {
                sb.append("Developer: ").append(developers[i]).append("\n");
                sb.append("Task Name: ").append(taskNames[i]).append("\n");
                sb.append("Task ID: ").append(taskIDs[i]).append("\n");
                sb.append("Task Duration: ").append(taskDurations[i]).append(" hours\n");
                sb.append("Task Status: ").append(taskStatuses[i]).append("\n\n");
            }
        }
        JOptionPane.showMessageDialog(null, sb.toString(), "Tasks Overview", JOptionPane.INFORMATION_MESSAGE);
    }

    // Method to select task status using JOptionPane dialog
    private static String selectTaskStatus() {
        String[] statuses = {"To Do", "Doing", "Done"};
        int choice = JOptionPane.showOptionDialog(null, "Select task status:", "Task Status", JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, statuses, statuses[0]);
        if (choice >= 0 && choice < statuses.length) {
            return statuses[choice];
        } else {
            return "To Do"; // Default value
        }
    }

    //Methof to select task status an index
    public static String selectTaskStatus(int selectedStatusIndex) {
    String[] statuses = {"To Do", "Doing", "Done"};

    if (selectedStatusIndex >= 0 && selectedStatusIndex < statuses.length) {
        return statuses[selectedStatusIndex];
    }

    return "To Do";
}
    // Method to display the developer and duration of the longest task
    private static void displayLongestTask() {
        double longestDuration = 0;
        String developerOfLongestTask = "";

        // Iterate through task durations to find the maximum duration
        for (int i = 0; i < taskDurations.length; i++) {
            if (taskDurations[i] > longestDuration) {
                longestDuration = taskDurations[i];
                developerOfLongestTask = developers[i];
            }
        }

        // Display the developer and duration of the longest task
        JOptionPane.showMessageDialog(null, "Developer of the longest task: " + developerOfLongestTask +
                "\nDuration of the longest task: " + longestDuration + " hours", "Longest Task", JOptionPane.INFORMATION_MESSAGE);
    }

    // Method to search for a task by name and display its details
    private static void searchAndDisplayTask() {
        // Prompt user to enter task name to search
        String searchTaskName = JOptionPane.showInputDialog("Enter the task name to search:");

        // Initialize variables to store found task details
        String foundTaskName = null;
        String foundTaskStatus = null;
        String foundDeveloper = null;

        // Search for the task name in the taskNames array
        for (int i = 0; i < taskNames.length; i++) {
            if (taskNames[i] != null && taskNames[i].equalsIgnoreCase(searchTaskName)) {
                foundTaskName = taskNames[i];
                foundTaskStatus = taskStatuses[i];
                foundDeveloper = developers[i];
                break; // Exit loop once the task is found
            }
        }

        // Display the task details if found, otherwise show a message
        if (foundTaskName != null) {
            JOptionPane.showMessageDialog(null, "Task Name: " + foundTaskName +
                    "\nTask Status: " + foundTaskStatus +
                    "\nDeveloper: " + foundDeveloper, "Task Found", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Task with name '" + searchTaskName + "' not found.", "Task Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Method to search for tasks by developer and display their names and statuses
    private static void searchAndDisplayTasksByDeveloper() {
        // Prompt user to enter developer's name to search tasks
        String searchDeveloper = JOptionPane.showInputDialog("Enter the developer's name to search tasks:");

        // Flag to check if tasks were found for the specified developer
        boolean tasksFound = false;

        // Iterate through the developers array to find tasks assigned to the specified developer
        for (int i = 0; i < developers.length; i++) {
            if (developers[i] != null && developers[i].equalsIgnoreCase(searchDeveloper)) {
                // Display the task name and status
                JOptionPane.showMessageDialog(null, "Task Name: " + taskNames[i] +
                        "\nTask Status: " + taskStatuses[i], "Task Found", JOptionPane.INFORMATION_MESSAGE);
                tasksFound = true; // Set flag to true as tasks were found
            }
        }

        // If no tasks were found for the specified developer, show a message
        if (!tasksFound) {
            JOptionPane.showMessageDialog(null, "No tasks found for developer '" + searchDeveloper + "'.", "Tasks Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Method to delete a task by task name
    private static void deleteTaskByName() {
        // Prompt user to enter task name to delete
        String deleteTaskName = JOptionPane.showInputDialog("Enter the task name to delete:");

        // Flag to check if task was found and deleted
        boolean taskDeleted = false;

        // Iterate through the taskNames array to find the task to delete
        for (int i = 0; i < taskNames.length; i++) {
            if (taskNames[i] != null && taskNames[i].equalsIgnoreCase(deleteTaskName)) {
                // Delete the task by setting its elements to null or empty
                taskNames[i] = null;
                taskIDs[i] = null;
                taskDurations[i] = 0.0; // Reset duration to default or 0
                taskStatuses[i] = null;
                developers[i] = null;
                taskDeleted = true; // Set flag to true as task was found and deleted
                break; // Exit loop once task is deleted
            }
        }

        // If task was deleted, show success message. Otherwise, show a message indicating task was not found.
        if (taskDeleted) {
            JOptionPane.showMessageDialog(null, "Task '" + deleteTaskName + "' deleted successfully.", "Task Deleted", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Task with name '" + deleteTaskName + "' not found.", "Task Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    // Delete a task by its name
    public static boolean deleteTaskByName(String taskName) {

     for (int i = 0; i < taskNames.length; i++) {

            if (taskNames[i] != null &&
            taskNames[i].equalsIgnoreCase(taskName)) {

            taskNames[i] = null;
            taskIDs[i] = null;
            taskDurations[i] = 0.0;
            taskStatuses[i] = null;
            developers[i] = null;

            return true;
            }
        }

        return false;
    }
}


