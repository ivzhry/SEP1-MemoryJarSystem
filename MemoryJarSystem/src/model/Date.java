package model;

public class Date
{
  private int day;
  private int month;
  private int year;
  public Date(int day, int month, int year)
  {
    setDate(day, month, year);
  }
  public void setDate(int day, int month, int year)
  {
    if (!isValidDate(day, month, year))
    {
      throw new IllegalArgumentException("Invalid date");
    }
    this.day = day;
    this.month = month;
    this.year = year;
  }
  public int getDay()
  {
    return day;
  }
  public int getMonth()
  {
    return month;
  }
  public int getYear()
  {
    return year;
  }
  public boolean isBefore(Date other)
  {
    if (year != other.year)
    {
      return year< other.year;
    }
    if (month != other.month)
    {
      return month < other.month;
    }
    return day < other.day;
  }
  public boolean isSameDayAndMonth (Date other)
  {
    return day == other.day && month ==other.month;
  }
  public boolean isValidDate(int day, int month, int year)
  {
    if (year < 1 || month < 1 || month > 12 || day < 1)
    {
      return false;
    }
    if (month == 2)
    {
      if (year % 400 == 0 ||
          (year % 4 == 0 && year % 100 != 0))
      {
        return day <= 29;
      } else {
        return day <= 28;
      }
    }
    if (month == 4 || month == 6 || month == 9 || month == 11)
    {
      return day <= 30;
    }
    return day <= 31;
  }
  public Date copy()
  {
    return new Date(day, month, year);
  }
  @Override public String toString()
  {
    return "Day: " + day + ", Month: " + month + ", Year: " + year;
  }
  @Override public boolean equals(Object obj)
  {
    if (!(obj instanceof Date))
    {
      return false;
    }
    Date other = (Date) obj;
    if (day != other.day)
    {
      return false;
    }
    if (month != other.month)
    {
      return false;
    }
    if (year != other.year)
    {
      return false;
    }
    return true;
  }
}
