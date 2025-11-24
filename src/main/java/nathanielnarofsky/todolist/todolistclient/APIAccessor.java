package nathanielnarofsky.todolist.todolistclient;

import java.io.StringReader;
import java.util.HashMap;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import jakarta.json.stream.JsonParser;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.MediaType;



@SuppressWarnings("unused")
public class APIAccessor {

// This class is a placeholder for future API access methods
//this class will be for interacting with the rest api
//this class will send http requests to the server
//and receive responses
String username;
String email;
String password;
String changedPassword;
String apiBaseUrl =  "http://localhost:8080/api";
    //default to localhost for testing purposes
    //this will need to be changed by an installer later
String code;
String sessionCode;

public APIAccessor(String username, String email, String password, String code) {
    this.username = username;
    this.email = email;
    this.password = password;
    this.code = code;
}
public APIAccessor(String username, String email, String sessionCode) {
    this.username = username;
    this.email = email;
    this.sessionCode = sessionCode;
}



public APIAccessor(String username, String password) {
    this.username = username;
    this.password = password;
}
public APIAccessor(String username) {
    this.username = username;
}

public void sendResetEmail() {
    // Send a reset email request to the server

    JsonObjectBuilder jsonBuilder = Json.createObjectBuilder();
    jsonBuilder.add("email", this.email);

    Client client = ClientBuilder.newClient();
    WebTarget target = client.target(apiBaseUrl + "/sendResetEmail"); // Replace with your API endpoint
    Invocation.Builder invocationBuilder = target.request(MediaType.APPLICATION_JSON);
    String response = invocationBuilder.post(jakarta.ws.rs.client.Entity.json(jsonBuilder.build()), String.class);
    //the emails will be sent by the application server
        //I did not want to implement IAM or email services in the client
        //that seemed insecure and unnecessary



    // This is a placeholder implementation
    System.out.println(response + this.email);
}

public String changeForgottenPassword() {
    // Send a change forgotten password request to the server
    // This is a placeholder implementation
    JsonObjectBuilder jsonBuilder = Json.createObjectBuilder();
    jsonBuilder.add("username", this.username);
    jsonBuilder.add("email", this.email);
    jsonBuilder.add("newPassword", this.password);
    jsonBuilder.add("code", this.code);

    Client client = ClientBuilder.newClient();
    WebTarget target = client.target(apiBaseUrl + "/changeForgottenPassword"); // Replace with your API endpoint
    Invocation.Builder invocationBuilder = target.request(MediaType.APPLICATION_JSON);
    String response = invocationBuilder.post(jakarta.ws.rs.client.Entity.json(jsonBuilder.build()), String.class);

    return "Password changed successfully";
}


public String checkCredentials() {
    // Send a login request to the server
    
    if (this.username.equals("user") && this.password.equals("pass")) {
        
        JsonObjectBuilder jsonBuilder = Json.createObjectBuilder();
        jsonBuilder.add("username", this.username);
        jsonBuilder.add("password", this.password);

        Client client = ClientBuilder.newClient();
        WebTarget target = client.target(apiBaseUrl + "/checkCredentials"); // Replace with your API endpoint
        Invocation.Builder invocationBuilder = target.request(MediaType.APPLICATION_JSON);
        String response = invocationBuilder.post(jakarta.ws.rs.client.Entity.json(jsonBuilder.build()), String.class);
        if (response.equals("success")) {

        return "success";} else {
            return "failure";
        }
    } else {
        return "failure";
    }
}

public String changePasswordNow() {
    
    // Send a change password request to the server
    JsonObjectBuilder jsonBuilder = Json.createObjectBuilder();
    jsonBuilder.add("username", this.username);
    jsonBuilder.add("NewPassword", this.changedPassword);

    Client client = ClientBuilder.newClient();
    WebTarget target = client.target(apiBaseUrl + "/changePasswordNow"); // Replace with your API endpoint
    Invocation.Builder invocationBuilder = target.request(MediaType.APPLICATION_JSON);
   

    return invocationBuilder.post(jakarta.ws.rs.client.Entity.json(jsonBuilder.build()), String.class);
}


public String sendRegisterMessage() {
    // Send a register request to the server
    JsonObjectBuilder jsonBuilder = Json.createObjectBuilder();
    jsonBuilder.add("username", this.username);
    jsonBuilder.add("email", this.email);
    jsonBuilder.add("password", this.password);

    Client client = ClientBuilder.newClient();
    WebTarget target = client.target(apiBaseUrl + "/registerUser"); // Replace with your API endpoint
    Invocation.Builder invocationBuilder = target.request(MediaType.APPLICATION_JSON);

    return invocationBuilder.post(jakarta.ws.rs.client.Entity.json(jsonBuilder.build()), String.class);
}

public HashMap<String, HashMap<String, String>> loadDataFromRestAPI(String username, String sessionCode) {
    // Set this user as the active user in the application
    // This is a placeholder implementation
    JsonObjectBuilder jsonBuilder = Json.createObjectBuilder();
    jsonBuilder.add("username", username);
    
    jsonBuilder.add("sessionCode", sessionCode);

    Client client = ClientBuilder.newClient();
    WebTarget target = client.target(apiBaseUrl + "/loadData"); // Replace with your API endpoint
    Invocation.Builder invocationBuilder = target.request(MediaType.APPLICATION_JSON);


    String response = invocationBuilder.post(jakarta.ws.rs.client.Entity.json(jsonBuilder.build()), String.class);

    JsonParser parser = Json.createParser(new StringReader(response));

    // Parse the response and convert it to the required HashMap structure
    // This is a placeholder implementation
    HashMap<String, HashMap<String, String>> data = new HashMap<>();
    while (parser.hasNext()) {
        jakarta.json.stream.JsonParser.Event event = parser.next();
        if (event == jakarta.json.stream.JsonParser.Event.KEY_NAME) {
            String key = parser.getString();
            if (parser.hasNext()) {
                parser.next();
                String value = parser.getString();
                HashMap<String, String> projectData = new HashMap<>();
                projectData.put(key, value);
                data.put(key, projectData);
            }
        }
    }





    return data; 


}

public void saveDataToRestAPI(String username, String password, String sessionCode, HashMap <String, String> dataToSave) {
    // Save the current user's data to the REST API
    // this should serialize the dataToSave hashmap to JSON and send it to the server
    // it sends the data one task at a time
    Client client = ClientBuilder.newClient();
    WebTarget target = client.target(apiBaseUrl + "/saveData"); // Replace with your API endpoint
    Invocation.Builder invocationBuilder = target.request(MediaType.APPLICATION_JSON);
    JsonObject task = convertTaskToJsonArray(username, password, sessionCode, username, dataToSave);

    String response = invocationBuilder.post(Entity.json(task), String.class);

    System.out.println("Data saved to REST API: " + response);
    }

    
private JsonObject convertTaskToJsonArray(String username, String password, String sessionCode, String taskName,  HashMap<String, String> taskDetails) {
    //just need to set the json to carry over the task details
    JsonObject taskArray = Json.createObjectBuilder()
            .add("username", username)
            .add("password", password)
            .add("sessionCode", sessionCode)
            .add("taskName", taskName)
            .add("dueDate", taskDetails.get("creationDate"))
            .add("description", taskDetails.get("taskDescription"))
            .add("priority", taskDetails.get("priority"))
            .add("status", taskDetails.get("completionStatus"))
            .add("completionDate", taskDetails.get("completionDate"))
            .build(); 
    
    return taskArray;
}

public String getSessionCodeFromRestAPI(String username, String password) {

    JsonObjectBuilder jsonBuilder = Json.createObjectBuilder();
    jsonBuilder.add("username", username);
    jsonBuilder.add("password", password);

    Client client = ClientBuilder.newClient();
    WebTarget target = client.target(apiBaseUrl + "/getSessionCode"); // Replace with your API endpoint
        
    Invocation.Builder invocationBuilder = target.request(MediaType.APPLICATION_JSON);

    String response = invocationBuilder.post(jakarta.ws.rs.client.Entity.json(jsonBuilder.build()), String.class);



    JsonParser parser = Json.createParser(new StringReader(response));
    parser.next(); // Move to the first event


    return parser.getString();
    }

public String getApiBaseUrl() {
        return apiBaseUrl;
    }

public void setApiBaseUrl(String apiBaseUrl) {
        this.apiBaseUrl = apiBaseUrl;
    }

}
