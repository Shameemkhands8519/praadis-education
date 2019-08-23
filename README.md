# JavaFX Spring Boot App
The application frontend created using JavaFX and backend services are implemented using Spring Boot. The app demonstrate simple CRUD operation and switching between two scenes with Login and User Dashboard view. 

# Getting Started:

1. Clone the project in your workspace using command - git clone https://github.com/RamAlapure/JavaFXSpringBootApp.git
2. Then import as maven project into eclipse.
3. Check Java 8 configuration if there is any error.
4. Update project as maven if dependencies are not resolved.
5. Create a schema javafx in your mysql database or open configuration file application.properties from resources directory and change schema name to your schema name and also change username and password.
6. If all goes well just run Main.java


            Image image = new Image("images/img.jpg", 200, 100, false, true);
            ImageView imageView = new ImageView(image);
            VBox originalViewBox = new VBox();
            imageView.setPreserveRatio(true);
            imageView.setSmooth(true);
            imageView.setCache(true);
            originalViewBox.getChildren().addAll(imageView, new Text("Shameem"));
            imgHbox.getChildren().addAll(originalViewBox);
            ScrollPane pane = new ScrollPane();
            pane.setContent(imgHbox);
            centerAnchor.getChildren().add(pane);
            
            
            GridPane.setValignment(node, VPos.CENTER); 