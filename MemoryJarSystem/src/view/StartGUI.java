package view;

import javafx.application.Application;
import javafx.stage.Stage;
import model.MemoryModel;
import model.MemoryModelManager;
import model.MemoryOwner;
import model.SampleData;
import persistence.JsonFileMemoryPersistence;
import persistence.MemoryPersistence;

import java.io.File;

public class StartGUI extends Application
{
    private MemoryModel model;

    @Override public void start(Stage primaryStage)
    {
        String fileName = "/Users/oksanazhurybida/Desktop/SEP1-MemoryJarSystem/MemoryJar - Website/data/memories.json";

        MemoryOwner owner = new SampleData().createSampleData();

        MemoryPersistence persistence = new JsonFileMemoryPersistence(fileName);

        MemoryModel newModel = new MemoryModelManager(owner, persistence);

        if (new File(fileName).exists())
        {
            newModel.load();
        }

        model = newModel;

        ViewHandler viewHandler = new ViewHandler(model);
        viewHandler.start(primaryStage);
    }

    @Override public void stop()
    {
        if (model != null)
        {
            model.save();
        }
    }
}