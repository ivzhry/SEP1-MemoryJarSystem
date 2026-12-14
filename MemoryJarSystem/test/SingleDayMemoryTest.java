import model.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
class SingleDayMemoryTest
{
  @Test void setDate()
  {
    Category category = new Category("Birthday");
    Date date = new Date(16, 8, 2026);
    SingleDayMemory memory = new SingleDayMemory("My birthday",
        "Birthday party", category, date);
    Date newDate = new Date(20, 8, 2025);
    memory.setDate(newDate);
    assertEquals(newDate, memory.getDate());
  }

  @Test void getDate()
  {
    Category category = new Category("Birthday");
    Date date = new Date(16, 8, 2026);
    SingleDayMemory memory = new SingleDayMemory("My birthday",
        "Birthday party", category, date);
    assertEquals(date, memory.getDate());
    assertNotSame(date, memory.getDate());
  }

  @Test void isOnThisDay()
  {
    Category category = new Category("Birthday");
    Date date = new Date(16, 8, 2024);
    SingleDayMemory memory = new SingleDayMemory("My birthday",
        "Birthday party", category, date);
    assertTrue(memory.isOnThisDay(new Date(16, 8, 2025)));
    assertFalse(memory.isOnThisDay(new Date(15, 8, 2025)));
    assertFalse(memory.isOnThisDay(new Date(16, 8, 2024)));
    assertFalse(memory.isOnThisDay(new Date(16, 8, 2023)));
    assertFalse(memory.isOnThisDay(null));
  }

  @Test void isInYear()
  {
    Category category = new Category("Birthday");
    Date date = new Date(16, 8, 2026);
    SingleDayMemory memory = new SingleDayMemory("My birthday",
        "Birthday party", category, date);
    assertTrue(memory.isInYear(2026));
    assertFalse(memory.isInYear(2024));
  }

  @Test void getFormattedDate()
  {
    Category category = new Category("Birthday");
    Date date = new Date(16, 8, 2026);
    SingleDayMemory memory = new SingleDayMemory("My birthday",
        "Birthday party", category, date);
    assertEquals("Day: 16, Month: 8, Year: 2026", memory.getFormattedDate());
  }

  @Test void testToString()
  {
    Category category = new Category("Birthday");
    Date date = new Date(16, 8, 2026);
    SingleDayMemory memory = new SingleDayMemory("My birthday",
        "Birthday party", category, date);
    String result = memory.toString();
    assertTrue(result.contains("My birthday"));
    assertTrue(result.contains("Birthday party"));
    assertTrue(result.contains("Birthday"));
    assertTrue(result.contains("Day: 16, Month: 8, Year: 2026"));
  }

  @Test void invalidConstructor()
  {
    Category category = new Category("Birthday");
    assertThrows(IllegalArgumentException.class,
        () -> new SingleDayMemory("My birthday", "Birthday party", category,
            null));
  }

  @Test void invalidSetDate()
  {
    Category category = new Category("Birthday");
    Date date = new Date(16, 8, 2026);
    SingleDayMemory memory = new SingleDayMemory("My birthday",
        "Birthday party", category, date);
    assertThrows(IllegalArgumentException.class, () -> memory.setDate(null));
  }

  @Test void secondConstructor()
  {
    Category category = new Category("Birthday");
    Date date = new Date(15, 7, 2025);
    Song song = new Song("Perfect", "Ed Sheeran");
    ArrayList<Photo> photos = new ArrayList<>();
    photos.add(new Photo("birthday.jpg"));
    SingleDayMemory memory = new SingleDayMemory("My birthday",
        "Birthday party", category, song, photos, date);
    assertEquals(date, memory.getDate());
    assertEquals(song, memory.getSong());
    assertEquals(1, memory.getPhotos().size());
  }
}