package taskManager;

public class Task {
    private enum Status {
        INCOMPLETE,
        IN_PROGRESS,
        COMPLETE
    }

    private Status myStatus;

    private String myTask;

    private final String myTaskId;

    

    public Task(final String theTask, final String theTaskId) {
        myTask = theTask;
        myTaskId = theTaskId;
        myStatus = Status.INCOMPLETE;
    }

    public void complete() {
        myStatus = Status.COMPLETE;
    }

    public void incomplete() {
        myStatus = Status.INCOMPLETE;
    }

    public void inProgress() {
        myStatus = Status.IN_PROGRESS;
    }
    
    public String getStatus() {
        return myStatus.name();
    }

    public void updateTask(final String theTask) {
        if ("".equals(theTask.strip())) {
            throw new IllegalArgumentException("The task must have a non-empty name");
        }
        myTask = theTask;
    }

    public String getTask() {
        return myTask;
    }

    public String getTaskId() {
        return myTaskId;
    }

    @Override
    public String toString() {
        return "Task: " + myTask + "\nTask ID: " + myTaskId + "\nStatus: " + myStatus.name() + "\n";
    }
}
