package model;

public class Category
{
  private String name;

  public Category(String name)
  {
    setName(name);
  }

  public String getName()
  {
    return name;
  }

  public void setName(String name)
  {
    if (!isAllowedCategory(name))
    {
      throw new IllegalArgumentException(
          "Category must be Vacation, Events, Birthday, "
              + "Family/Friends, or Meaningful Moments");
    }

    this.name = name;
  }

  private boolean isAllowedCategory(String name)
  {
    return "Vacation".equals(name)
        || "Events".equals(name)
        || "Birthday".equals(name)
        || "Family/Friends".equals(name)
        || "Meaningful Moments".equals(name);
  }

  @Override public boolean equals(Object obj)
  {
    if (this == obj)
    {
      return true;
    }

    if (!(obj instanceof Category))
    {
      return false;
    }

    Category other = (Category) obj;
    return name.equals(other.name);
  }
  @Override public String toString()
  {
    return name;
  }
}
