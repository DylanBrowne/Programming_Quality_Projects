package taskManager;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.RandomStringUtils;



public class TaskList {
    private final Set<String> myTaskIds = new HashSet<>();
    private final List<Task> myTaskList = new ArrayList<>();

    public void add(final String theTask) {
        String theTaskId = RandomStringUtils.randomAlphabetic(5);
        while (!myTaskIds.add(theTaskId)) {
            theTaskId = RandomStringUtils.randomAlphabetic(5);
        }

        myTaskIds.add(theTaskId);
        myTaskList.add(new Task(theTask, theTaskId));
    }

    //Searching unsorted O(n)
    public void remove(final String theTaskId) {
        for (Task task : myTaskList) {
            if (task.getTaskId().equals(theTaskId)) {
                // What if the program stops after executing 1/2 lines below?
                // TODO: I should figure out a way to couple these
                myTaskIds.remove(theTaskId);
                myTaskList.remove(task);
                return;
            }
        }

        throw new IllegalArgumentException("Task with ID " + theTaskId + " does not exist.");
    }

    public String displayTask(final String theTaskId) {
        for (Task task : myTaskList) {
            if (task.getTaskId().equals(theTaskId)) {
                return task.getTask();
            }
        }

        throw new IllegalArgumentException("Task with ID " + theTaskId + " does not exist.");
    }

    public Task getTask(final String theTaskId) {
        for (Task task : myTaskList) {
            if (task.getTaskId().equals(theTaskId)) {
                return task;
            }
        }

        throw new IllegalArgumentException("Task with ID " + theTaskId + " does not exist.");
    }

    @Override
    public String toString() {
        StringBuilder output = new StringBuilder();
        for (Task task : myTaskList) {
            output.append(task.toString());
            output.append("\n");
        }
        return output.toString();
    }
}
