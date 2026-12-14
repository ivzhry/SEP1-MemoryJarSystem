import model.Photo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhotoTest
{
  @Test void constructor()
  {
    Photo photo = new Photo("holiday.jpg");

    assertEquals("holiday.jpg", photo.getFileName());
  }

  @Test void constructorInvalidFileName()
  {
    assertThrows(IllegalArgumentException.class, () ->
        new Photo(null));

    assertThrows(IllegalArgumentException.class, () ->
        new Photo(""));

    assertThrows(IllegalArgumentException.class, () ->
        new Photo("   "));
  }

  @Test void setFileName()
  {
    Photo photo = new Photo("holiday.jpg");

    photo.setFileName("birthday.jpg");

    assertEquals("birthday.jpg", photo.getFileName());
  }

  @Test void setInvalidFileName()
  {
    Photo photo = new Photo("holiday.jpg");

    assertThrows(IllegalArgumentException.class, () ->
        photo.setFileName(null));

    assertThrows(IllegalArgumentException.class, () ->
        photo.setFileName(""));

    assertThrows(IllegalArgumentException.class, () ->
        photo.setFileName("   "));

    assertEquals("holiday.jpg", photo.getFileName());
  }

  @Test void equalsSameValues()
  {
    Photo photo1 = new Photo("holiday.jpg");
    Photo photo2 = new Photo("holiday.jpg");

    assertTrue(photo1.equals(photo2));
  }

  @Test void equalsDifferentValues()
  {
    Photo photo1 = new Photo("holiday.jpg");
    Photo photo2 = new Photo("birthday.jpg");

    assertFalse(photo1.equals(photo2));
  }

  @Test void equalsNullAndDifferentClass()
  {
    Photo photo = new Photo("holiday.jpg");

    assertFalse(photo.equals(null));
    assertFalse(photo.equals("holiday.jpg"));
  }

  @Test void toStringTest()
  {
    Photo photo = new Photo("holiday.jpg");

    assertEquals("File name: holiday.jpg", photo.toString());
  }
}