package persistence;

import model.*;
import persistence.JsonFileMemoryPersistence;
import persistence.MemoryPersistence;
import parser.ParserException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JsonFileMemoryPersistenceTest
{
  @Test void testSaveAndLoadEmptyMemoryOwner()
  {
    MemoryOwner owner = new MemoryOwner(
        "Anna", "anna@gmail.com", 'F', 2005);

    MemoryPersistence persistence =
        new JsonFileMemoryPersistence("testMemories.json");

    assertDoesNotThrow(() -> persistence.save(owner));

    MemoryOwner loaded =
        assertDoesNotThrow(() -> persistence.load());

    assertEquals(owner.getName(), loaded.getName());
    assertEquals(owner.getEmail(), loaded.getEmail());
    assertEquals(owner.getGender(), loaded.getGender());
    assertEquals(owner.getBirthYear(), loaded.getBirthYear());
    assertEquals(0, loaded.getMemories().size());
  }
  @Test void testSaveAndLoadBothMemoryTypes()
  {
    MemoryOwner owner = new MemoryOwner(
        "Anna", "anna@gmail.com", 'F', 2005);

    SingleDayMemory singleDayMemory = new SingleDayMemory(
        "Birthday", "Birthday celebration",
        new Category("Birthday"),
        new Date(15, 5, 2025));

    PeriodMemory periodMemory = new PeriodMemory(
        "Summer vacation", "Vacation with family",
        new Category("Vacation"),
        new Date(1, 7, 2025),
        new Date(7, 7, 2025));

    owner.addMemory(singleDayMemory);
    owner.addMemory(periodMemory);

    MemoryPersistence persistence =
        new JsonFileMemoryPersistence("testBothMemories.json");

    assertDoesNotThrow(() -> persistence.save(owner));

    MemoryOwner loaded = assertDoesNotThrow(() -> persistence.load());

    assertEquals(2, loaded.getMemories().size());

    assertTrue(loaded.getMemories().get(0) instanceof SingleDayMemory);

    assertTrue(loaded.getMemories().get(1) instanceof PeriodMemory);

    assertEquals(singleDayMemory.getTitle(),
        loaded.getMemories().get(0).getTitle());

    assertEquals(periodMemory.getTitle(),
        loaded.getMemories().get(1).getTitle());

    assertEquals(singleDayMemory.getFormattedDate(),
        loaded.getMemories().get(0).getFormattedDate());

    assertEquals(periodMemory.getFormattedDate(),
        loaded.getMemories().get(1).getFormattedDate());
  }
  @Test void testSaveAndLoadPhotos()
  {
    MemoryOwner owner = new MemoryOwner(
        "Anna", "anna@gmail.com", 'F', 2005);

    SingleDayMemory memory = new SingleDayMemory(
        "Birthday", "Birthday celebration",
        new Category("Birthday"),
        new Date(15, 5, 2025));

    memory.addPhoto(new Photo("birthday.jpg"));
    memory.addPhoto(new Photo("cake.jpg"));

    owner.addMemory(memory);

    MemoryPersistence persistence =
        new JsonFileMemoryPersistence("testPhotos.json");

    assertDoesNotThrow(() -> persistence.save(owner));

    MemoryOwner loaded = assertDoesNotThrow(() -> persistence.load());

    assertEquals(1, loaded.getMemories().size());

    Memory loadedMemory = loaded.getMemories().get(0);

    assertEquals(2, loadedMemory.getPhotos().size());

    assertEquals("birthday.jpg",
        loadedMemory.getPhotos().get(0).getFileName());

    assertEquals("cake.jpg",
        loadedMemory.getPhotos().get(1).getFileName());
  }
  @Test void testSaveAndLoadSong()
  {
    MemoryOwner owner = new MemoryOwner(
        "Anna", "anna@gmail.com", 'F', 2005);

    SingleDayMemory memory = new SingleDayMemory(
        "Concert", "Concert with friends",
        new Category("Events"),
        new Date(20, 6, 2025));

    memory.setSong(new Song("Yellow", "Coldplay"));

    owner.addMemory(memory);

    MemoryPersistence persistence = new JsonFileMemoryPersistence("testSong.json");

    assertDoesNotThrow(() -> persistence.save(owner));

    MemoryOwner loaded = assertDoesNotThrow(() -> persistence.load());

    assertEquals(1, loaded.getMemories().size());

    Memory loadedMemory = loaded.getMemories().get(0);

    assertEquals("Yellow",
        loadedMemory.getSong().getTitle());

    assertEquals("Coldplay",
        loadedMemory.getSong().getArtist());
  }
  @Test void testSaveAndLoadAssociatedMemories()
  {
    MemoryOwner owner = new MemoryOwner(
        "Anna", "anna@gmail.com", 'F', 2005);

    PeriodMemory periodMemory = new PeriodMemory(
        "Summer vacation", "Vacation with family",
        new Category("Vacation"),
        new Date(1, 7, 2025),
        new Date(7, 7, 2025));

    SingleDayMemory singleDayMemory = new SingleDayMemory(
        "Beach day", "Swimming at the beach",
        new Category("Vacation"),
        new Date(3, 7, 2025));

    periodMemory.addSingleDayMemory(singleDayMemory);

    owner.addMemory(periodMemory);
    owner.addMemory(singleDayMemory);

    MemoryPersistence persistence =
        new JsonFileMemoryPersistence("testAssociatedMemories.json");

    assertDoesNotThrow(() -> persistence.save(owner));

    MemoryOwner loaded = assertDoesNotThrow(() -> persistence.load());

    assertEquals(2, loaded.getMemories().size());

    assertTrue(loaded.getMemories().get(0) instanceof PeriodMemory);

    PeriodMemory loadedPeriod =
        (PeriodMemory) loaded.getMemories().get(0);

    assertEquals(1, loadedPeriod.getSingleDayMemories().size());

    assertEquals("Beach day",
        loadedPeriod.getSingleDayMemories().get(0).getTitle());

    assertEquals(new Date(3, 7, 2025),
        loadedPeriod.getSingleDayMemories().get(0).getDate());
  }
  @Test void testSaveAndLoadMemoryDetails()
  {
    MemoryOwner owner = new MemoryOwner(
        "Anna", "anna@gmail.com", 'F', 2005);

    SingleDayMemory memory = new SingleDayMemory(
        "Birthday", "Birthday celebration",
        new Category("Birthday"),
        new Date(15, 5, 2025));

    memory.setLocation("Horsens");
    memory.setMood("Happy");
    memory.setNotesAboutPeople("Family and friends");
    memory.setIsFavorite(true);

    owner.addMemory(memory);

    MemoryPersistence persistence =
        new JsonFileMemoryPersistence("testMemoryDetails.json");

    assertDoesNotThrow(() -> persistence.save(owner));

    MemoryOwner loaded = assertDoesNotThrow(() -> persistence.load());

    assertEquals(1, loaded.getMemories().size());

    Memory loadedMemory = loaded.getMemories().get(0);

    assertEquals("Birthday", loadedMemory.getTitle());
    assertEquals("Birthday celebration", loadedMemory.getDescription());
    assertEquals("Birthday", loadedMemory.getCategory().getName());
    assertEquals("Horsens", loadedMemory.getLocation());
    assertEquals("Happy", loadedMemory.getMood());
    assertEquals("Family and friends", loadedMemory.getNotesAboutPeople());
    assertTrue(loadedMemory.getIsFavorite());
  }
  @Test void testLoadMissingFile()
  {
    MemoryPersistence persistence =
        new JsonFileMemoryPersistence("missingFile.json");

    assertThrows(ParserException.class, () -> persistence.load());
  }
  @Test void testLoadCorruptedFile()
  {
    MemoryPersistence persistence =
        new JsonFileMemoryPersistence("corruptedFile.json");

    assertThrows(ParserException.class,
        () -> persistence.load());
  }
  @Test void testAssociatedMemoryReference()
  {
    MemoryOwner owner = new MemoryOwner(
        "Anna", "anna@gmail.com", 'F', 2005);

    PeriodMemory periodMemory = new PeriodMemory(
        "Summer vacation", "Vacation with family",
        new Category("Vacation"),
        new Date(1, 7, 2025),
        new Date(7, 7, 2025));

    SingleDayMemory singleDayMemory = new SingleDayMemory(
        "Beach day", "Swimming at the beach",
        new Category("Vacation"),
        new Date(3, 7, 2025));

    periodMemory.addSingleDayMemory(singleDayMemory);

    owner.addMemory(periodMemory);
    owner.addMemory(singleDayMemory);

    MemoryPersistence persistence =
        new JsonFileMemoryPersistence("testReferences.json");

    assertDoesNotThrow(() -> persistence.save(owner));

    MemoryOwner loaded = assertDoesNotThrow(() -> persistence.load());

    PeriodMemory loadedPeriod =
        (PeriodMemory) loaded.getMemories().get(0);

    Memory loadedSingleDay = loaded.getMemories().get(1);

    assertTrue(loadedPeriod.getSingleDayMemories().get(0)
        == loadedSingleDay);
  }
}