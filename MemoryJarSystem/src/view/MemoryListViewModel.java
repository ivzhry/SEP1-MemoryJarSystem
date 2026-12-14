package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Category;
import model.Memory;
import model.MemoryModel;

import java.util.ArrayList;

public class MemoryListViewModel
{
    private final MemoryModel model;
    private final ObservableList<MemoryViewModel> items;

    public MemoryListViewModel(MemoryModel model)
    {
        if (model == null)
        {
            throw new IllegalArgumentException("Model cannot be null");
        }

        this.model = model;
        this.items = FXCollections.observableArrayList();
        refresh();
    }

    public void refresh()
    {
        showMemories(model.getMemories());
    }

    public void searchByTitle(String title)
    {
        showMemories(model.searchByTitle(title));
    }

    public void filterByCategory(Category category)
    {
        showMemories(model.getMemoriesByCategory(category));
    }

    public ObservableList<MemoryViewModel> getItems()
    {
        return items;
    }

    private void showMemories(ArrayList<Memory> memories)
    {
        items.clear();

        for (Memory memory : memories)
        {
            items.add(new MemoryViewModel(memory));
        }
    }
}