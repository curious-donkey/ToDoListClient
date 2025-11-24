package nathanielnarofsky.todolist.todolistclient;

import javafx.beans.property.SimpleStringProperty;

public class InPutHandler {


    private SimpleStringProperty taskName;
    private SimpleStringProperty taskCreationDate;
    private SimpleStringProperty taskDescription;
    private SimpleStringProperty taskCompletionStatus;
    private SimpleStringProperty taskCompletionDate;

    @SuppressWarnings("OverridableMethodCallInConstructor")
    public InPutHandler(String taskName, String taskCreationDate, String taskDescription, String taskCompletionStatus, String taskCompletionDate) {
        this.taskName = new SimpleStringProperty(taskName);
        this.taskCreationDate = new SimpleStringProperty(taskCreationDate);
        this.taskDescription = new SimpleStringProperty(taskDescription);
        this.taskCompletionStatus = new SimpleStringProperty(taskCompletionStatus);
        this.taskCompletionDate = new SimpleStringProperty(taskCompletionDate);
        
    }

    protected void setTaskName(String taskName) {
        this.taskName.set(taskName);
    }
    protected void setTaskCreationDate(String taskCreationDate) {
        this.taskCreationDate.set(taskCreationDate);
    }

    protected void setTaskDescription(String taskDescription) {
        this.taskDescription.set(taskDescription);
    }

    protected void setTaskCompletionStatus(String taskCompletionStatus) {
        this.taskCompletionStatus.set(taskCompletionStatus);
    }

    protected void setTaskCompletionDate(String taskCompletionDate) {
        this.taskCompletionDate.set(taskCompletionDate);
    }

    



    public String getTaskName() {
        return taskName.get();
    }
    public String getTaskCreationDate() {
        return taskCreationDate.get();
    }
    public String getTaskDescription() {
        return taskDescription.get();
    }
    public String getTaskCompletionStatus() {
        return taskCompletionStatus.get();
    }
    public String getTaskCompletionDate() {
        return taskCompletionDate.get();
    }
   
}
