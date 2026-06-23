package com.example.todoappfx;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.collections.ObservableList;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML private ListView <String> taskListView;
    @FXML private TextField titleField;
    @FXML private ComboBox<String> priorityBox;
    @FXML private Label statusLabel;
    private TodoManager manager =  new TodoManager();
    private ObservableList<String> taskDisplay = FXCollections.observableArrayList();
    @FXML
    public void initialize() {
        priorityBox.getItems().addAll("High", "Medium", "Low");
        priorityBox.setValue("Medium");
        taskListView.setItems(taskDisplay);
        manager.loadFromFile();
        refreshList();
    }
    @FXML
    protected void onAddTask(){
        String title = titleField.getText().trim();
        String priority = priorityBox.getValue();

        if(title.isEmpty()){
            statusLabel.setText("Please enter a task title!");
            return;
        }
        manager.addTask(title, priority);
        titleField.clear();
        refreshList();
        statusLabel.setText("Task added!");
    }
    @FXML
    protected void onDeleteTask(){
        int index =  taskListView.getSelectionModel().getSelectedIndex();
        if(index == -1){
            statusLabel.setText("Please select a task first!");
            return;
        }
        manager.deleteTask(index+1);
        refreshList();
        statusLabel.setText("Task deleted!");
    }
    @FXML
    protected  void onMarkDone(){
        int index =  taskListView.getSelectionModel().getSelectedIndex();
        if(index== -1 ){
            statusLabel.setText("Please select a task first!");
            return;
        }
        manager.markDone(index+1);
        refreshList();
        statusLabel.setText("Task marked as done!");
    }
    @FXML
    protected void onSave(){
        manager.saveToFile();
        statusLabel.setText("Tasks saved!");
    }
    private void refreshList(){
        taskDisplay.clear();
        for(String task : manager.getTaskStrings()){
            taskDisplay.add(task);
        }
    }


}
