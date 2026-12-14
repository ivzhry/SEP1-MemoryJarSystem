package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import model.Memory;
import model.MemoryModel;
import model.Category;

import java.util.ArrayList;

public class FindMemoryController
{
    private MemoryModel model;
    private ViewHandler viewHandler;
    @FXML private TextField titleSearchField;
    @FXML private ComboBox<String> categoryFilterBox;
    @FXML private ListView<Memory> resultsList;
    @FXML private TextArea detailsArea;
    @FXML private Label messageLabel;

    public void setModel(MemoryModel model)
    {
        this.model = model;
        displayMemories(model.getMemories());
    }
    @FXML
    private void initialize()
    {
        categoryFilterBox.getItems().addAll(
                "All categories",
                "Vacation",
                "Events",
                "Birthday",
                "Family/Friends",
                "Meaningful Moments"
        );

        categoryFilterBox.setValue("All categories");

        detailsArea.setEditable(false);
        messageLabel.setText("");
        resultsList.setCellFactory(list -> new ListCell<Memory>()
        {
            @Override
            protected void updateItem(Memory memory, boolean empty)
            {
                super.updateItem(memory, empty);

                if (empty || memory == null)
                {
                    setText(null);
                }
                else
                {
                    setText(memory.getTitle());
                }
            }
        });
        resultsList.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldMemory, newMemory) ->
                {
                    if (newMemory == null)
                    {
                        detailsArea.clear();
                    }
                    else
                    {
                        displayMemoryDetails(newMemory);
                    }
                });
    }

    private void displayMemories(ArrayList<Memory> memories)
    {
        resultsList.getItems().setAll(memories);
    }

    private void displayMemoryDetails(Memory memory)
    {
        ArrayList<String> memoryDetails = model.getMemoryDetails(memory);
        String categoryName = model.getCategoryName(memory);
        ArrayList<String> additionalDetails = model.getAdditionalDetails(memory);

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


    @FXML
    private void searchMemory()
    {
        String title = titleSearchField.getText().trim();
        if (title.isEmpty())
        {
            messageLabel.setText("Please enter a memory title.");
            return;
        }
        messageLabel.setText("");
        ArrayList<Memory> memories = model.searchByTitle(title);

        displayMemories(memories);

        if (memories.isEmpty())
        {
            messageLabel.setText("No memories found.");
        }
    }
    @FXML
    private void filterMemories()
    {
        String category = categoryFilterBox.getValue();
        messageLabel.setText("");

        ArrayList<Memory> memories;

        if (category == null || category.equals("All categories"))
        {
            memories = model.getMemories();
        }
        else
        {
            memories = model.getMemoriesByCategory(new Category(category));
        }

        displayMemories(memories);

        if (memories.isEmpty())
        {
            messageLabel.setText("No memories found.");
        }
    }
    @FXML
    private void goBack()
    {
        viewHandler.openView("main");
    }
    public void setViewHandler(ViewHandler viewHandler)
    {
        this.viewHandler = viewHandler;
    }
}