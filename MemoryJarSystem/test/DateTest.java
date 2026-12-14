import model.Date;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class DateTest
{
  @Test void setDate()
  {
    Date date = new Date(10, 5, 2024);
    date.setDate(15, 7, 2025);
    assertEquals(15, date.getDay());
    assertEquals(7, date.getMonth());
    assertEquals(2025, date.getYear());
  }
  @Test void getDay()
  {
    Date date = new Date(15, 7, 2025);
    assertEquals(15, date.getDay());
  }
  @Test void getMonth()
  {
    Date date = new Date(15, 7, 2025);
    assertEquals(7, date.getMonth());
  }
  @Test void getYear()
  {
    Date date = new Date(15, 7, 2025);
    assertEquals(2025, date.getYear());
  }
  @Test void isBefore()
  {
    Date date1 = new Date(15, 7, 2024);
    Date date2 = new Date(15, 7, 2025);
    assertTrue(date1.isBefore(date2));
    assertFalse(date2.isBefore(date1));
    Date date3 = new Date(15, 8, 2025);
    Date date4 = new Date(20, 7, 2025);
    assertTrue(date2.isBefore(date3));
    assertTrue(date2.isBefore(date4));
    assertFalse(date2.isBefore(date2));
  }
  @Test void isSameDayAndMonth()
  {
    Date date1 = new Date(15, 7, 2024);
    Date date2 = new Date(15, 7, 2025);
    Date date3 = new Date(20, 8, 2025);
    assertTrue(date1.isSameDayAndMonth(date2));
    assertFalse(date1.isSameDayAndMonth(date3));
  }
  @Test void isValidDate()
  {
    Date date = new Date(15, 7, 2025);
    assertTrue(date.isValidDate(15, 7, 2025));
    assertFalse(date.isValidDate(31, 2, 2025));
    assertTrue(date.isValidDate(29, 2, 2024));
    assertFalse(date.isValidDate(29, 2, 2025));
  }
  @Test void copy()
  {
    Date date1 = new Date(15, 7, 2025);
    Date date2 = date1.copy();
    assertEquals(date1, date2);
    assertNotSame(date1, date2);
  }
  @Test void testToString()
  {
    Date date = new Date(15, 7, 2025);
    assertEquals("Day: 15, Month: 7, Year: 2025",
        date.toString());
  }
  @Test void testEquals()
  {
    Date date1 = new Date(15, 7, 2025);
    Date date2 = new Date(15, 7, 2025);
    Date date3 = new Date(20, 8, 2025);
    assertTrue(date1.equals(date2));
    assertFalse(date1.equals(date3));
  }
  @Test void invalidConstructor() {
    assertThrows(IllegalArgumentException.class, () -> new Date(31, 2, 2025));
  }
  @Test void invalidSetDate() {
    Date date = new Date(15, 7, 2025);
    assertThrows(IllegalArgumentException.class, () -> date.setDate(32, 7, 2025));
  }
}
