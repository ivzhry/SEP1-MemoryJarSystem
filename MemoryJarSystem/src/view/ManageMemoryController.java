package view;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Category;
import model.Memory;
import model.MemoryModel;
import model.PeriodMemory;
import model.Photo;
import model.SingleDayMemory;
import model.Song;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

public class ManageMemoryController
{
    @FXML private ListView<Memory> memoriesList;
    @FXML private TextField titleField;
    @FXML private TextArea descriptionArea;
    @FXML private ComboBox<Category> categoryBox;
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
    @FXML private VBox associationSection;
    @FXML private ListView<SingleDayMemory> associatedList;
    @FXML private ComboBox<SingleDayMemory> singleDayBox;

    private ViewHandler viewHandler;
    private MemoryModel model;
    private final PhotoFiles photoFiles = new PhotoFiles();

    @FXML
    private void initialize()
    {
        memoriesList.setCellFactory(list -> new ListCell<>()
        {
            @Override
            protected void updateItem(Memory memory, boolean empty)
            {
                super.updateItem(memory, empty);
                setText(empty || memory == null ? null
                    : memory.getTitle() + " — " + memory.getFormattedDate());
            }
        });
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
        memoriesList.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldMemory, selected) -> showMemory(selected));
        associatedList.setCellFactory(list -> new ListCell<>()
        {
            @Override
            protected void updateItem(SingleDayMemory memory, boolean empty)
            {
                super.updateItem(memory, empty);
                setText(empty || memory == null ? null
                    : memory.getTitle() + " — " + memory.getFormattedDate());
            }
        });
        singleDayBox.setCellFactory(list -> new ListCell<>()
        {
            @Override
            protected void updateItem(SingleDayMemory memory, boolean empty)
            {
                super.updateItem(memory, empty);
                setText(empty || memory == null ? null
                    : memory.getTitle() + " — " + memory.getFormattedDate());
            }
        });
        singleDayBox.setButtonCell(new ListCell<>()
        {
            @Override
            protected void updateItem(SingleDayMemory memory, boolean empty)
            {
                super.updateItem(memory, empty);
                setText(empty || memory == null ? null
                    : memory.getTitle() + " — " + memory.getFormattedDate());
            }
        });
    }

    public void init(ViewHandler viewHandler, MemoryModel model)
    {
        this.viewHandler = viewHandler;
        this.model = model;
        categoryBox.getItems().setAll(model.getCategories());
        memoriesList.getItems().setAll(model.getMemories());
        messageLabel.setText("Choose a memory above.");
    }

    private void showMemory(Memory memory)
    {
        if (memory == null)
        {
            associationSection.setVisible(false);
            associationSection.setManaged(false);
            associatedList.getItems().clear();
            singleDayBox.getItems().clear();
            titleField.clear();
            descriptionArea.clear();
            categoryBox.setValue(null);
            datePicker.setValue(null);
            startDatePicker.setValue(null);
            endDatePicker.setValue(null);
            locationField.clear();
            moodField.clear();
            notesArea.clear();
            songTitleField.clear();
            songArtistField.clear();
            photosList.getItems().clear();
            favoriteBox.setSelected(false);
            messageLabel.setText("Choose a memory above.");
            return;
        }

        titleField.setText(memory.getTitle());
        descriptionArea.setText(memory.getDescription());
        categoryBox.setValue(memory.getCategory());
        boolean period = memory instanceof PeriodMemory;
        associationSection.setVisible(period);
        associationSection.setManaged(period);
        if (period)
        {
            refreshAssociations((PeriodMemory) memory);
        }
        singleDateRow.setVisible(!period);
        singleDateRow.setManaged(!period);
        periodDateRow.setVisible(period);
        periodDateRow.setManaged(period);
        if (period)
        {
            PeriodMemory p = (PeriodMemory) memory;
            startDatePicker.setValue(toLocalDate(p.getStartDate()));
            endDatePicker.setValue(toLocalDate(p.getEndDate()));
        }
        else
        {
            datePicker.setValue(toLocalDate(((SingleDayMemory) memory).getDate()));
        }
        locationField.setText(emptyIfNull(memory.getLocation()));
        moodField.setText(emptyIfNull(memory.getMood()));
        notesArea.setText(emptyIfNull(memory.getNotesAboutPeople()));
        Song song = memory.getSong();
        songTitleField.setText(song == null ? "" : song.getTitle());
        songArtistField.setText(song == null ? "" : song.getArtist());
        photosList.getItems().setAll(memory.getPhotos());
        favoriteBox.setSelected(memory.getIsFavorite());
        messageLabel.setText("");
    }

    private void refreshAssociations(PeriodMemory period)
    {
        ArrayList<SingleDayMemory> linked = period.getSingleDayMemories();
        associatedList.getItems().setAll(linked);
        singleDayBox.getItems().clear();
        for (Memory memory : model.getMemories())
        {
            if (memory instanceof SingleDayMemory)
            {
                SingleDayMemory day = (SingleDayMemory) memory;
                model.Date date = day.getDate();
                if (!linked.contains(day)
                    && !date.isBefore(period.getStartDate())
                    && !period.getEndDate().isBefore(date))
                {
                    singleDayBox.getItems().add(day);
                }
            }
        }
        singleDayBox.setValue(null);
    }

    @FXML
    private void onAssociate()
    {
        Memory selected = memoriesList.getSelectionModel().getSelectedItem();
        SingleDayMemory day = singleDayBox.getValue();
        if (!(selected instanceof PeriodMemory) || day == null)
        {
            messageLabel.setText("Choose a period and a single-day memory within its dates.");
            return;
        }
        PeriodMemory period = (PeriodMemory) selected;
        model.associateMemory(day, period);
        refreshAssociations(period);
        try
        {
            model.save();
            messageLabel.setText("Memory associated.");
        }
        catch (IllegalStateException exception)
        {
            messageLabel.setText("Association is visible now, but saving failed: "
                + exception.getMessage());
        }
    }

    @FXML
    private void onDissociate()
    {
        Memory selected = memoriesList.getSelectionModel().getSelectedItem();
        SingleDayMemory day = associatedList.getSelectionModel().getSelectedItem();
        if (!(selected instanceof PeriodMemory) || day == null)
        {
            messageLabel.setText("Choose an associated single-day memory first.");
            return;
        }
        PeriodMemory period = (PeriodMemory) selected;
        model.dissociateMemory(day, period);
        refreshAssociations(period);
        try
        {
            model.save();
            messageLabel.setText("Association removed. The memory was not deleted.");
        }
        catch (IllegalStateException exception)
        {
            messageLabel.setText("Association was removed, but saving failed: "
                + exception.getMessage());
        }
    }

    @FXML
    private void onSave()
    {
        Memory memory = memoriesList.getSelectionModel().getSelectedItem();
        if (memory == null)
        {
            messageLabel.setText("Choose a memory first.");
            return;
        }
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

        LocalDate date = datePicker.getValue();
        LocalDate start = startDatePicker.getValue();
        LocalDate end = endDatePicker.getValue();
        if (memory instanceof PeriodMemory)
        {
            if (start == null || end == null || end.isBefore(start))
            {
                messageLabel.setText("Choose a valid start and end date.");
                return;
            }
            for (SingleDayMemory linked : ((PeriodMemory) memory).getSingleDayMemories())
            {
                LocalDate linkedDate = toLocalDate(linked.getDate());
                if (linkedDate.isBefore(start) || linkedDate.isAfter(end))
                {
                    messageLabel.setText("The new dates exclude an associated memory. Remove its association first.");
                    return;
                }
            }
        }
        else if (date == null)
        {
            messageLabel.setText("Choose a date.");
            return;
        }
        else
        {
            for (Memory candidate : model.getMemories())
            {
                if (candidate instanceof PeriodMemory)
                {
                    PeriodMemory period = (PeriodMemory) candidate;
                    if (period.getSingleDayMemories().contains(memory)
                        && (date.isBefore(toLocalDate(period.getStartDate()))
                        || date.isAfter(toLocalDate(period.getEndDate()))))
                    {
                        messageLabel.setText("The new date falls outside an associated period. Remove its association first.");
                        return;
                    }
                }
            }
        }

        ArrayList<Photo> photos = new ArrayList<>(photosList.getItems());

        try
        {
            memory.setTitle(title);
            memory.setDescription(description);
            memory.setCategory(category);
            if (memory instanceof PeriodMemory)
            {
                ((PeriodMemory) memory).setPeriod(toModelDate(start), toModelDate(end));
            }
            else
            {
                ((SingleDayMemory) memory).setDate(toModelDate(date));
            }
            memory.setLocation(blankToNull(locationField.getText()));
            memory.setMood(blankToNull(moodField.getText()));
            memory.setNotesAboutPeople(blankToNull(notesArea.getText()));
            memory.setSong(songTitle.isEmpty() ? null : new Song(songTitle, songArtist));
            for (Photo oldPhoto : memory.getPhotos()) memory.removePhoto(oldPhoto);
            for (Photo photo : photos) memory.addPhoto(photo);
            model.setFavorite(memory, favoriteBox.isSelected());
            model.updateMemory(memory);
            if (memory instanceof PeriodMemory)
            {
                refreshAssociations((PeriodMemory) memory);
            }
            memoriesList.refresh();
            messageLabel.setText("Changes saved.");
        }
        catch (IllegalArgumentException exception)
        {
            messageLabel.setText("Invalid value: " + exception.getMessage());
        }
        catch (IllegalStateException exception)
        {
            memoriesList.refresh();
            messageLabel.setText("Changes are visible now, but saving failed: "
                + exception.getMessage());
        }
    }

    @FXML
    private void onChoosePhoto()
    {
        if (memoriesList.getSelectionModel().getSelectedItem() == null)
        {
            messageLabel.setText("Choose a memory first.");
            return;
        }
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
    private void onDelete()
    {
        Memory memory = memoriesList.getSelectionModel().getSelectedItem();
        if (memory == null)
        {
            messageLabel.setText("Choose a memory first.");
            return;
        }
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Delete Memory");
        confirmation.setHeaderText("Delete '" + memory.getTitle() + "'?");
        confirmation.setContentText("This action cannot be undone.");
        Optional<ButtonType> answer = confirmation.showAndWait();
        if (answer.isEmpty() || answer.get() != ButtonType.OK) return;

        model.removeMemory(memory);
        memoriesList.getItems().setAll(model.getMemories());
        try
        {
            model.save();
            messageLabel.setText("Memory deleted.");
        }
        catch (IllegalStateException exception)
        {
            messageLabel.setText("Memory was deleted, but saving failed: " + exception.getMessage());
        }
    }

    @FXML
    private void onBack()
    {
        viewHandler.openView("main");
    }

    private static String emptyIfNull(String value)
    {
        return value == null ? "" : value;
    }

    private static String blankToNull(String value)
    {
        return value.isBlank() ? null : value.trim();
    }

    private static model.Date toModelDate(LocalDate date)
    {
        return new model.Date(date.getDayOfMonth(), date.getMonthValue(), date.getYear());
    }

    private static LocalDate toLocalDate(model.Date date)
    {
        return LocalDate.of(date.getYear(), date.getMonth(), date.getDay());
    }
}
