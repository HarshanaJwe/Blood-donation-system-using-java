import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

public class BloodDonationUI extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Blood Donation System");

        // Main Layout
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        // Labels and Inputs
        Label statusLabel = new Label("Have you donated blood before?");
        ToggleGroup statusGroup = new ToggleGroup();
        RadioButton yesButton = new RadioButton("Yes");
        RadioButton noButton = new RadioButton("No");
        yesButton.setToggleGroup(statusGroup);
        noButton.setToggleGroup(statusGroup);

        Button proceedButton = new Button("Proceed");
        grid.add(statusLabel, 0, 0);
        grid.add(yesButton, 0, 1);
        grid.add(noButton, 0, 2);
        grid.add(proceedButton, 0, 3);

        // Scenes for new and existing donors
        Scene mainScene = new Scene(grid, 400, 300);
        primaryStage.setScene(mainScene);
        primaryStage.show();

        proceedButton.setOnAction(event -> {
            if (noButton.isSelected()) {
                // New Donor UI
                Stage newDonorStage = new Stage();
                GridPane newDonorGrid = new GridPane();
                newDonorGrid.setPadding(new Insets(10));
                newDonorGrid.setHgap(10);
                newDonorGrid.setVgap(10);

                Label nameLabel = new Label("Full Name:");
                TextField nameField = new TextField();
                Label ageLabel = new Label("Age:");
                TextField ageField = new TextField();
                Label genderLabel = new Label("Gender (Male/Female):");
                TextField genderField = new TextField();
                Label nicLabel = new Label("NIC:");
                TextField nicField = new TextField();
                Label addressLabel = new Label("Address:");
                TextField addressField = new TextField();
                Label phoneLabel = new Label("Phone:");
                TextField phoneField = new TextField();
                Label emailLabel = new Label("Email:");
                TextField emailField = new TextField();
                Label bloodTypeLabel = new Label("Blood Type:");
                TextField bloodTypeField = new TextField();
                Label dateLabel = new Label("Donation Date (YYYY.MM.DD):");
                TextField dateField = new TextField();
                Label locationLabel = new Label("Donation Location:");
                TextField locationField = new TextField();
                Label timeLabel = new Label("Donation Time:");
                TextField timeField = new TextField();

                Button submitButton = new Button("Submit");

                newDonorGrid.add(nameLabel, 0, 0);
                newDonorGrid.add(nameField, 1, 0);
                newDonorGrid.add(ageLabel, 0, 1);
                newDonorGrid.add(ageField, 1, 1);
                newDonorGrid.add(genderLabel, 0, 2);
                newDonorGrid.add(genderField, 1, 2);
                newDonorGrid.add(nicLabel, 0, 3);
                newDonorGrid.add(nicField, 1, 3);
                newDonorGrid.add(addressLabel, 0, 4);
                newDonorGrid.add(addressField, 1, 4);
                newDonorGrid.add(phoneLabel, 0, 5);
                newDonorGrid.add(phoneField, 1, 5);
                newDonorGrid.add(emailLabel, 0, 6);
                newDonorGrid.add(emailField, 1, 6);
                newDonorGrid.add(bloodTypeLabel, 0, 7);
                newDonorGrid.add(bloodTypeField, 1, 7);
                newDonorGrid.add(dateLabel, 0, 8);
                newDonorGrid.add(dateField, 1, 8);
                newDonorGrid.add(locationLabel, 0, 9);
                newDonorGrid.add(locationField, 1, 9);
                newDonorGrid.add(timeLabel, 0, 10);
                newDonorGrid.add(timeField, 1, 10);
                newDonorGrid.add(submitButton, 1, 11);

                submitButton.setOnAction(e -> {
                    try {
                        String nic = nicField.getText();
                        BufferedWriter writer = new BufferedWriter(new FileWriter(nic + ".txt", true));
                        writer.write("Personal Information\n\nName:" + nameField.getText() + "\nAge:" + ageField.getText()
                                + "\nGender:" + genderField.getText() + "\nAddress:" + addressField.getText()
                                + "\nTel:" + phoneField.getText() + "\nE-mail:" + emailField.getText()
                                + "\n____________________________________________________\n");
                        writer.write("Blood donation details\n\nBlood Type:" + bloodTypeField.getText()
                                + "\nDonation Date:" + dateField.getText() + "\nLocation:" + locationField.getText()
                                + "\nAt:" + timeField.getText() + "\n____________________________________________________\n");
                        writer.close();
                        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Data saved successfully!");
                        alert.show();
                    } catch (Exception ex) {
                        Alert alert = new Alert(Alert.AlertType.ERROR, "Error saving data.");
                        alert.show();
                    }
                });

                Scene newDonorScene = new Scene(newDonorGrid, 500, 600);
                newDonorStage.setScene(newDonorScene);
                newDonorStage.setTitle("New Donor");
                newDonorStage.show();

            } else if (yesButton.isSelected()) {
                // Existing Donor UI
                Stage existingDonorStage = new Stage();
                GridPane existingDonorGrid = new GridPane();
                existingDonorGrid.setPadding(new Insets(10));
                existingDonorGrid.setHgap(10);
                existingDonorGrid.setVgap(10);

                Label nicLabel = new Label("NIC:");
                TextField nicField = new TextField();
                Label dateLabel = new Label("Donation Date (YYYY.MM.DD):");
                TextField dateField = new TextField();
                Label locationLabel = new Label("Donation Location:");
                TextField locationField = new TextField();
                Label timeLabel = new Label("Donation Time:");
                TextField timeField = new TextField();

                Button submitButton = new Button("Submit");

                existingDonorGrid.add(nicLabel, 0, 0);
                existingDonorGrid.add(nicField, 1, 0);
                existingDonorGrid.add(dateLabel, 0, 1);
                existingDonorGrid.add(dateField, 1, 1);
                existingDonorGrid.add(locationLabel, 0, 2);
                existingDonorGrid.add(locationField, 1, 2);
                existingDonorGrid.add(timeLabel, 0, 3);
                existingDonorGrid.add(timeField, 1, 3);
                existingDonorGrid.add(submitButton, 1, 4);

                submitButton.setOnAction(e -> {
                    try {
                        String nic = nicField.getText();
                        File file = new File(nic + ".txt");
                        if (file.exists()) {
                            BufferedWriter writer = new BufferedWriter(new FileWriter(nic + ".txt", true));
                            writer.write("Donation Date:" + dateField.getText() + "\nLocation:" + locationField.getText()
                                    + "\nAt:" + timeField.getText() + "\n____________________________________________________\n");
                            writer.close();
                            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Data updated successfully!");
                            alert.show();
                        } else {
                            Alert alert = new Alert(Alert.AlertType.ERROR, "File not found.");
                            alert.show();
                        }
                    } catch (Exception ex) {
                        Alert alert = new Alert(Alert.AlertType.ERROR, "Error updating data.");
                        alert.show();
                    }
                });

                Scene existingDonorScene = new Scene(existingDonorGrid, 500, 400);
                existingDonorStage.setScene(existingDonorScene);
                existingDonorStage.setTitle("Existing Donor");
                existingDonorStage.show();
            }
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}
