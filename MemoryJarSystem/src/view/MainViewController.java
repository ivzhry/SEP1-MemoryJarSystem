package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import model.MemoryModel;
import model.Photo;

import java.util.ArrayList;

public class MainViewController
{
    @FXML private ListView<MemoryViewModel> memoriesList;
    @FXML private Label detailsLabel;
    @FXML private ImageView photoImage;
    @FXML private HBox photoControls;
    @FXML private Label photoStatus;
    private ViewHandler viewHandler;
    private final PhotoFiles photoFiles = new PhotoFiles();
    private ArrayList<Photo> selectedPhotos = new ArrayList<>();
    private int photoIndex;

    public void init(ViewHandler viewHandler, MemoryModel model)
    {
        this.viewHandler = viewHandler;
        MemoryListViewModel listViewModel = new MemoryListViewModel(model);
        memoriesList.setItems(listViewModel.getItems());

        memoriesList.setCellFactory(list -> new ListCell<>()
        {
            @Override
            protected void updateItem(MemoryViewModel item, boolean empty)
            {
                super.updateItem(item, empty);
                setText(empty || item == null
                    ? null
                    : item.getTitle() + " — " + item.getDate());
            }
        });

        memoriesList.getSelectionModel().selectedItemProperty()
            .addListener((observable, oldItem, selectedItem) ->
            {
                if (selectedItem == null)
                {
                    detailsLabel.setText("Select a memory");
                    selectedPhotos.clear();
                }
                else
                {
                    ArrayList<String> memoryDetails =
                        model.getMemoryDetails(selectedItem.getMemory());

                    String categoryName =
                        model.getCategoryName(selectedItem.getMemory());

                    ArrayList<String> additionalDetails =
                        model.getAdditionalDetails(selectedItem.getMemory());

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

                    detailsLabel.setText(details);
                    selectedPhotos = selectedItem.getMemory().getPhotos();
                    photoIndex = 0;
                }
                showPhoto();
            });
    }

    private void showPhoto()
    {
        boolean hasPhotos = !selectedPhotos.isEmpty();
        photoControls.setVisible(hasPhotos);
        photoControls.setManaged(hasPhotos);
        if (!hasPhotos)
        {
            photoImage.setImage(null);
            photoImage.setVisible(false);
            photoImage.setManaged(false);
            return;
        }
        Image image = photoFiles.load(selectedPhotos.get(photoIndex));
        photoImage.setImage(image);
        photoImage.setVisible(image != null);
        photoImage.setManaged(image != null);
        photoStatus.setText(image == null ? "Photo file not found"
            : "Photo " + (photoIndex + 1) + " of " + selectedPhotos.size());
    }

    @FXML
    private void onPreviousPhoto()
    {
        if (selectedPhotos.isEmpty()) return;
        photoIndex = (photoIndex - 1 + selectedPhotos.size()) % selectedPhotos.size();
        showPhoto();
    }

    @FXML
    private void onNextPhoto()
    {
        if (selectedPhotos.isEmpty()) return;
        photoIndex = (photoIndex + 1) % selectedPhotos.size();
        showPhoto();
    }
    @FXML
    private void onFindMemory()
    {
        viewHandler.openView("find");
    }

    @FXML
    private void onAddMemory()
    {
        viewHandler.openView("add");
    }

    @FXML
    private void onManageMemory()
    {
        viewHandler.openView("manage");
    }

    @FXML
    private void onRediscoverMemory()
    {
        viewHandler.openView("rediscover");
    }

    @FXML
    private void onStatistics()
    {
        viewHandler.openView("statistics");
    }
}
