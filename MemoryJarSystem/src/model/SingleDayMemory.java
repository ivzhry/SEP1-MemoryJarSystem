package model;

import java.util.ArrayList;
public class SingleDayMemory extends Memory
{
  private Date date;

  public SingleDayMemory(String title, String description, Category category,
      Date date)
  {
    super(title, description, category);
    setDate(date);
  }

  public SingleDayMemory(String title, String description, Category category,
      Song song, ArrayList<Photo> photos, Date date)
  {
    super(title, description, category, song, photos);
    setDate(date);
  }

  public void setDate(Date date)
  {
    if (date == null)
    {
      throw new IllegalArgumentException("Date cannot be null");
    }
    this.date = date.copy();
  }

  public Date getDate()
  {
    return date.copy();
  }

  @Override public boolean isOnThisDay(Date date)
  {
    if (date == null)
    {
      return false;
    }
    return this.date.isSameDayAndMonth(date) && this.date.isBefore(date);
  }

  @Override public boolean isInYear(int year)
  {
    return date.getYear() == year;
  }

  @Override public String getFormattedDate()
  {
    return date.toString();
  }

  @Override public String toString()
  {
    return super.toString();
  }
}
