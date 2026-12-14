import model.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class MemoryTest
{
  @Test void testConstructor()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer holiday", "First holiday in Italy", category, startDate, endDate);

    assertEquals("Summer holiday", memory.getTitle());
    assertEquals("First holiday in Italy", memory.getDescription());
    assertEquals(category, memory.getCategory());

    assertNull(memory.getNotesAboutPeople());
    assertNull(memory.getLocation());
    assertNull(memory.getMood());
    assertNull(memory.getSong());
    assertFalse(memory.getIsFavorite());
    assertTrue(memory.getPhotos().isEmpty());
  }
  @Test void constructorInvalidTitle()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    assertThrows(IllegalArgumentException.class, ()-> new PeriodMemory(null, "Holiday in Italy", category, startDate, endDate));
    assertThrows(IllegalArgumentException.class, ()-> new PeriodMemory("","Holiday in Italy", category, startDate, endDate));
  }
  @Test void constructorInvalidDescription()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    assertThrows(IllegalArgumentException.class, ()-> new PeriodMemory("Summer holiday", null, category, startDate,  endDate));
    assertThrows(IllegalArgumentException.class, ()-> new PeriodMemory("Summer Holiday", "", category, startDate, endDate));
  }
  @Test void constructorInvalidCategory()
  {
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    assertThrows(IllegalArgumentException.class, ()-> new PeriodMemory("Summer Holiday", "Trip to Italy", null, startDate, endDate));
  }
  @Test void secondConstructor()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Song song = new Song("Ordinary Love", "Sade");

    ArrayList<Photo> photos = new ArrayList<>();
    photos.add(new Photo("holiday1.jpg"));
    photos.add(new Photo("holiday2.jpg"));

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, song, photos,
        startDate, endDate);

    assertEquals("Summer Holiday", memory.getTitle());
    assertEquals("Holiday in Italy", memory.getDescription());
    assertEquals(category, memory.getCategory());
    assertEquals(song, memory.getSong());
    assertEquals(photos, memory.getPhotos());

    assertNull(memory.getNotesAboutPeople());
    assertNull(memory.getLocation());
    assertNull(memory.getMood());
    assertFalse(memory.getIsFavorite());
  }
  @Test void secondConstructorNullPhotos()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Song song = new Song("Ordinary Love", "Sade");

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, song, null,
        startDate, endDate);

    assertFalse(memory.getPhotos() == null);
    assertTrue(memory.getPhotos().isEmpty());
    assertEquals(song, memory.getSong());
  }
  void setTitle()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    memory.setTitle("Holiday with friends");

    assertEquals("Holiday with friends", memory.getTitle());
  }
  @Test void setInvalidTitle()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    assertThrows(IllegalArgumentException.class, () ->
        memory.setTitle(null));

    assertThrows(IllegalArgumentException.class, () ->
        memory.setTitle(""));

    assertThrows(IllegalArgumentException.class, () ->
        memory.setTitle("   "));

    assertEquals("Summer Holiday", memory.getTitle());
  }
  @Test void setDescription()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    memory.setDescription("Visited Rome with friends");

    assertEquals("Visited Rome with friends",
        memory.getDescription());
  }
  @Test void setInvalidDescription()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    assertThrows(IllegalArgumentException.class, () ->
        memory.setDescription(null));

    assertThrows(IllegalArgumentException.class, () ->
        memory.setDescription(""));

    assertThrows(IllegalArgumentException.class, () ->
        memory.setDescription("   "));

    assertEquals("Holiday in Italy", memory.getDescription());
  }
  @Test void setCategory()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Category newCategory = new Category("Events");

    memory.setCategory(newCategory);

    assertEquals(newCategory, memory.getCategory());
  }
  @Test void setInvalidCategory()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    assertThrows(IllegalArgumentException.class, () -> memory.setCategory(null));

    assertEquals(category, memory.getCategory());
  }
  @Test void setNotesAboutPeople()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    memory.setNotesAboutPeople("Went with my friends");

    assertEquals("Went with my friends", memory.getNotesAboutPeople());
  }
  @Test void setLocation()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    memory.setLocation("Rome, Italy");

    assertEquals("Rome, Italy", memory.getLocation());
  }
  @Test void setMood()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    memory.setMood("Happy");

    assertEquals("Happy", memory.getMood());
  }
  @Test void setIsFavorite()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    memory.setIsFavorite(true);
    assertTrue(memory.getIsFavorite());

    memory.setIsFavorite(false);
    assertFalse(memory.getIsFavorite());
  }
  @Test void setSong()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Song song = new Song("Perfect", "Ed Sheeran");

    memory.setSong(song);

    assertEquals(song, memory.getSong());
  }
  @Test void addPhoto()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Photo photo = new Photo("holiday.jpg");

    memory.addPhoto(photo);

    assertEquals(1, memory.getPhotos().size());
    assertTrue(memory.getPhotos().contains(photo));
  }
  @Test void removePhoto()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Photo photo1 = new Photo("holiday1.jpg");
    Photo photo2 = new Photo("holiday2.jpg");

    memory.addPhoto(photo1);
    memory.addPhoto(photo2);

    memory.removePhoto(photo1);

    assertEquals(1, memory.getPhotos().size());
    assertFalse(memory.getPhotos().contains(photo1));
    assertTrue(memory.getPhotos().contains(photo2));
  }
  @Test void removeSong()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Song song = new Song("Perfect", "Ed Sheeran");

    memory.setSong(song);
    memory.removeSong();

    assertEquals(null, memory.getSong());
  }
  @Test void getPhotos()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Photo photo = new Photo("holiday1.jpg");

    memory.addPhoto(photo);

    ArrayList<Photo> photos = memory.getPhotos();

    photos.add(new Photo("holiday2.jpg"));

    assertEquals(2, photos.size());
    assertEquals(1, memory.getPhotos().size());
  }
  @Test void equalsSameValues()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory1 = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Memory memory2 = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    assertTrue(memory1.equals(memory2));
  }
  @Test void toStringWithoutOptionalValues()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    String result = memory.toString();

    assertTrue(result.contains("Summer Holiday"));
    assertTrue(result.contains("Holiday in Italy"));
    assertTrue(result.contains("Vacation"));
    assertTrue(result.contains("Favorite: false"));

    assertFalse(result.contains("Location:"));
    assertFalse(result.contains("Mood:"));
    assertFalse(result.contains("Song:"));
    assertFalse(result.contains("Photos:"));
  }
  @Test void toStringWithOptionalValues()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Memory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    memory.setNotesAboutPeople("Went with friends");
    memory.setLocation("Rome");
    memory.setMood("Happy");
    memory.setIsFavorite(true);
    memory.setSong(new Song("Be", "Hozier"));
    memory.addPhoto(new Photo("holiday.jpg"));

    String result = memory.toString();

    assertTrue(result.contains("Summer Holiday"));
    assertTrue(result.contains("Holiday in Italy"));
    assertTrue(result.contains("Vacation"));
    assertTrue(result.contains("Went with friends"));
    assertTrue(result.contains("Rome"));
    assertTrue(result.contains("Happy"));
    assertTrue(result.contains("Favorite: true"));
    assertTrue(result.contains("Be"));
    assertTrue(result.contains("Hozier"));
    assertTrue(result.contains("holiday.jpg"));
  }
}