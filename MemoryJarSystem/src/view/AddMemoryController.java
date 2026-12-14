package view;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import model.Category;
import model.Memory;
import model.MemoryModel;
import model.PeriodMemory;
import model.Photo;
import model.SingleDayMemory;
import model.Song;

import java.time.LocalDate;

public class AddMemoryController
{
    @FXML private TextField titleField;
    @FXML private TextArea descriptionArea;
    @FXML private ComboBox<Category> categoryBox;
    @FXML private ComboBox<String> typeBox;
    @FXML private HBox singleDateRow;
    @FXML private HBox periodDateRow;
    @FXML private DatePicker datePicker;
    @FXML private DatePicker startDatePicker;
    @FXML private DatePicker endDatePicker;
    @FXML private TextField locationField;
    @FXML private TextField moodField;
    @FXML private TextArea notesArea;
    @FXML private TextField songTitleField;
    @FXML private TextField songArtistField;
    @FXML private ListView<Photo> photosList;
    @FXML private CheckBox favoriteBox;
    @FXML private Label messageLabel;

    private ViewHandler viewHandler;
    private MemoryModel model;
    private final PhotoFiles photoFiles = new PhotoFiles();

    @FXML
    private void initialize()
    {
        typeBox.getItems().addAll("Single day", "Period");
        photosList.setCellFactory(list -> new ListCell<>()
        {
            @Override
            protected void updateItem(Photo photo, boolean empty)
            {
                super.updateItem(photo, empty);
                setText(empty || photo == null ? null
                    : java.nio.file.Path.of(photo.getFileName()).getFileName().toString());
            }
        });
        typeBox.setValue("Single day");
        typeBox.valueProperty().addListener((observable, oldValue, newValue) ->
        {
            boolean period = "Period".equals(newValue);
            singleDateRow.setVisible(!period);
            singleDateRow.setManaged(!period);
            periodDateRow.setVisible(period);
            periodDateRow.setManaged(period);
        });
    }

    public void init(ViewHandler viewHandler, MemoryModel model)
    {
        this.viewHandler = viewHandler;
        this.model = model;
        categoryBox.getItems().setAll(model.getCategories());
    }

    @FXML
    private void onSave()
    {
        String title = titleField.getText().trim();
        String description = descriptionArea.getText().trim();
        Category category = categoryBox.getValue();

        if (title.isEmpty() || description.isEmpty() || category == null)
        {
            messageLabel.setText("Enter a title, description and category.");
            return;
        }

        String songTitle = songTitleField.getText().trim();
        String songArtist = songArtistField.getText().trim();
        if (songTitle.isEmpty() != songArtist.isEmpty())
        {
            messageLabel.setText("Enter both the song title and artist, or leave both empty.");
            return;
        }

        try
        {
            Memory memory;
            if ("Period".equals(typeBox.getValue()))
            {
                LocalDate start = startDatePicker.getValue();
                LocalDate end = endDatePicker.getValue();
                if (start == null || end == null)
                {
                    messageLabel.setText("Choose both start and end dates.");
                    return;
                }
                if (end.isBefore(start))
                {
                    messageLabel.setText("End date cannot be before start date.");
                    return;
                }
                memory = new PeriodMemory(title, description, category,
                    toModelDate(start), toModelDate(end));
            }
            else
            {
                LocalDate date = datePicker.getValue();
                if (date == null)
                {
                    messageLabel.setText("Choose a date.");
                    return;
                }
                memory = new SingleDayMemory(title, description, category, toModelDate(date));
            }

            if (!locationField.getText().isBlank())
            {
                memory.setLocation(locationField.getText().trim());
            }
            if (!moodField.getText().isBlank())
            {
                memory.setMood(moodField.getText().trim());
            }
            if (!notesArea.getText().isBlank())
            {
                memory.setNotesAboutPeople(notesArea.getText().trim());
            }
            if (!songTitle.isEmpty())
            {
                memory.setSong(new Song(songTitle, songArtist));
            }
            for (Photo photo : photosList.getItems())
            {
                memory.addPhoto(photo);
            }
            memory.setIsFavorite(favoriteBox.isSelected());

            model.addMemory(memory);
            model.save();
            viewHandler.openView("main");
        }
        catch (IllegalArgumentException exception)
        {
            messageLabel.setText(exception.getMessage());
        }
        catch (IllegalStateException exception)
        {
            messageLabel.setText("Memory was added, but saving failed: " + exception.getMessage());
        }
    }

    @FXML
    private void onChoosePhoto()
    {
        try
        {
            Photo photo = photoFiles.chooseAndCopy(titleField.getScene().getWindow());
            if (photo != null) photosList.getItems().add(photo);
        }
        catch (IllegalArgumentException | IllegalStateException exception)
        {
            messageLabel.setText(exception.getMessage());
        }
    }

    @FXML
    private void onRemovePhoto()
    {
        Photo selected = photosList.getSelectionModel().getSelectedItem();
        if (selected != null) photosList.getItems().remove(selected);
    }

    @FXML
    private void onBack()
    {
        viewHandler.openView("main");
    }

    private model.Date toModelDate(LocalDate date)
    {
        return new model.Date(date.getDayOfMonth(), date.getMonthValue(), date.getYear());
    }
}
