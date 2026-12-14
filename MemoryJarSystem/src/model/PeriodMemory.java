package model;

import java.util.ArrayList;

public class PeriodMemory extends Memory
{
  private Date startDate;
  private Date endDate;
  private ArrayList<SingleDayMemory> singleDayMemories;

  public PeriodMemory(String title, String description, Category category,
      Date startDate, Date endDate)
  {
    super(title, description, category);
    if (startDate == null || endDate == null)
    {
      throw new IllegalArgumentException("Dates cannot be null");
    }
    if (endDate.isBefore(startDate))
    {
      throw new IllegalArgumentException("End date cannot be before start date");
    }
    this.startDate = startDate.copy();
    this.endDate = endDate.copy();
    this.singleDayMemories = new ArrayList<>();
  }
  public PeriodMemory(String title, String description, Category category,
      Song song, ArrayList<Photo> photos, Date startDate, Date endDate)
  {
    super(title, description, category, song, photos);

    if (startDate == null || endDate == null)
    {
      throw new IllegalArgumentException("Dates cannot be null");
    }

    if (endDate.isBefore(startDate))
    {
      throw new IllegalArgumentException("End date cannot be before start date");
    }

    this.startDate = startDate.copy();
    this.endDate = endDate.copy();
    this.singleDayMemories = new ArrayList<>();
  }
  public void setPeriod(Date startDate, Date endDate)
  {
    if (startDate == null || endDate == null)
    {
      throw new IllegalArgumentException("Dates cannot be null");
    }
    if (endDate.isBefore(startDate))
    {
      throw new IllegalArgumentException("End date cannot be before start date");
    }
    this.startDate = startDate.copy();
    this.endDate = endDate.copy();
  }
  public Date getStartDate()
  {
    return startDate.copy();
  }
  public Date getEndDate()
  {
    return endDate.copy();
  }
  public void addSingleDayMemory(SingleDayMemory memory)
  {
    if (memory == null)
    {
      throw new IllegalArgumentException("Memory cannot be null");
    }
    singleDayMemories.add(memory);
  }
  public void removeSingleDayMemory(SingleDayMemory memory)
  {
    singleDayMemories.remove(memory);
  }
  public ArrayList<SingleDayMemory> getSingleDayMemories()
  {
    ArrayList<SingleDayMemory> result = new ArrayList<>();

    for (int i=0; i < singleDayMemories.size(); i++)
    {
      result.add(singleDayMemories.get(i));
    }
    return result;
  }
  @Override public boolean isOnThisDay(Date date)
  {
    if (date == null)
    {
      return false;
    }
    return startDate.isSameDayAndMonth(date)
        && startDate.isBefore(date);
  }
  @Override public boolean isInYear(int year)
  {
    return startDate.getYear() == year;
  }
  @Override public String getFormattedDate()
  {
    return startDate.toString() + " - " + endDate.toString();
  }
  @Override public boolean equals(Object obj)
  {
    if (!super.equals(obj))
    {
      return false;
    }

    PeriodMemory other = (PeriodMemory) obj;

    return startDate.equals(other.startDate)
        && endDate.equals(other.endDate)
        && singleDayMemories.equals(other.singleDayMemories);
  }
  @Override public String toString()
  {
      String result = super.toString();

      if (!singleDayMemories.isEmpty())
      {
        result += "\nAssociated memories:";

        for (int i = 0; i < singleDayMemories.size(); i++)
        {
          result += "\n" + singleDayMemories.get(i).getTitle()
              + " - " + singleDayMemories.get(i).getFormattedDate();
        }
      }
      return result;
  }
}
