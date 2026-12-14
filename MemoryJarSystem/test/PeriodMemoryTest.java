import model.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class PeriodMemoryTest
{
  @Test void constructor()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    assertEquals(startDate, memory.getStartDate());
    assertEquals(endDate, memory.getEndDate());
    assertTrue(memory.getSingleDayMemories().isEmpty());
  }
  @Test
  void constructorSameDates()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(10, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    assertEquals(startDate, memory.getStartDate());
    assertEquals(endDate, memory.getEndDate());
  }
  @Test void constructorNullDates()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    assertThrows(IllegalArgumentException.class, () ->
        new PeriodMemory("Summer Holiday", "Holiday in Italy",
            category, null, endDate));

    assertThrows(IllegalArgumentException.class, () ->
        new PeriodMemory("Summer Holiday", "Holiday in Italy",
            category, startDate, null));
  }
  @Test void constructorInvalidPeriod()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(9, 7, 2025);

    assertThrows(IllegalArgumentException.class, () ->
        new PeriodMemory("Summer Holiday", "Holiday in Italy",
            category, startDate, endDate));
  }
  @Test void secondConstructor()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    Song song = new Song("Love Game", "Lady Gaga");

    ArrayList<Photo> photos = new ArrayList<>();
    photos.add(new Photo("holiday.jpg"));

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, song, photos,
        startDate, endDate);

    assertEquals(startDate, memory.getStartDate());
    assertEquals(endDate, memory.getEndDate());
    assertTrue(memory.getSingleDayMemories().isEmpty());
  }
  @Test void secondConstructorInvalidDates()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);
    Date invalidEndDate = new Date(9, 7, 2025);

    Song song = new Song("Perfect", "Ed Sheeran");

    ArrayList<Photo> photos = new ArrayList<>();

    assertThrows(IllegalArgumentException.class, () ->
        new PeriodMemory("Summer Holiday", "Holiday in Italy",
            category, song, photos, null, endDate));

    assertThrows(IllegalArgumentException.class, () ->
        new PeriodMemory("Summer Holiday", "Holiday in Italy",
            category, song, photos, startDate, null));

    assertThrows(IllegalArgumentException.class, () ->
        new PeriodMemory("Summer Holiday", "Holiday in Italy",
            category, song, photos, startDate, invalidEndDate));
  }
  @Test void setPeriod()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Date newStartDate = new Date(12, 8, 2025);
    Date newEndDate = new Date(25, 8, 2025);

    memory.setPeriod(newStartDate, newEndDate);

    assertEquals(newStartDate, memory.getStartDate());
    assertEquals(newEndDate, memory.getEndDate());
  }
  @Test void setPeriodSameDates()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Date newDate = new Date(15, 8, 2025);

    memory.setPeriod(newDate, newDate);

    assertEquals(newDate, memory.getStartDate());
    assertEquals(newDate, memory.getEndDate());
  }
  @Test void setInvalidPeriod()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Date invalidEndDate = new Date(9, 7, 2025);

    assertThrows(IllegalArgumentException.class, () ->
        memory.setPeriod(null, endDate));

    assertThrows(IllegalArgumentException.class, () ->
        memory.setPeriod(startDate, null));

    assertThrows(IllegalArgumentException.class, () ->
        memory.setPeriod(startDate, invalidEndDate));

    assertEquals(startDate, memory.getStartDate());
    assertEquals(endDate, memory.getEndDate());
  }
  @Test void constructorCopiesDates()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    startDate.setDate(5, 7, 2025);
    endDate.setDate(25, 7, 2025);

    assertEquals(new Date(10, 7, 2025), memory.getStartDate());
    assertEquals(new Date(20, 7, 2025), memory.getEndDate());
  }
  @Test void gettersCopyDates()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Date returnedStartDate = memory.getStartDate();
    Date returnedEndDate = memory.getEndDate();

    returnedStartDate.setDate(5, 7, 2025);
    returnedEndDate.setDate(25, 7, 2025);

    assertEquals(new Date(10, 7, 2025), memory.getStartDate());
    assertEquals(new Date(20, 7, 2025), memory.getEndDate());
  }
  @Test void setPeriodCopiesDates()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    Date newStartDate = new Date(12, 8, 2025);
    Date newEndDate = new Date(25, 8, 2025);

    memory.setPeriod(newStartDate, newEndDate);

    newStartDate.setDate(1, 8, 2025);
    newEndDate.setDate(30, 8, 2025);

    assertEquals(new Date(12, 8, 2025), memory.getStartDate());
    assertEquals(new Date(25, 8, 2025), memory.getEndDate());
  }
  @Test void addSingleDayMemory()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    SingleDayMemory singleDayMemory = new SingleDayMemory(
        "Visit Rome", "Visited the Colosseum",
        category, new Date(12, 7, 2025));

    memory.addSingleDayMemory(singleDayMemory);

    assertEquals(1, memory.getSingleDayMemories().size());
    assertTrue(memory.getSingleDayMemories().contains(singleDayMemory));
  }
  @Test void removeSingleDayMemory()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    SingleDayMemory memory1 = new SingleDayMemory(
        "Visit Rome", "Visited the Colosseum",
        category, new Date(12, 7, 2025));

    SingleDayMemory memory2 = new SingleDayMemory(
        "Visit Venice", "Went on a gondola ride",
        category, new Date(15, 7, 2025));

    memory.addSingleDayMemory(memory1);
    memory.addSingleDayMemory(memory2);

    memory.removeSingleDayMemory(memory1);

    assertEquals(1, memory.getSingleDayMemories().size());
    assertFalse(memory.getSingleDayMemories().contains(memory1));
    assertTrue(memory.getSingleDayMemories().contains(memory2));
  }
  @Test void isOnThisDayTrue()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    assertTrue(memory.isOnThisDay(new Date(10, 7, 2026)));
    assertTrue(memory.isOnThisDay(new Date(10, 7, 2030)));
  }
  @Test void isOnThisDayFalse()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    assertFalse(memory.isOnThisDay(new Date(11, 7, 2026)));
    assertFalse(memory.isOnThisDay(new Date(10, 8, 2026)));
    assertFalse(memory.isOnThisDay(new Date(10, 7, 2025)));
    assertFalse(memory.isOnThisDay(new Date(10, 7, 2024)));
    assertFalse(memory.isOnThisDay(new Date(20, 7, 2026)));
    assertFalse(memory.isOnThisDay(null));
  }
  @Test void isInYear()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(28, 12, 2025);
    Date endDate = new Date(5, 1, 2026);

    PeriodMemory memory = new PeriodMemory("Winter Holiday",
        "New Year holiday", category, startDate, endDate);

    assertTrue(memory.isInYear(2025));
    assertFalse(memory.isInYear(2026));
    assertFalse(memory.isInYear(2024));
  }
  @Test void getFormattedDate()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    String expected = startDate.toString() + " - "
        + endDate.toString();

    assertEquals(expected, memory.getFormattedDate());
  }
  @Test void toStringWithoutAssociatedMemories()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    String result = memory.toString();

    assertTrue(result.contains("Summer Holiday"));
    assertTrue(result.contains("Holiday in Italy"));
    assertTrue(result.contains("Vacation"));

    assertFalse(result.contains("Associated memories:"));
  }
  @Test void toStringWithAssociatedMemories()
  {
    Category category = new Category("Vacation");
    Date startDate = new Date(10, 7, 2025);
    Date endDate = new Date(20, 7, 2025);

    PeriodMemory memory = new PeriodMemory("Summer Holiday",
        "Holiday in Italy", category, startDate, endDate);

    SingleDayMemory memory1 = new SingleDayMemory(
        "Visit Rome", "Visited the Colosseum",
        category, new Date(12, 7, 2025));

    SingleDayMemory memory2 = new SingleDayMemory(
        "Visit Venice", "Went on a gondola ride",
        category, new Date(15, 7, 2025));

    memory.addSingleDayMemory(memory1);
    memory.addSingleDayMemory(memory2);

    String result = memory.toString();

    assertTrue(result.contains("Summer Holiday"));
    assertTrue(result.contains("Associated memories:"));

    assertTrue(result.contains(memory1.getTitle()));
    assertTrue(result.contains(memory1.getFormattedDate()));

    assertTrue(result.contains(memory2.getTitle()));
    assertTrue(result.contains(memory2.getFormattedDate()));
  }
}