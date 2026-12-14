import model.Category;
import model.Date;
import model.Memory;
import model.MemoryOwner;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class MemoryOwnerTest
{
  private MemoryOwner createOwner()
  {
    return new MemoryOwner("Gints", "gints@example.com", 'M', 1998);
  }

  private Memory createMemory(String title)
  {
    return new TestMemory(title, "A description", new Category("Vacation"));
  }

  @Test void constructorStoresOwnerInformation()
  {
    MemoryOwner owner = createOwner();

    assertEquals("Gints", owner.getName());
    assertEquals("gints@example.com", owner.getEmail());
    assertEquals('M', owner.getGender());
    assertEquals(1998, owner.getBirthYear());
  }

  @Test void newOwnerHasNoMemories()
  {
    MemoryOwner owner = createOwner();

    assertTrue(owner.getMemories().isEmpty());
  }

  @Test void constructorRejectsNullName()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new MemoryOwner(null, "gints@example.com", 'M', 1998));
  }

  @Test void constructorRejectsBlankName()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new MemoryOwner("   ", "gints@example.com", 'M', 1998));
  }

  @Test void constructorRejectsNullEmail()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new MemoryOwner("Gints", null, 'M', 1998));
  }

  @Test void constructorRejectsBlankEmail()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new MemoryOwner("Gints", "   ", 'M', 1998));
  }

  @Test void setNameChangesName()
  {
    MemoryOwner owner = createOwner();

    owner.setName("Roberts");

    assertEquals("Roberts", owner.getName());
  }

  @Test void setNameRejectsBlankNameWithoutChangingOldName()
  {
    MemoryOwner owner = createOwner();

    assertThrows(IllegalArgumentException.class,
        () -> owner.setName("   "));

    assertEquals("Gints", owner.getName());
  }

  @Test void setEmailChangesEmail()
  {
    MemoryOwner owner = createOwner();

    owner.setEmail("new@example.com");

    assertEquals("new@example.com", owner.getEmail());
  }

  @Test void setEmailRejectsNullWithoutChangingOldEmail()
  {
    MemoryOwner owner = createOwner();

    assertThrows(IllegalArgumentException.class,
        () -> owner.setEmail(null));

    assertEquals("gints@example.com", owner.getEmail());
  }

  @Test void addMemoryStoresMemory()
  {
    MemoryOwner owner = createOwner();
    Memory memory = createMemory("Summer holiday");

    owner.addMemory(memory);

    assertEquals(1, owner.getMemories().size());
    assertSame(memory, owner.getMemories().get(0));
  }

  @Test void addMemoryRejectsNull()
  {
    MemoryOwner owner = createOwner();

    assertThrows(IllegalArgumentException.class,
        () -> owner.addMemory(null));

    assertTrue(owner.getMemories().isEmpty());
  }

  @Test void removeMemoryRemovesSelectedMemoryOnly()
  {
    MemoryOwner owner = createOwner();
    Memory first = createMemory("First memory");
    Memory second = createMemory("Second memory");
    owner.addMemory(first);
    owner.addMemory(second);

    owner.removeMemory(first);

    assertEquals(1, owner.getMemories().size());
    assertSame(second, owner.getMemories().get(0));
  }

  @Test void getMemoriesReturnsASeparateList()
  {
    MemoryOwner owner = createOwner();
    owner.addMemory(createMemory("Summer holiday"));

    ArrayList<Memory> receivedList = owner.getMemories();
    receivedList.clear();

    assertEquals(1, owner.getMemories().size());
  }

  @Test void toStringContainsOwnerInformation()
  {
    MemoryOwner owner = createOwner();

    String text = owner.toString();

    assertTrue(text.contains("Gints"));
    assertTrue(text.contains("gints@example.com"));
  }

  // A concrete Memory used only by these tests.
  private static class TestMemory extends Memory
  {
    TestMemory(String title, String description, Category category)
    {
      super(title, description, category);
    }

    @Override public boolean isOnThisDay(Date date)
    {
      return false;
    }

    @Override public boolean isInYear(int year)
    {
      return false;
    }

    @Override public String getFormattedDate()
    {
      return "Test date";
    }
  }
  @Test
  void constructorRejectsInvalidGender()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new MemoryOwner("Gints", "gints@example.com", '?', 1998));
  }

  @Test void constructorConvertsLowercaseGenderToUppercase()
  {
    MemoryOwner owner =
        new MemoryOwner("Gints", "gints@example.com", 'm', 1998);

    assertEquals('M', owner.getGender());
  }

  @Test void constructorRejectsBirthYearBefore1900()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new MemoryOwner("Gints", "gints@example.com", 'M', 1899));
  }

  @Test void constructorRejectsFutureBirthYear()
  {
    assertThrows(IllegalArgumentException.class,
        () -> new MemoryOwner(
            "Gints", "gints@example.com", 'M',
            java.time.Year.now().getValue() + 1));
  }

  @Test void toStringIncludesGenderAndBirthYear()
  {
    MemoryOwner owner =
        new MemoryOwner("Gints", "gints@example.com", 'M', 1998);

    assertTrue(owner.toString().contains("M"));
    assertTrue(owner.toString().contains("1998"));
  }
}
