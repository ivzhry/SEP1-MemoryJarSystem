package model;

import java.util.ArrayList;

public abstract class Memory
{
  private String title;
  private String description;
  private String notesAboutPeople;
  private String location;
  private String mood;
  private boolean isFavorite;
  private ArrayList<Photo> photos;
  private Song song;
  private Category category;

  public Memory(String title, String description, Category category)
  {
    if (title == null || title.isBlank())
    {
      throw new IllegalArgumentException("Title cannot be null or blank");
    }
    if (description == null || description.isBlank())
    {
      throw new IllegalArgumentException("Description cannot be null or blank");
    }
    if (category == null)
    {
      throw new IllegalArgumentException("Memory must have a category");
    }
    this.title = title;
    this.description = description;
    this.category = category;
    this.photos = new ArrayList<>();
  }
  public Memory(String title, String description, Category category, Song song, ArrayList<Photo> photos)
  {
    this(title, description, category);

    this.song = song;

    if (photos != null)
    {
      this.photos = new ArrayList<>(photos);
    }
  }
  public String getTitle()
  {
    return title;
  }
  public String getDescription()
  {
    return description;
  }
  public String getNotesAboutPeople()
  {
    return notesAboutPeople;
  }
  public String getLocation()
  {
    return location;
  }
  public String getMood()
  {
    return mood;
  }
  public boolean getIsFavorite()
  {
    return isFavorite;
  }
  public Category getCategory()
  {
    return category;
  }
  public Song getSong()
  {
    return song;
  }
  public ArrayList<Photo> getPhotos()
  {
    return new ArrayList<>(photos);
  }
  public void setTitle(String title)
  {
    if (title == null || title.isBlank())
    {
      throw new IllegalArgumentException("Title cannot be null or blank");
    }
    this.title = title;
  }
  public void setDescription(String description)
  {
    if (description == null || description.isBlank())
    {
      throw new IllegalArgumentException("Description cannot be null or blank");
    }
    this.description = description;
  }
  public void setNotesAboutPeople(String notesAboutPeople)
  {
    this.notesAboutPeople = notesAboutPeople;
  }
  public void setLocation(String location)
  {
    this.location = location;
  }
  public void setMood(String mood)
  {
    this.mood = mood;
  }
  public void setIsFavorite(boolean isFavorite)
  {
    this.isFavorite = isFavorite;
  }
  public void setCategory(Category category)
  {
    if (category == null)
    {
      throw new IllegalArgumentException("Memory must have a category");
    }
    this.category = category;
  }
  public void setSong(Song song)
  {
    this.song = song;
  }
  public void addPhoto(Photo photo)
  {
    if (photo == null)
    {
      throw new IllegalArgumentException("Photo cannot be null");
    }
    photos.add(photo);
  }
  public void removePhoto(Photo photo)
  {
    photos.remove(photo);
  }
  public void removeSong()
  {
    this.song = null;
  }
  public abstract boolean isOnThisDay(Date date);
  public abstract boolean isInYear(int year);
  public abstract String getFormattedDate();

  @Override public boolean equals(Object obj)
  {
    if (obj == null || obj.getClass() != getClass())
      return false;

    Memory other = (Memory) obj;

    return title.equals(other.title)
        && description.equals(other.description)
        && category.equals(other.category)
        && this.isFavorite == other.isFavorite
        && photos.equals(other.photos)
        && ((notesAboutPeople == null && other.notesAboutPeople == null)
        || (notesAboutPeople != null && notesAboutPeople.equals(other.notesAboutPeople)))
        && ((location == null && other.location == null)
        || (location != null && location.equals(other.location)))
        && ((mood == null && other.mood == null)
        || (mood != null && mood.equals(other.mood)))
        && ((song == null && other.song == null)
        || (song != null && song.equals(other.song)));
  }
  @Override public String toString()
  {
    String result = "Title: " + title
        + "\nDate: " + getFormattedDate()
        + "\nDescription: " + description
        + "\nCategory: " + category
        + "\nFavorite: " + isFavorite;

    if (notesAboutPeople != null)
    {
      result += "\nNotes about people: " + notesAboutPeople;
    }

    if (location != null)
    {
      result += "\nLocation: " + location;
    }

    if (mood != null)
    {
      result += "\nMood: " + mood;
    }

    if (!photos.isEmpty())
    {
      result += "\nPhotos: " + photos;
    }

    if (song != null)
    {
      result += "\nSong: " + song;
    }
    return result;
  }
}
