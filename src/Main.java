import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.List;

public class Main extends Application {
    ContactManager manager = new ContactManager();
    ListView<String> resultList = new ListView<>();

    public void start(Stage primaryStage) {
        // UI Elements
        TextField nameField = new TextField();
        nameField.setPromptText("Enter Name");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Enter Phone");

        Button addButton = new Button("Add Contact");

        TextField searchField = new TextField();
        searchField.setPromptText("Search by name...");

        // Layouts
        HBox inputBox = new HBox(10, nameField, phoneField, addButton);
        VBox layout = new VBox(10, inputBox, searchField, resultList);
        layout.setPadding(new javafx.geometry.Insets(15));

        // Add button action
        addButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            if (!name.isEmpty() && !phone.isEmpty()) {
                manager.addContact(name, phone);
                nameField.clear();
                phoneField.clear();
                updateResults(manager.getAllContacts());
            }
        });

        // Search as you type
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            List<Contact> results = manager.search(newVal);
            updateResults(results);
        });

        // Initial empty state
        updateResults(manager.getAllContacts());

        // Scene setup
        primaryStage.setScene(new Scene(layout, 500, 400));
        primaryStage.setTitle("Contact Search App");
        primaryStage.show();
    }

    private void updateResults(List<Contact> contacts) {
        resultList.getItems().clear();

        for (Contact c : contacts) {
            String display = c.toString();

            MenuItem deleteItem = new MenuItem("Delete");
            deleteItem.setOnAction(e -> {
                manager.deleteContact(c);
                updateResults(manager.getAllContacts());
            });

            MenuItem editItem = new MenuItem("Edit");
            editItem.setOnAction(e -> {
                Dialog<Contact> dialog = new Dialog<>();
                dialog.setTitle("Edit Contact");

                ButtonType updateButtonType = new ButtonType("Update", ButtonBar.ButtonData.OK_DONE);
                dialog.getDialogPane().getButtonTypes().addAll(updateButtonType, ButtonType.CANCEL);

                GridPane grid = new GridPane();
                grid.setHgap(10);
                grid.setVgap(10);
                grid.setPadding(new javafx.geometry.Insets(20, 150, 10, 10));

                TextField nameField = new TextField();
                nameField.setText(c.name);

                TextField phoneField = new TextField();
                phoneField.setText(c.phone);

                grid.add(new Label("Name:"), 0, 0);
                grid.add(nameField, 1, 0);
                grid.add(new Label("Phone:"), 0, 1);
                grid.add(phoneField, 1, 1);

                dialog.getDialogPane().setContent(grid);

                dialog.setResultConverter(dialogButton -> {
                    if (dialogButton == updateButtonType) {
                        return new Contact(nameField.getText().trim(), phoneField.getText().trim());
                    }
                    return null;
                });

                dialog.showAndWait().ifPresent(edited -> {
                    manager.editContact(c, edited.name, edited.phone);
                    updateResults(manager.getAllContacts());
                });
            });

            ContextMenu menu = new ContextMenu(editItem, deleteItem);
            Label label = new Label(display);
            label.setContextMenu(menu);

            resultList.getItems().add(display);
            resultList.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2) {
                    label.getContextMenu().show(resultList, event.getScreenX(), event.getScreenY());
                }
            });
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
