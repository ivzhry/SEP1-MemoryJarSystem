package view;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import model.Memory;
import model.MemoryModel;

import java.time.LocalDate;
import java.util.ArrayList;

public class RediscoverMemoryController
{
    @FXML private DatePicker dayPicker;
    @FXML private Label messageLabel;
    @FXML private ListView<Memory> resultsList;
    @FXML private TextArea detailsArea;

    private ViewHandler viewHandler;
    private MemoryModel model;

    @FXML
    private void initialize()
    {
        dayPicker.setValue(LocalDate.now());
        resultsList.setCellFactory(list -> new ListCell<>()
        {
            @Override
            protected void updateItem(Memory memory, boolean empty)
            {
                super.updateItem(memory, empty);
                setText(empty || memory == null ? null
                        : memory.getTitle() + " — " + memory.getFormattedDate());
            }
        });
        resultsList.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldMemory, selected) ->
                {
                    if (selected == null)
                    {
                        detailsArea.clear();
                    }
                    else
                    {
                        ArrayList<String> memoryDetails = model.getMemoryDetails(selected);
                        String categoryName = model.getCategoryName(selected);
                        ArrayList<String> additionalDetails = model.getAdditionalDetails(selected);

                        String details = "";

                        for (String detail : memoryDetails)
                        {
                            details += detail + "\n";
                        }

                        details += "Category: " + categoryName + "\n";

                        for (String detail : additionalDetails)
                        {
                            details += detail + "\n";
                        }

                        detailsArea.setText(details);
                    }
                });
    }

    public void init(ViewHandler viewHandler, MemoryModel model)
    {
        this.viewHandler = viewHandler;
        this.model = model;
        messageLabel.setText("Choose a way to rediscover your memories.");
    }

    @FXML
    private void onRandomMemory()
    {
        Memory memory = model.getRandomMemory();
        if (memory == null)
        {
            resultsList.getItems().clear();
            messageLabel.setText("No memories have been added yet.");
            return;
        }
        resultsList.getItems().setAll(memory);
        resultsList.getSelectionModel().selectFirst();
        messageLabel.setText("Here is a memory for you.");
    }

    @FXML
    private void onThisDay()
    {
        LocalDate chosen = dayPicker.getValue();
        if (chosen == null)
        {
            messageLabel.setText("Choose a day first.");
            return;
        }
        model.Date date = new model.Date(chosen.getDayOfMonth(),
                chosen.getMonthValue(), chosen.getYear());
        ArrayList<Memory> found = model.getOnThisDayMemories(date);
        resultsList.getItems().setAll(found);
        if (found.isEmpty())
        {
            messageLabel.setText("No memories from previous years on this day.");
        }
        else
        {
            resultsList.getSelectionModel().selectFirst();
            messageLabel.setText(found.size() + " memory/memories found.");
        }
    }

    @FXML
    private void onBack()
    {
        viewHandler.openView("main");
    }
}

