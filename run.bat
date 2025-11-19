@REM mvn clean package
@REM java -cp "C:\VisualStudio\Java\proyecto-prograii\cineia-fork\cineia\target\01-1.0.0.jar" --module-path .\target\lib\ --add-modules javafx.controls,javafx.fxml com.cineia.Main
@REM jpackage --input target --name CineIA --main-jar 01-1.0.0.jar --main-class com.cineia.Main --type msi --win-shortcut --description "Cine IA" --icon .\src\main\resources\com\cineia\views\images\logo.ico --module-path .\target\lib\ --add-modules javafx.controls,javafx.fxml,java.base,java.logging --win-dir-chooser --win-console
