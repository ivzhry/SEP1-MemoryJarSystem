import model.Song;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SongTest
{
  @Test void constructor()
  {
    Song song = new Song("Perfect", "Ed Sheeran");

    assertEquals("Perfect", song.getTitle());
    assertEquals("Ed Sheeran", song.getArtist());
  }

  @Test void constructorInvalidTitle()
  {
    assertThrows(IllegalArgumentException.class, () ->
        new Song(null, "Ed Sheeran"));

    assertThrows(IllegalArgumentException.class, () ->
        new Song("", "Ed Sheeran"));

    assertThrows(IllegalArgumentException.class, () ->
        new Song("   ", "Ed Sheeran"));
  }

  @Test void constructorInvalidArtist()
  {
    assertThrows(IllegalArgumentException.class, () ->
        new Song("Perfect", null));

    assertThrows(IllegalArgumentException.class, () ->
        new Song("Perfect", ""));

    assertThrows(IllegalArgumentException.class, () ->
        new Song("Perfect", "   "));
  }

  @Test void setTitle()
  {
    Song song = new Song("Perfect", "Ed Sheeran");

    song.setTitle("Photograph");

    assertEquals("Photograph", song.getTitle());
  }

  @Test void setInvalidTitle()
  {
    Song song = new Song("Perfect", "Ed Sheeran");

    assertThrows(IllegalArgumentException.class, () ->
        song.setTitle(null));

    assertThrows(IllegalArgumentException.class, () ->
        song.setTitle(""));

    assertThrows(IllegalArgumentException.class, () ->
        song.setTitle("   "));

    assertEquals("Perfect", song.getTitle());
  }

  @Test void setArtist()
  {
    Song song = new Song("Perfect", "Ed Sheeran");

    song.setArtist("Taylor Swift");

    assertEquals("Taylor Swift", song.getArtist());
  }

  @Test void setInvalidArtist()
  {
    Song song = new Song("Perfect", "Ed Sheeran");

    assertThrows(IllegalArgumentException.class, () ->
        song.setArtist(null));

    assertThrows(IllegalArgumentException.class, () ->
        song.setArtist(""));

    assertThrows(IllegalArgumentException.class, () ->
        song.setArtist("   "));

    assertEquals("Ed Sheeran", song.getArtist());
  }

  @Test void toStringTest()
  {
    Song song = new Song("Perfect", "Ed Sheeran");

    String result = song.toString();

    assertTrue(result.contains("Perfect"));
    assertTrue(result.contains("Ed Sheeran"));
  }
}