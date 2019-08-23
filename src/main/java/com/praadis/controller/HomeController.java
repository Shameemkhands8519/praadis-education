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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.PickResult;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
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
		mainGrid.getChildren().clear();
		subject = subjectService.findAll();
		showMainSubject(subject);
	}

	@FXML
	public void search() {
		System.out.println("Call");
	}

	public void showMainSubject(List<Subject> subject2) {
		final Background focusBackground = new Background(
				new BackgroundFill(Color.BLUE, CornerRadii.EMPTY, Insets.EMPTY));
		final Background unfocusBackground = new Background(
				new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY));
		int nor = 0;
		if (subject2.size() % 6 == 0) {
			nor = subject2.size() / 6;
		} else {
			nor = (subject2.size() / 6) + 1;
		}
		try {
			int pos = 0;
			for (int row = 0; row < nor; row++) {
				for (int col = 0; col < 6; col++) {
					if (pos < subject2.size()) {
						Subject sub = subject2.get(pos);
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
		/*
		 * int count = 0; for (int row = 0; row < chapterList.size(); row++) { for (int
		 * col = 0; col < chapterList.size(); col++) { Chapter chapter =
		 * chapterList.get(count); topicList =
		 * topicRepository.findTopicByChapterId(chapter.getChapterId()); for(Topic topic
		 * :topicList) { VBox imageVBox = new VBox(); Image image = new
		 * Image(chapter.getChapterImg(), 100, 100, false, true); ImageView imageView =
		 * new ImageView(image); imageView.setSmooth(true); imageView.setCache(true);
		 * imageView.setPreserveRatio(true);
		 * imageView.setId(String.valueOf(chapter.getChapterId()));
		 * imageVBox.getChildren().addAll(chapter.getChapterName(),imageView, new
		 * Text(""+ sub.getSubject_name())); } mainGrid.add(imageVBox, col, row);
		 * count++; } }
		 */
		
		/*
		 * int rows = chapterList2.size(); GridPane grid = new GridPane(); for (int i =
		 * 0; i < rows; i++) { Chapter chapter = chapterList2.get(i); Label label = new
		 * Label(chapter.getChapterName()); label.setFont(new Font(30)); topicList =
		 * topicRepository.findTopicByChapterId(chapter.getChapterId()); int col =
		 * topicList.size(); int count = 0; for (Topic topic : topicList) { count++;
		 * for(int j =count;count < col;j++) { VBox imageVBox = new VBox(); Image image
		 * = new Image(chapter.getChapterImg(), 100, 100, false, true); ImageView
		 * imageView = new ImageView(image); imageView.setSmooth(true);
		 * imageView.setCache(true); imageView.setPreserveRatio(true);
		 * imageView.setId(String.valueOf(chapter.getChapterId()));
		 * imageVBox.getChildren().addAll(imageView, new Text(topic.getTopicName()));
		 * grid.add(imageVBox, 0, i); break; } } mainAncharPane.getChildren().add(grid);
		 * }
		 */
	}

	private void createGridPane(List<Chapter> chapterList2) {
		int rows = chapterList2.size();
		GridPane grid = new GridPane();
		int col = 0;
		for (int row = 0; row < rows; row++) {
			Chapter chapter = chapterList2.get(row);
			Label label = new Label(chapter.getChapterName());
			label.setFont(new Font(30));
			grid.add(label,col, row); // (child, columnIndex, rowIndex)
		}
		mainAncharPane.getChildren().add(grid);
	}

}
