/**
 * 
 */
package com.praadis.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import com.praadis.bean.Chapter;
import com.praadis.bean.Subject;
import com.praadis.bean.Topic;
import com.praadis.config.StageManager;
import com.praadis.repository.TopicRepository;
import com.praadis.service.ChapterService;
import com.praadis.service.SubjectService;
import com.praadis.utils.FxmlView;
import com.praadis.utils.Utils;

import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.PickResult;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

/**
 * @author new
 *
 */
@Controller
public class HomeController implements Initializable {

	@FXML
	Button btnSearch;

	@FXML
	Button btnBack;

	@FXML
	private Button btnLogin;

	@FXML
	AnchorPane mainAncharPane;

	@Autowired
	SubjectService subjectService;

	@Autowired
	ChapterService chapterService;

	@Autowired
	TopicRepository topicRepository;

	@FXML
	GridPane mainGrid;

	public static GridPane grid = new GridPane();
	public static ScrollPane sp = new ScrollPane();

	@Lazy
	@Autowired
	private StageManager stageManager;

	private List<Subject> subject = FXCollections.observableArrayList();
	private List<Chapter> chapterList = FXCollections.observableArrayList();
	private List<Topic> topicList = FXCollections.observableArrayList();

	public void logout(ActionEvent event) {
		stageManager.switchScene(FxmlView.LOGIN);
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		clear();
		showMainSubject();
	}

	@FXML
	public void search() {
		System.out.println("Call");
	}

	@FXML
	public void back() {
		grid.setVisible(false);
		sp.setVisible(false);
		showMainSubject();
	}

	public void showMainSubject() {
		mainGrid.setVisible(true);
		subject = subjectService.findAll();
		final Background focusBackground = new Background(
				new BackgroundFill(Color.BLUE, CornerRadii.EMPTY, Insets.EMPTY));
		final Background unfocusBackground = new Background(
				new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY));
		int nor = 0;
		if (subject.size() % 6 == 0) {
			nor = subject.size() / 6;
		} else {
			nor = (subject.size() / 6) + 1;
		}
		try {
			int pos = 0;
			for (int row = 0; row < nor; row++) {
				for (int col = 0; col < 6; col++) {
					if (pos < subject.size()) {
						Subject sub = subject.get(pos);
						VBox originalViewBox = new VBox();
						try {
							Image image = new Image(sub.getSubject_img(), 100, 100, false, true);
							ImageView imageView = new ImageView(image);
							imageView.setSmooth(true);
							imageView.setCache(true);
							imageView.setPreserveRatio(true);
							imageView.setId(String.valueOf(sub.getSubject_id()));
							originalViewBox.getChildren().addAll(imageView, new Text("  " + sub.getSubject_name()));
							imageView.setOnMouseClicked(value -> {
								PickResult result = value.getPickResult();
								Node node = result.getIntersectedNode();
								showChapter(Integer.valueOf(node.getId()));
							});
						} catch (Exception e) {
							e.printStackTrace();
						}
						originalViewBox.setOnMouseClicked((e) -> {
							originalViewBox.requestFocus();
						});
						originalViewBox.backgroundProperty().bind(Bindings.when(originalViewBox.focusedProperty())
								.then(focusBackground).otherwise(unfocusBackground));
						mainGrid.setAlignment(Pos.CENTER);
						mainGrid.add(originalViewBox, col, row);
						pos++;
					} else {
						break;
					}
				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();

		}
	}

	public void showChapter(Integer chapterId) {
		mainGrid.setVisible(false);
		chapterList = chapterService.findChapetersBySubjectId(chapterId);
		createGridPane(chapterList);
	}

	private void createGridPane(List<Chapter> chapterList2) {
		grid.getChildren().clear();
		if (chapterList2.size() != 0) {
			int rows = chapterList2.size();
			int colCount = 0;
			int rowCount = 0;
			int index = 0;
			for (int row = 0; row < rows; row++) {
				colCount = 0;
				Chapter chapter = chapterList2.get(row);
				Label label = new Label(chapter.getChapterName());
				label.setFont(new Font(20));
				grid.add(label, 0, rowCount);
				grid.setMargin(label, new Insets(40, 0, 0, 0));
				rowCount++;
				HBox staticImgBox = new HBox(50);
				HBox dynamicImageBox = new HBox(50);
				HBox hBox = new HBox(25);
				Label lbl = new Label();
				lbl.setText("shameem1");
				Image image = new Image("images/subject/Biology.png", 70, 70, false, true);
				ImageView imageView = new ImageView(image);
				imageView.setSmooth(true);
				imageView.setCache(true);
				imageView.setPreserveRatio(true);
				imageView.setId(String.valueOf(chapter.getChapterId()));
				staticImgBox.getChildren().addAll(imageView);

				lbl.setGraphic(imageView);
				Image img = new Image("images/subject/Biology.png", 70, 70, false, true);
				Label lbel = new Label();
				lbel.setText("shameem1");
				for (int i = 0; i < 5; i++) {
					ImageView imgView = new ImageView(img);
					imgView.setSmooth(true);
					imgView.setCache(true);
					imgView.setPreserveRatio(true);
					lbel.setGraphic(imgView);
					dynamicImageBox.getChildren().addAll(imgView);
					// dynamicImageBox.setMargin(arg0, arg1);
				}
				hBox.getChildren().addAll(staticImgBox, dynamicImageBox);
				grid.add(hBox, 0, rowCount);
				colCount++;
				topicList = topicRepository.findTopicByChapterId(chapter.getChapterId());
				/*
				 * for (int j = colCount; j <= 2; j++) {
				 * 
				 * // Topic topic = topicList.get(index); VBox colImageBox = new VBox(); Image
				 * img1 = new Image("images/subject/Biology.png", 70, 70, false, true);
				 * ImageView imgView1 = new ImageView(img); imgView1.setSmooth(true);
				 * imgView1.setCache(true); imgView1.setPreserveRatio(true); //
				 * imageView.setId(String.valueOf(topic.getTopicId()));
				 * colImageBox.getChildren().addAll(imgView1, new Text("shameem2"));
				 * grid.add(colImageBox, colCount, rowCount); colCount++; index++; }
				 */
				rowCount++;
				HBox hbox = new HBox(20);
				Image img1 = new Image("images/subject/Biology.png", 30, 30, false, true);
				ImageView Icon = new ImageView(img1);
				ImageView Icon2 = new ImageView(img1);
				ImageView Icon3 = new ImageView(img1);
				Button videos = new Button("Watch Videos");
				Button practice = new Button("Practice");
				Button assessment = new Button("Assessment");
				videos.setGraphic(Icon2);
				assessment.setGraphic(Icon3);
				practice.setGraphic(Icon);
				hbox.setSpacing(6);
				hbox.getChildren().addAll(videos, practice, assessment);
				grid.add(hbox, 0, rowCount);
			}
			grid.setPrefSize(mainAncharPane.getPrefWidth(), mainAncharPane.getPrefHeight());
			sp.setContent(grid);
			mainAncharPane.getChildren().clear();
			mainAncharPane.getChildren().add(sp);
		} else {
			Utils.alertBox("No Chapter Found!");
			showMainSubject();
		}
	}

	private void clear() {
		topicList.clear();
		subject.clear();
		chapterList.clear();
		mainGrid.getChildren().clear();
	}
}
