package edu.mamse.john.advjava.javafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class JavaFXDemo extends Application {
	@Override
	public void start(Stage stage) {

		// -------------------------------
		// 1. Create Menu Bar
		// -------------------------------
		MenuBar menuBar = new MenuBar();

		Menu fileMenu = new Menu("File");
		MenuItem clearItem = new MenuItem("Clear");
		MenuItem exitItem = new MenuItem("Exit");

		fileMenu.getItems().addAll(clearItem, exitItem);

		Menu helpMenu = new Menu("Help");
		MenuItem aboutItem = new MenuItem("About");

		helpMenu.getItems().add(aboutItem);

		menuBar.getMenus().addAll(fileMenu, helpMenu);

		// -------------------------------
		// 2. Create JavaFX Controls
		// -------------------------------

		Label titleLabel = new Label("Student Registration Form");
		titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

		Label nameLabel = new Label("Name:");
		TextField nameField = new TextField();

		Label passwordLabel = new Label("Password:");
		PasswordField passwordField = new PasswordField();

		Label genderLabel = new Label("Gender:");

		RadioButton male = new RadioButton("Male");
		RadioButton female = new RadioButton("Female");

		ToggleGroup genderGroup = new ToggleGroup();
		male.setToggleGroup(genderGroup);
		female.setToggleGroup(genderGroup);

		HBox genderBox = new HBox(15, male, female);

		Label courseLabel = new Label("Course:");

		ComboBox<String> courseBox = new ComboBox<>();
		courseBox.getItems().addAll(
				"B.Sc Computer Science",
				"BCA",
				"B.A History",
				"B.A Tamil",
				"B.Com"
		);
		courseBox.setPromptText("Select Course");

		Label skillsLabel = new Label("Skills:");

		CheckBox javaCheck = new CheckBox("Java");
		CheckBox pythonCheck = new CheckBox("Python");
		CheckBox webCheck = new CheckBox("Web Development");

		HBox skillsBox = new HBox(15, javaCheck, pythonCheck, webCheck);

		Label dobLabel = new Label("Date of Birth:");
		DatePicker dobPicker = new DatePicker();

		Label addressLabel = new Label("Address:");
		TextArea addressArea = new TextArea();
		addressArea.setPrefRowCount(3);

		Button submitButton = new Button("Submit");
		Button clearButton = new Button("Clear");

		Label resultLabel = new Label();

		// -------------------------------
		// 3. GridPane Layout
		// -------------------------------

		GridPane grid = new GridPane();

		grid.setPadding(new Insets(20));
		grid.setHgap(10);
		grid.setVgap(12);

		grid.add(nameLabel, 0, 0);
		grid.add(nameField, 1, 0);

		grid.add(passwordLabel, 0, 1);
		grid.add(passwordField, 1, 1);

		grid.add(genderLabel, 0, 2);
		grid.add(genderBox, 1, 2);

		grid.add(courseLabel, 0, 3);
		grid.add(courseBox, 1, 3);

		grid.add(skillsLabel, 0, 4);
		grid.add(skillsBox, 1, 4);

		grid.add(dobLabel, 0, 5);
		grid.add(dobPicker, 1, 5);

		grid.add(addressLabel, 0, 6);
		grid.add(addressArea, 1, 6);

		HBox buttonBox = new HBox(15, submitButton, clearButton);
		buttonBox.setAlignment(Pos.CENTER);

		grid.add(buttonBox, 1, 7);
		grid.add(resultLabel, 1, 8);

		// -------------------------------
		// 4. Event Handling
		// -------------------------------

		submitButton.setOnAction(e -> {

			String name = nameField.getText();
			String course = courseBox.getValue();

			if (name.isEmpty() || course == null) {
				resultLabel.setText("Please enter Name and select Course.");
			} else {
				resultLabel.setText(
						"Registration Successful! Welcome " +
						name + " - " + course
				);
			}
		});

		clearButton.setOnAction(e -> clearForm(
				nameField,
				passwordField,
				genderGroup,
				courseBox,
				javaCheck,
				pythonCheck,
				webCheck,
				dobPicker,
				addressArea,
				resultLabel
		));

		// Menu: Clear
		clearItem.setOnAction(e -> clearForm(
				nameField,
				passwordField,
				genderGroup,
				courseBox,
				javaCheck,
				pythonCheck,
				webCheck,
				dobPicker,
				addressArea,
				resultLabel
		));

		// Menu: Exit
		exitItem.setOnAction(e -> stage.close());

		// Menu: About
		aboutItem.setOnAction(e -> {
			Alert alert = new Alert(Alert.AlertType.INFORMATION);
			alert.setTitle("About");
			alert.setHeaderText("JavaFX Controls Demo");
			alert.setContentText(
					"This application demonstrates JavaFX\n" +
					"Controls, Layouts, Menus and Events."
			);
			alert.showAndWait();
		});

		// -------------------------------
		// 5. BorderPane Layout
		// -------------------------------

		BorderPane root = new BorderPane();

		root.setTop(menuBar);

		VBox centerBox = new VBox(10, titleLabel, grid);
		centerBox.setAlignment(Pos.TOP_CENTER);
		centerBox.setPadding(new Insets(10));

		root.setCenter(centerBox);

		// -------------------------------
		// 6. Create Scene
		// -------------------------------

		Scene scene = new Scene(root, 750, 600);

		stage.setTitle("JavaFX Controls, Layouts and Menus");
		stage.setScene(scene);
		stage.show();
	}

	// Method to clear the form
	private void clearForm(
			TextField nameField,
			PasswordField passwordField,
			ToggleGroup genderGroup,
			ComboBox<String> courseBox,
			CheckBox javaCheck,
			CheckBox pythonCheck,
			CheckBox webCheck,
			DatePicker dobPicker,
			TextArea addressArea,
			Label resultLabel) {

		nameField.clear();
		passwordField.clear();

		genderGroup.selectToggle(null);

		courseBox.setValue(null);

		javaCheck.setSelected(false);
		pythonCheck.setSelected(false);
		webCheck.setSelected(false);

		dobPicker.setValue(null);
		addressArea.clear();

		resultLabel.setText("");
	}

	public static void main(String[] args) {
		launch(args);
	}
}
