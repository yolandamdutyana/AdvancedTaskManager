/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package advancedtaskmanager;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdvancedTaskManagerTest {

    @Test
    public void testAddTask() {

        String developer = "Dev1";
        String taskName = "Task1";
        String taskID = "ID1";
        double taskDuration = 5.0;
        int index = 0;

        AdvancedTaskManager.addTask(
                developer, taskName, taskID, taskDuration, index);

        assertEquals(developer,
                AdvancedTaskManager.getDevelopers()[index]);

        assertEquals(taskName,
                AdvancedTaskManager.getTaskNames()[index]);

        assertEquals(taskID,
                AdvancedTaskManager.getTaskIDs()[index]);

        assertEquals(taskDuration,
                AdvancedTaskManager.getTaskDurations()[index], 0.01);
    }

    @Test
    public void testSelectTaskStatus() {

        int selectedStatusIndex = 1;

        String selectedStatus =
                AdvancedTaskManager.selectTaskStatus(selectedStatusIndex);

        assertEquals("Doing", selectedStatus);
    }

    @Test
    public void testDeleteTaskByName() {

        String taskName = "TaskToDelete";

        AdvancedTaskManager.addTask(
                "Dev", taskName, "ID", 1.0, 0);

        boolean deleted =
                AdvancedTaskManager.deleteTaskByName(taskName);

        assertTrue(deleted);

        assertNull(
                AdvancedTaskManager.getTaskNames()[0]);
    }
}
