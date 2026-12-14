package model;

public class Song
{
  private String title;
  private String artist;

  public Song(String title, String artist)
  {
    setTitle(title);
    setArtist(artist);
  }
  public String getTitle()
  {
    return title;
  }
  public String getArtist()
  {
    return artist;
  }
  public void setTitle(String title)
  {
    if (title == null || title.isBlank())
    {
      throw new IllegalArgumentException("Title cannot be empty");
    }
    this.title = title;
  }
  public void setArtist(String artist)
  {
    if (artist == null || artist.isBlank())
    {
      throw new IllegalArgumentException("Artist cannot be empty");
    }
    this.artist = artist;
  }
  @Override public String toString()
  {
    return "Title: " + title + ", Artist: " + artist;
  }

}
