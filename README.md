# JavaFX Spring Boot App
The application frontend created using JavaFX and backend services are implemented using Spring Boot. The app demonstrate simple CRUD operation and switching between two scenes with Login and User Dashboard view. 

# Getting Started:

1. Clone the project in your workspace using command - git clone https://github.com/RamAlapure/JavaFXSpringBootApp.git
2. Then import as maven project into eclipse.
3. Check Java 8 configuration if there is any error.
4. Update project as maven if dependencies are not resolved.
5. Create a schema javafx in your mysql database or open configuration file application.properties from resources directory and change schema name to your schema name and also change username and password.
6. If all goes well just run Main.java


Home Controller Work 


public static GridPane grid = new GridPane();
public static ScrollPane sp = new ScrollPane();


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
				label.setStyle("-fx-background-color:#33B8FF;"); 
//				label.setTextFill(Color.WHITE);
				grid.add(label, 0, rowCount);
				grid.setMargin(label, new Insets(50, 0, 0, 0));
				rowCount++;
				HBox staticImgBox = new HBox(50);
				HBox dynamicImageBox = new HBox(50);
				HBox hBox = new HBox(25);
				VBox vBox = new VBox();
				Label lbl = new Label();
				lbl.setText("shameem1");
				Image image = new Image("images/subject/Biology.png", 70, 70, false, true);
				ImageView imageView = new ImageView(image);
				imageView.setSmooth(true);
				imageView.setCache(true);
				imageView.setPreserveRatio(true);
				imageView.setId(String.valueOf(chapter.getChapterId()));
				vBox.getChildren().addAll(imageView, new Text("shameem2"));
				staticImgBox.getChildren().addAll(vBox);
				lbl.setGraphic(imageView);
				Image img = new Image("images/subject/Biology.png", 70, 70, false, true);
				Label lbel = new Label();
				lbel.setText("shameem1");
				for (int i = 0; i < 8; i++) {
					VBox colImageBox = new VBox();
					ImageView imgView = new ImageView(img);
					imgView.setSmooth(true);
					imgView.setCache(true);
					imgView.setPreserveRatio(true);
					lbel.setGraphic(imgView);
					colImageBox.getChildren().addAll(imgView, new Text("shameem+1"));
					dynamicImageBox.getChildren().addAll(colImageBox);
				}
				hBox.getChildren().addAll(staticImgBox, dynamicImageBox);
				hBox.setBackground(new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY)));
				grid.add(hBox, 0, rowCount);
				colCount++;
				topicList = topicRepository.findTopicByChapterId(chapter.getChapterId());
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
				
				videos.setOnAction(new EventHandler<ActionEvent>() {
				    @Override public void handle(ActionEvent e) {
				        Utils.alertBox("videos call");
				    }
				});
				
				practice.setOnAction(new EventHandler<ActionEvent>() {
				    @Override public void handle(ActionEvent e) {
				    	  Utils.alertBox("practice call");
				    }
				});
				
				assessment.setOnAction(new EventHandler<ActionEvent>() {
				    @Override public void handle(ActionEvent e) {
				    	Utils.alertBox("assessment call");
				    }
				});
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
	
	
	
	
	
	
	// new Question Answer 
	
	
	 VBox parent = new VBox();
        for (int i = 0; i < 6; i++) {
            HBox box = new HBox(40);
            Button button = new Button("Show");
            HBox butt = new HBox(23, button);
            Label head = new Label("Question No " + i);
            head.setFont(Font.font("Arial", 20));
            HBox Question = new HBox(40, head);
            Question.setMargin(Question, new Insets(20, 0, 0, 0));
            Label ques = new Label("What is Your Name " + i);
            ques.setFont(Font.font("Arial", 18));
            HBox hbox2 = new HBox(40, ques);
            Label taskLabel = new Label(i
                    + " Task Running..vnmnsdfmnsdfsdmfsdfsdfsdfsdfsdfsdfsdfsdfsdfsdfsdfsdfsdfssdsdsdsdsdsdsdsdsdsdsdsdsdsdsdsdsdsdsddfsdfsdfsdfsdfdsfsdfsdfsdfsdfsdfsdfsdfdsfsdfsdfsdfds");
            taskLabel.setVisible(false);
            taskLabel.setWrapText(true);
            Label finishLabel = new Label("Task Completed.");
            finishLabel.setVisible(false);
            box.getChildren().addAll(taskLabel);
            box.setMargin(Question, new Insets(20, 0, 0, 0));
            parent.getChildren().addAll(Question, hbox2, box, butt);
            parent.setMargin(Question, new Insets(20, 0, 0, 0));
            button.setOnAction(event -> {
                taskLabel.setVisible(true);
                finishLabel.setVisible(false);
                if (button.getText().equals("Hide")) {
                    button.setText("Show");
                    taskLabel.setVisible(false);
                } else {
                    button.setText("Hide");
                }
            });
        }
        ScrollPane pane = new ScrollPane();
        pane.setContent(parent);
        primaryStage.setScene(new Scene(pane, 1200, 600));
        primaryStage.show();