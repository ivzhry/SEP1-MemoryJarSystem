package model;

public class SampleData
{
  public MemoryOwner createSampleData()
  {
    MemoryOwner owner = new MemoryOwner(
        "Anna", "anna@gmail.com", 'F', 2005);

    SingleDayMemory memory1 = new SingleDayMemory(
        "Birthday party",
        "Celebrating my birthday with friends",
        new Category("Birthday"),
        new Date(15, 5, 2025));

    memory1.setMood("Happy");
    memory1.setLocation("Horsens");
    memory1.setIsFavorite(true);

    PeriodMemory memory2 = new PeriodMemory(
        "Summer vacation",
        "Vacation with family",
        new Category("Vacation"),
        new Date(1, 7, 2025),
        new Date(7, 7, 2025));

    memory2.setLocation("Italy");
    memory2.setSong(new Song("Yellow", "Coldplay"));

    SingleDayMemory memory3 = new SingleDayMemory(
        "Beach day",
        "Swimming at the beach",
        new Category("Vacation"),
        new Date(3, 7, 2025));

    memory2.addSingleDayMemory(memory3);

    SingleDayMemory memory4 = new SingleDayMemory(
        "Christmas dinner",
        "Celebrating Christmas with family",
        new Category("Family/Friends"),
        new Date(25, 12, 2025));

    SingleDayMemory memory5 = new SingleDayMemory(
        "First day at university",
        "Meeting my new classmates",
        new Category("Meaningful Moments"),
        new Date(18, 8, 2025));

    SingleDayMemory memory6 = new SingleDayMemory(
        "Summer concert",
        "Going to a concert with friends",
        new Category("Events"),
        new Date(15, 7, 2025));

    owner.addMemory(memory1);
    owner.addMemory(memory2);
    owner.addMemory(memory3);
    owner.addMemory(memory4);
    owner.addMemory(memory5);
    owner.addMemory(memory6);

    return owner;
  }
}