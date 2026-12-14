import model.*;
import persistence.JsonFileMemoryPersistence;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MemoryModelManagerTest
{
  private MemoryModel createModel()
  {
    SampleData sampleData = new SampleData();
    MemoryOwner owner = sampleData.createSampleData();

    return new MemoryModelManager(owner,
        new JsonFileMemoryPersistence("modelTest.json"));
  }

  @Test public void testGetMemories()
  {
    MemoryModel model = createModel();

    assertEquals(6, model.getMemories().size());
  }

  @Test public void testGetMemoryOwner()
  {
    MemoryModel model = createModel();

    assertEquals("Anna", model.getMemoryOwner().getName());
  }

  @Test public void testAddMemory()
  {
    MemoryModel model = createModel();

    SingleDayMemory memory = new SingleDayMemory(
        "New memory", "A new experience",
        new Category("Events"), new Date(10, 6, 2025));

    model.addMemory(memory);

    assertEquals(7, model.getMemories().size());
    assertTrue(model.getMemories().contains(memory));
  }

  @Test public void testRemoveMemory()
  {
    MemoryModel model = createModel();

    Memory memory = model.getMemories().get(0);

    model.removeMemory(memory);

    assertEquals(5, model.getMemories().size());
    assertFalse(model.getMemories().contains(memory));
  }

  @Test public void testRemoveAssociatedSingleDayMemory()
  {
    MemoryModel model = createModel();

    PeriodMemory period =
        (PeriodMemory) model.getMemories().get(1);

    SingleDayMemory single =
        (SingleDayMemory) model.getMemories().get(2);

    model.removeMemory(single);

    assertEquals(5, model.getMemories().size());
    assertEquals(0, period.getSingleDayMemories().size());
    assertFalse(model.getMemories().contains(single));
    assertTrue(model.getMemories().contains(period));
  }

  @Test public void testRemovePeriodMemory()
  {
    MemoryModel model = createModel();

    PeriodMemory period = (PeriodMemory) model.getMemories().get(1);

    SingleDayMemory single = (SingleDayMemory) model.getMemories().get(2);

    model.removeMemory(period);

    assertEquals(5, model.getMemories().size());
    assertFalse(model.getMemories().contains(period));
    assertTrue(model.getMemories().contains(single));
  }

  @Test public void testSearchByTitle()
  {
    MemoryModel model = createModel();

    assertEquals(2, model.searchByTitle("Summer").size());
  }

  @Test public void testSearchByTitleCaseInsensitive()
  {
    MemoryModel model = createModel();

    assertEquals(2, model.searchByTitle("summer").size());
  }

  @Test public void testSearchByTitleNoResults()
  {
    MemoryModel model = createModel();

    assertEquals(0, model.searchByTitle("abc").size());
  }

  @Test public void testGetMemoriesByCategory()
  {
    MemoryModel model = createModel();

    assertEquals(2, model.getMemoriesByCategory(
        new Category("Vacation")).size());

    assertEquals(1, model.getMemoriesByCategory(
        new Category("Birthday")).size());
  }

  @Test public void testGetCategories()
  {
    MemoryModel model = createModel();

    assertEquals(5, model.getCategories().size());

    assertTrue(model.getCategories().contains(
        new Category("Vacation")));

    assertTrue(model.getCategories().contains(
        new Category("Events")));

    assertTrue(model.getCategories().contains(
        new Category("Birthday")));

    assertTrue(model.getCategories().contains(
        new Category("Family/Friends")));

    assertTrue(model.getCategories().contains(
        new Category("Meaningful Moments")));
  }

  @Test public void testGetCategoryName()
  {
    MemoryModel model = createModel();

    Memory memory = model.getMemories().get(0);

    assertEquals("Birthday", model.getCategoryName(memory));
  }

  @Test public void testGetMemoryDetails()
  {
    MemoryModel model = createModel();

    Memory memory = model.getMemories().get(0);

    String details = model.getMemoryDetails(memory);

    assertTrue(details.contains("Title: Birthday party"));

    assertTrue(details.contains(
        "Description: Celebrating my birthday with friends"));

    assertTrue(details.contains(
        "Date: " + memory.getFormattedDate()));

    assertTrue(details.contains("Category: Birthday"));
  }

  @Test public void testGetAdditionalDetails()
  {
    MemoryModel model = createModel();

    Memory memory = model.getMemories().get(0);

    String details = model.getAdditionalDetails(memory);

    assertTrue(details.contains("Location: Horsens"));
    assertTrue(details.contains("Mood: Happy"));
    assertTrue(details.contains("Favorite: Yes"));
  }

  @Test public void testGetAdditionalDetailsWithSong()
  {
    MemoryModel model = createModel();

    Memory memory = model.getMemories().get(1);

    String details = model.getAdditionalDetails(memory);

    assertTrue(details.contains("Location: Italy"));
    assertTrue(details.contains("Song: Yellow - Coldplay"));
  }

  @Test public void testGetAdditionalDetailsWithPhotoAndNotes()
  {
    MemoryModel model = createModel();

    Memory memory = model.getMemories().get(0);

    memory.addPhoto(new Photo("birthday.jpg"));
    memory.setNotesAboutPeople("My friends");

    String details = model.getAdditionalDetails(memory);

    assertTrue(details.contains("Photos:"));
    assertTrue(details.contains("birthday.jpg"));
    assertTrue(details.contains(
        "Notes about people: My friends"));
  }

  @Test public void testGetAdditionalDetailsWithoutOptionalFields()
  {
    MemoryModel model = createModel();

    Memory memory = new SingleDayMemory(
        "Test memory", "Test description",
        new Category("Events"), new Date(1, 1, 2025));

    String details = model.getAdditionalDetails(memory);

    assertFalse(details.contains("Location:"));
    assertFalse(details.contains("Mood:"));
    assertFalse(details.contains("Song:"));
    assertFalse(details.contains("Photos:"));
    assertFalse(details.contains("Notes about people:"));

    assertTrue(details.contains("Favorite: No"));
  }

  @Test public void testSetFavorite()
  {
    MemoryModel model = createModel();

    Memory memory = model.getMemories().get(0);

    model.setFavorite(memory, false);

    assertFalse(memory.getIsFavorite());

    model.setFavorite(memory, true);

    assertTrue(memory.getIsFavorite());
  }

  @Test public void testAssociateMemory()
  {
    MemoryModel model = createModel();

    PeriodMemory period =
        (PeriodMemory) model.getMemories().get(1);

    SingleDayMemory single = new SingleDayMemory(
        "Boat trip", "A trip during summer vacation",
        new Category("Vacation"), new Date(4, 7, 2025));

    model.addMemory(single);

    model.associateMemory(single, period);

    assertEquals(2, period.getSingleDayMemories().size());
    assertTrue(period.getSingleDayMemories().contains(single));
    assertTrue(model.getMemories().contains(single));
  }

  @Test public void testDissociateMemory()
  {
    MemoryModel model = createModel();

    PeriodMemory period =
        (PeriodMemory) model.getMemories().get(1);

    SingleDayMemory single =
        (SingleDayMemory) model.getMemories().get(2);

    model.dissociateMemory(single, period);

    assertEquals(0, period.getSingleDayMemories().size());
    assertTrue(model.getMemories().contains(single));
    assertTrue(model.getMemories().contains(period));
    assertEquals(6, model.getMemories().size());
  }

  @Test public void testUpdateMemory()
  {
    MemoryModel model = createModel();

    Memory memory = model.getMemories().get(0);

    memory.setTitle("Updated birthday");
    memory.setDescription("Updated description");

    model.updateMemory(memory);

    assertEquals("Updated birthday",
        model.getMemories().get(0).getTitle());

    assertEquals("Updated description",
        model.getMemories().get(0).getDescription());

    assertEquals(6, model.getMemories().size());

    model.load();

    assertEquals("Updated birthday",
        model.getMemories().get(0).getTitle());

    assertEquals("Updated description",
        model.getMemories().get(0).getDescription());
  }

  @Test public void testGetRandomMemory()
  {
    MemoryModel model = createModel();

    Memory memory = model.getRandomMemory();

    assertTrue(model.getMemories().contains(memory));
  }

  @Test public void testGetRandomMemoryEmptyList()
  {
    MemoryOwner owner =
        new MemoryOwner("Anna", "anna@gmail.com", 'F', 2005);

    MemoryModel model = new MemoryModelManager(owner,
        new JsonFileMemoryPersistence("emptyModelTest.json"));

    assertTrue(model.getRandomMemory() == null);
  }

  @Test public void testGetOnThisDayMemories()
  {
    MemoryModel model = createModel();

    Date date = new Date(15, 5, 2026);

    assertEquals(1, model.getOnThisDayMemories(date).size());

    assertEquals("Birthday party",
        model.getOnThisDayMemories(date).get(0).getTitle());
  }

  @Test public void testGetOnThisDayMemoriesNoResults()
  {
    MemoryModel model = createModel();

    Date date = new Date(10, 2, 2026);

    assertEquals(0, model.getOnThisDayMemories(date).size());
  }

  @Test public void testGetTotalMemoryCount()
  {
    MemoryModel model = createModel();

    assertEquals(6, model.getTotalMemoryCount());
  }

  @Test public void testGetMemoryCountByCategory()
  {
    MemoryModel model = createModel();

    assertEquals(2, model.getMemoryCountByCategory(
        new Category("Vacation")));

    assertEquals(1, model.getMemoryCountByCategory(
        new Category("Birthday")));
  }

  @Test public void testGetMemoryCountByYear()
  {
    MemoryModel model = createModel();

    assertEquals(6, model.getMemoryCountByYear(2025));
    assertEquals(0, model.getMemoryCountByYear(2024));
  }

  @Test public void testSaveAndLoad()
  {
    MemoryModel model = createModel();

    model.save();

    MemoryOwner owner =
        new MemoryOwner("Test", "test@gmail.com", 'F', 2005);

    MemoryModel loadedModel = new MemoryModelManager(owner,
        new JsonFileMemoryPersistence("modelTest.json"));

    loadedModel.load();

    assertEquals(6, loadedModel.getMemories().size());

    assertEquals("Anna",
        loadedModel.getMemoryOwner().getName());

    assertEquals("Birthday party",
        loadedModel.getMemories().get(0).getTitle());

    assertEquals("Summer vacation",
        loadedModel.getMemories().get(1).getTitle());

    assertTrue(loadedModel.getMemories().get(0) instanceof SingleDayMemory);

    assertTrue(loadedModel.getMemories().get(1) instanceof PeriodMemory);
  }
}
