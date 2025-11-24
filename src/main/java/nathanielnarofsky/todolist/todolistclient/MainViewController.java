package nathanielnarofsky.todolist.todolistclient;

import java.time.LocalDate;
import java.util.HashMap;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;


public class MainViewController {
    
    private APIAccessor instance;

    @FXML
    private Label taskNameString;
    @FXML
    private Label taskDescriptionString;

    private String taskNameEntered;
    private String taskDescriptionEntered;

    private String userName;
    private String password;
    private String sessionCode;

    @FXML
    private TableView<InPutHandler> listTable;

    @FXML
    private TableColumn<InPutHandler, String> taskNameLabel;
    
    @FXML
    private TableColumn<InPutHandler, String> creationDateLabel; 
    
    @FXML
    private TableColumn<InPutHandler, String> taskDescriptionLabel;

    @FXML
    private TableColumn<InPutHandler, String> completionStatusLabel;
    
    @FXML
    private TableColumn<InPutHandler, String> completionDateLabel;

    @FXML
    private TextField taskDescriptionTextField; 
    
    @FXML
    private TextField taskNameTextField;
 
    ObservableList<HashMap<String, String>> taskNamObservableList = FXCollections.observableArrayList();
    ObservableList<InPutHandler> inPutHandlers = FXCollections.observableArrayList();
    HashMap<String, String> taskIndexCombo = new HashMap<>();

    @FXML
    ListView<HashMap<String, String>> taskNameListView = new ListView<>(taskNamObservableList);

    
    @FXML
    private Button addTaskButton;

    @FXML
    private Label projectNameLabel;

    @FXML
    private Button removeTaskButton;

    @FXML
    private Button markCompleteButton;

    @FXML
    private Button logoutButton;

    @FXML
    protected void setActiveUser(String userName) {
        projectNameLabel.setText(userName + "'s To-Do List");
    }

    protected void setActiveUserName(String userName) {
        this.userName = userName;
    }

    protected void setActiveUserPassword(String password) {
        this.password = password;
    }

    @FXML
    public void initialize() {
        //this one is for loading existing projects

        instance = new APIAccessor(userName, password, sessionCode);

        HashMap <String, HashMap<String, String>> loadedData = instance.loadDataFromRestAPI(userName, sessionCode);
        
        //this is for loading the tasks
        
        for (String key : loadedData.keySet()) {
            HashMap<String, String> taskDetails = loadedData.get(key);
            InPutHandler inPutHandler = new InPutHandler(
                taskDetails.get("taskName"),
                taskDetails.get("creationDate"),
                taskDetails.get("taskDescription"),
                taskDetails.get("completionStatus"),
                taskDetails.get("completionDate")
                
            );
            inPutHandlers.add(inPutHandler);

            HashMap<String, String> tasksToShow = new HashMap<>();
            tasksToShow.put(taskDetails.get("taskName"), taskDetails.get("Index"));

            taskNamObservableList.add(tasksToShow);
        }
        

    }

   


    @FXML
    protected void onAddTaskButtonClick() {
        //this one is for adding the tasks
        if (taskNameEntered == null || taskDescriptionEntered == null) {
            System.out.println("Please enter a task name and description");
        } else {
            int indexValue = taskNamObservableList.size();
            InPutHandler inPutHandler = new InPutHandler(taskNameEntered, getDateString(), taskDescriptionEntered, "No", "TBD");
            inPutHandlers.add(inPutHandler);
            
            taskIndexCombo.put("taskName", taskNameEntered);
            taskIndexCombo.put("Index", Integer.toString(indexValue));
            
            HashMap<String, String> tasksToShow = new HashMap<>();
            tasksToShow.put(taskIndexCombo.get("taskName"), taskIndexCombo.get("Index"));

            taskNamObservableList.add(tasksToShow);
            taskNameTextField.setText("");
            taskDescriptionTextField.setText("");
        }
        
    }

    @FXML
    protected void onRemoveTaskButtonClick() {
        int selectedIndex = taskNameListView.getSelectionModel().getSelectedIndex();
        int maxIndex = listTable.getItems().size();
        int minIndex = 0;
        while (minIndex <= maxIndex) {
            if (selectedIndex == minIndex) {
                listTable.getItems().remove(selectedIndex);
                taskNamObservableList.remove(selectedIndex);
                break;
            } else {
                minIndex++;
            }
        }



    }


    @FXML
    protected void onMarkCompleteButtonClick() {
        HashMap<String, String> completedTask = new HashMap<>();
        completedTask.putAll(taskNameListView.getSelectionModel().getSelectedItem());
        int thing;
        thing = Integer.parseInt(completedTask.get("Index"));

        listTable.getItems().get(thing).setTaskCompletionStatus("Yes");
        listTable.getItems().get(thing).setTaskCompletionDate(getDateString());

        taskNameListView.getItems().remove(taskNameListView.getSelectionModel().getSelectedItem());
    }

    @FXML
    protected void onTextEnteredButtonClick() {
        taskNameString.setText(taskNameTextField.getText());
        taskNameEntered = taskNameTextField.getText();
        taskNameTextField.setText("");
    }

    @FXML
    protected void onTextEntered() { 
        taskDescriptionString.setText(taskDescriptionTextField.getText());
        taskDescriptionEntered = taskDescriptionTextField.getText();
        taskDescriptionTextField.setText("");       
    }


    @FXML
    protected void onLogoutButtonClick() throws Exception {
        //this one is for logging out

        

        
        for (InPutHandler inPutHandler : inPutHandlers) {
            HashMap<String, String> taskDetails = new HashMap<>();
            taskDetails.put("taskName", inPutHandler.getTaskName());
            taskDetails.put("creationDate", inPutHandler.getTaskCreationDate());
            taskDetails.put("taskDescription", inPutHandler.getTaskDescription());
            taskDetails.put("completionStatus", inPutHandler.getTaskCompletionStatus());
            taskDetails.put("completionDate", inPutHandler.getTaskCompletionDate());
            instance.saveDataToRestAPI(userName, password, sessionCode, taskDetails);
        }

        
        instance = null;
        System.out.println("Logged out");
        System.exit(0);
    }



    private String getDateString() {
        return LocalDate.now().toString();
    }

    

    public void setAPIAccessor(APIAccessor client) {
        // Set the instance variable to the provided client
        this.instance = client;
    }

    public void setSessionCode(String sessionCode) {
        this.sessionCode = sessionCode;
    }


}