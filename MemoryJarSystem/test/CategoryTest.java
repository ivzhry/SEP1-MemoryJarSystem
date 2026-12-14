import model.Category;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoryTest
{
  @Test void acceptsAllFivePredefinedCategories()
  {
    String[] allowedNames = {
        "Vacation",
        "Events",
        "Birthday",
        "Family/Friends",
        "Meaningful Moments"
    };

    for (String name : allowedNames)
    {
      Category category = new Category(name);
      assertEquals(name, category.getName());
    }
  }

  @Test void rejectsNamesOutsideTheFiveCategories()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new Category("Sports"));

    assertThrows(IllegalArgumentException.class,
        () -> new Category("vacation"));
  }

  @Test void rejectsMissingCategoryNames()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new Category(null));

    assertThrows(IllegalArgumentException.class,
        () -> new Category(""));

    assertThrows(IllegalArgumentException.class,
        () -> new Category("   "));
  }

  @Test void setNameChangesToAnotherAllowedCategory()
  {
    Category category = new Category("Vacation");

    category.setName("Birthday");

    assertEquals("Birthday", category.getName());
  }

  @Test void invalidSetNameLeavesOriginalNameUnchanged()
  {
    Category category = new Category("Vacation");

    assertThrows(IllegalArgumentException.class,
        () -> category.setName("Sports"));

    assertEquals("Vacation", category.getName());
  }

  @Test void categoriesWithSameNameAreEqual()
  {
    Category first = new Category("Events");
    Category second = new Category("Events");

    assertTrue(first.equals(second));
    assertTrue(second.equals(first));
    assertEquals(first.hashCode(), second.hashCode());
  }

  @Test void categoriesWithDifferentNamesAreNotEqual()
  {
    Category vacation = new Category("Vacation");
    Category birthday = new Category("Birthday");

    assertFalse(vacation.equals(birthday));
  }

  @Test void categoryIsNotEqualToNullOrAnotherType()
  {
    Category category = new Category("Vacation");

    assertFalse(category.equals(null));
    assertFalse(category.equals("Vacation"));
    assertTrue(category.equals(category));
  }

  @Test void toStringReturnsCategoryName()
  {
    Category category = new Category("Meaningful Moments");

    assertEquals("Meaningful Moments", category.toString());
  }
}
