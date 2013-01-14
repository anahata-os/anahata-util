package com.anahata.util.jfx.dialog;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import com.anahata.util.jfx.JfxUtil;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Accordion;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

/**
 *
 * @author Robert Nagajek
 */
public class ErrorDialogController implements Initializable {
    @FXML
    private Accordion errorDetailsAccordion;
    
    @FXML
    private TextArea errorDetails;
    
    private Stage stage;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }
    
    @FXML
    public void close() {
        stage.close();
    }
    
    private void setEvents(List<ILoggingEvent> events) {
        if (events == null) {
            errorDetailsAccordion.setDisable(true);
            return;
        }
        
        StringBuilder sb = new StringBuilder();
        
        for (ILoggingEvent event : events) {
            if (event.getLevel() == Level.ERROR) {
                sb.append(event.getLoggerName());
                sb.append(": ");
                sb.append(event.getMessage());
                sb.append("\n");
            }
        }
        
        errorDetails.setText(sb.toString());
    }
    
    /**
     * Show an error dialog with optional logging events.
     * 
     * @param events Events. Can be null.
     */
    public static void show(List<ILoggingEvent> events) {
        FXMLLoader loader = JfxUtil.load("/error/ErrorDialog.fxml");
        ErrorDialogController controller = loader.getController();
        controller.setEvents(events);
        Parent root = loader.getRoot();
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        controller.stage = stage;
        stage.show();
    }
}
