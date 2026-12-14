package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import model.Category;
import model.MemoryModel;

public class StatisticsController
{
    @FXML private Label totalLabel;
    @FXML private VBox categoryCounts;
    @FXML private TextField yearField;
    @FXML private Label yearCountLabel;
    @FXML private Label messageLabel;

    private ViewHandler viewHandler;
    private MemoryModel model;

    public void init(ViewHandler viewHandler, MemoryModel model)
    {
        this.viewHandler = viewHandler;
        this.model = model;
        totalLabel.setText("Total memories: " + model.getTotalMemoryCount());
        categoryCounts.getChildren().clear();
        for (Category category : model.getCategories())
        {
            categoryCounts.getChildren().add(new Label(category.getName() + ": "
                    + model.getMemoryCountByCategory(category)));
        }
    }

    @FXML
    private void onCheckYear()
    {
        String input = yearField.getText().trim();
        try
        {
            int year = Integer.parseInt(input);
            if (year < 1)
            {
                messageLabel.setText("Enter a positive year.");
                yearCountLabel.setText("");
                return;
            }
            yearCountLabel.setText("Memories in " + year + ": "
                    + model.getMemoryCountByYear(year));
            messageLabel.setText("");
        }
        catch (NumberFormatException exception)
        {
            messageLabel.setText("Enter a year as a whole number, such as 2025.");
            yearCountLabel.setText("");
        }
    }

    @FXML
    private void onBack()
    {
        viewHandler.openView("main");
    }
}

