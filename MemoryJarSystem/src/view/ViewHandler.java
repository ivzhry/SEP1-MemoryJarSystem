package view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.MemoryModel;

import java.io.IOException;
import java.net.URL;

public class ViewHandler
{
    private Stage stage;
    private final MemoryModel model;

    public ViewHandler(MemoryModel model)
    {
        if (model == null)
        {
            throw new IllegalArgumentException("Model cannot be null");
        }
        this.model = model;
    }

    public void start(Stage stage)
    {
        this.stage = stage;
        this.stage.setTitle("Memory Jar");
        openView("main");
        this.stage.show();
    }

    public void openView(String viewId)
    {
        if (stage == null)
        {
            throw new IllegalStateException("Start ViewHandler before opening a view");
        }

        String fileName;
        if ("main".equals(viewId))
        {
            fileName = "MainView.fxml";
        }
        else if ("find".equals(viewId))
        {
            fileName = "FindMemory.fxml";
        }
        else if ("add".equals(viewId))
        {
            fileName = "AddMemory.fxml";
        }
        else if ("manage".equals(viewId))
        {
            fileName = "ManageMemory.fxml";
        }
        else if ("rediscover".equals(viewId))
        {
            fileName = "RediscoverMemory.fxml";
        }
        else if ("statistics".equals(viewId))
        {
            fileName = "Statistics.fxml";
        }
        else
        {
            throw new IllegalArgumentException("Unknown view: " + viewId);
        }

        URL file = ViewHandler.class.getResource(fileName);
        if (file == null)
        {
            throw new IllegalStateException("Cannot find view/" + fileName);
        }

        try
        {
            FXMLLoader loader = new FXMLLoader(file);
            Parent root = loader.load();

            if ("main".equals(viewId))
            {
                MainViewController controller = loader.getController();
                controller.init(this, model);
            }
            else if ("find".equals(viewId))
            {
                FindMemoryController controller = loader.getController();
                controller.setModel(model);
                controller.setViewHandler(this);
            }
            else if ("add".equals(viewId))
            {
                AddMemoryController controller = loader.getController();
                controller.init(this, model);
            }
            else if ("manage".equals(viewId))
            {
                ManageMemoryController controller = loader.getController();
                controller.init(this, model);
            }
            else if ("rediscover".equals(viewId))
            {
                RediscoverMemoryController controller = loader.getController();
                controller.init(this, model);
            }
            else
            {
                StatisticsController controller = loader.getController();
                controller.init(this, model);
            }

            stage.setScene(new Scene(root, 800, 600));
        }
        catch (IOException exception)
        {
            throw new IllegalStateException("Could not open " + fileName, exception);
        }
    }
}
