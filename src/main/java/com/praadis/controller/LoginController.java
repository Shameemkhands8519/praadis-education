package com.praadis.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;
import com.praadis.config.StageManager;
import com.praadis.service.SubjectService;
import com.praadis.service.UserService;
import com.praadis.utils.FxmlView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * @author shameem khan
 * @since 15-08-2019
 */

@Controller
public class LoginController implements Initializable {

	@FXML
	private Button btnLogin;

	@FXML
	private PasswordField password;

	@FXML
	private TextField username;

	@FXML
	private Label lblLogin;

	@Autowired
	private UserService userService;

	@Autowired
	private SubjectService subjectService;

	@Lazy
	@Autowired
	private StageManager stageManager;

	public void login(ActionEvent event) {
		stageManager.switchScene(FxmlView.HOME);
	}

	/*
	 * @FXML private void login(ActionEvent event) throws IOException { if
	 * (userService.authenticate(getUsername(), getPassword())) {
	 * stageManager.switchScene(FxmlView.HOME); } else {
	 * stageManager.switchScene(FxmlView.HOME); lblLogin.setText("Login Failed."); }
	 * }
	 */

	public String getPassword() {
		return password.getText();
	}

	public String getUsername() {
		return username.getText();
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {

	}

}
