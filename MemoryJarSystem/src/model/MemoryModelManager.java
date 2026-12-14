package model;

import persistence.MemoryPersistence;
import parser.ParserException;
import java.util.ArrayList;
import java.util.Random;

public class MemoryModelManager implements MemoryModel
{
  private MemoryOwner memoryOwner;
  private MemoryPersistence fileHandler;

  public MemoryModelManager(MemoryOwner memoryOwner,
      MemoryPersistence fileHandler)
  {
    this.memoryOwner = memoryOwner;
    this.fileHandler = fileHandler;
  }

  @Override public ArrayList<Memory> getMemories()
  {
    return memoryOwner.getMemories();
  }

  @Override public void addMemory(Memory memory)
  {
    memoryOwner.addMemory(memory);
  }

  @Override public void removeMemory(Memory memory)
  {
    if (memory instanceof SingleDayMemory)
    {
      ArrayList<Memory> memories = memoryOwner.getMemories();

      for (int i = 0; i < memories.size(); i++)
      {
        if (memories.get(i) instanceof PeriodMemory)
        {
          PeriodMemory period = (PeriodMemory) memories.get(i);

          period.removeSingleDayMemory((SingleDayMemory) memory);
        }
      }
    }

    memoryOwner.removeMemory(memory);
  }

  @Override public MemoryOwner getMemoryOwner()
  {
    return memoryOwner;
  }

  @Override public void save()
  {
    try
    {
      fileHandler.save(memoryOwner);
    }
    catch (ParserException e)
    {
      System.out.println("Could not save memories: "
          + e.getMessage());
    }
  }

  @Override public void load()
  {
    try
    {
      memoryOwner = fileHandler.load();
    }
    catch (ParserException e)
    {
      System.out.println("Could not load memories: "
          + e.getMessage());
    }
  }

  @Override
  public ArrayList<String> getMemoryDetails(Memory memory)
  {
    ArrayList<String> memoryDetails = new ArrayList<>();

    memoryDetails.add("Title: " + memory.getTitle());
    memoryDetails.add("Description: " + memory.getDescription());
    memoryDetails.add("Notes about people: " + memory.getNotesAboutPeople());
    memoryDetails.add("Location: " + memory.getLocation());
    memoryDetails.add("Mood: " + memory.getMood());

    boolean isFavorite = memory.getIsFavorite();
    String favoriteString = Boolean.toString(isFavorite);

    memoryDetails.add("Favorite: " + favoriteString);

    return memoryDetails;
  }

  @Override public String getCategoryName(Memory memory)
  {
    return memory.getCategory().getName();
  }

  @Override
  public ArrayList<String> getAdditionalDetails(Memory memory)
  {
    ArrayList<String> additionalDetails = new ArrayList<>();

    ArrayList<Photo> photos = memory.getPhotos();

    for (Photo photo : photos)
    {
      additionalDetails.add(photo.getFileName());
    }

    Song song = memory.getSong();

    if (song != null)
    {
      additionalDetails.add("Song: " + song.getTitle());
      additionalDetails.add("Artist: " + song.getArtist());
    }

    ArrayList<String> formattedDates = new ArrayList<>();

    if (memory instanceof SingleDayMemory)
    {
      SingleDayMemory single = (SingleDayMemory) memory;

      formattedDates.add("Date: " + single.getDate().toString());
    }
    else if (memory instanceof PeriodMemory)
    {
      PeriodMemory period = (PeriodMemory) memory;

      formattedDates.add("Start date: " + period.getStartDate().toString());
      formattedDates.add("End date: " + period.getEndDate().toString());
    }

    additionalDetails.addAll(formattedDates);

    if (memory instanceof PeriodMemory)
    {
      PeriodMemory period = (PeriodMemory) memory;

      ArrayList<SingleDayMemory> singleDayMemories =
          period.getSingleDayMemories();

      for (SingleDayMemory associatedMemory : singleDayMemories)
      {
        additionalDetails.add(associatedMemory.getTitle());
      }
    }

    return additionalDetails;
  }

  @Override public ArrayList<Category> getCategories()
  {
    ArrayList<Category> categories = new ArrayList<>();

    categories.add(new Category("Vacation"));
    categories.add(new Category("Events"));
    categories.add(new Category("Birthday"));
    categories.add(new Category("Family/Friends"));
    categories.add(new Category("Meaningful Moments"));

    return categories;
  }

  @Override public ArrayList<Memory> searchByTitle(String title)
  {
    ArrayList<Memory> result = new ArrayList<>();
    ArrayList<Memory> memories = memoryOwner.getMemories();

    for (int i = 0; i < memories.size(); i++)
    {
      Memory memory = memories.get(i);

      if (memory.getTitle().toLowerCase().contains(
          title.toLowerCase()))
      {
        result.add(memory);
      }
    }

    return result;
  }

  @Override public ArrayList<Memory> getMemoriesByCategory(Category category)
  {
    ArrayList<Memory> result = new ArrayList<>();
    ArrayList<Memory> memories = memoryOwner.getMemories();

    for (int i = 0; i < memories.size(); i++)
    {
      Memory memory = memories.get(i);

      if (memory.getCategory().equals(category))
      {
        result.add(memory);
      }
    }

    return result;
  }

  @Override public void updateMemory(Memory memory)
  {
    save();
  }

  @Override public void setFavorite(Memory memory, boolean favorite)
  {
    memory.setIsFavorite(favorite);
  }

  @Override public void associateMemory(SingleDayMemory singleMemory,
      PeriodMemory periodMemory)
  {
    periodMemory.addSingleDayMemory(singleMemory);
  }

  @Override public void dissociateMemory(SingleDayMemory singleMemory,
      PeriodMemory periodMemory)
  {
    periodMemory.removeSingleDayMemory(singleMemory);
  }

  @Override public Memory getRandomMemory()
  {
      ArrayList<Memory> memories = memoryOwner.getMemories();

      if (memories.isEmpty())
      {
        return null;
      }
      Random random = new Random();
      int index = random.nextInt(memories.size());

      return memories.get(index);
  }

  @Override public ArrayList<Memory> getOnThisDayMemories(Date date)
  {
    ArrayList<Memory> result = new ArrayList<>();
    ArrayList<Memory> memories = memoryOwner.getMemories();

    for (int i = 0; i < memories.size(); i++)
    {
      if (memories.get(i).isOnThisDay(date))
      {
        result.add(memories.get(i));
      }
    }

    return result;
  }

  @Override public int getTotalMemoryCount()
  {
    return memoryOwner.getMemories().size();
  }

  @Override public int getMemoryCountByCategory(Category category)
  {
    return getMemoriesByCategory(category).size();
  }

  @Override public int getMemoryCountByYear(int year)
  {
    int count = 0;
    ArrayList<Memory> memories = memoryOwner.getMemories();

    for (int i = 0; i < memories.size(); i++)
    {
      if (memories.get(i).isInYear(year))
      {
        count++;
      }
    }
    return count;
  }
}