package persistence;

import model.Memory;
import model.MemoryOwner;
import model.SingleDayMemory;
import model.PeriodMemory;
import parser.ParserException;
import parser.XmlJsonParser;
import java.util.ArrayList;

import java.util.List;

public class JsonFileMemoryPersistence implements MemoryPersistence
{
  private String fileName;
  private XmlJsonParser parser;

  public JsonFileMemoryPersistence(String fileName)
  {
    this.fileName = fileName;
    parser = new XmlJsonParser();

    parser.registerPolymorphicAdapter(Memory.class,
        List.of(SingleDayMemory.class, PeriodMemory.class));
  }

  @Override public void save(MemoryOwner owner) throws ParserException
  {
    parser.toJsonFile(owner, fileName);
  }

  @Override
  public MemoryOwner load() throws ParserException
  {
    MemoryOwner owner = parser.fromJsonFile(fileName,
        MemoryOwner.class);

    restoreReferences(owner);

    return owner;
  }
  private void restoreReferences(MemoryOwner owner)
  {
    ArrayList<Memory> memories = owner.getMemories();

    for (int i = 0; i < memories.size(); i++)
    {
      if (memories.get(i) instanceof PeriodMemory)
      {
        PeriodMemory period = (PeriodMemory) memories.get(i);

        ArrayList<SingleDayMemory> associated =
            period.getSingleDayMemories();

        for (int j = 0; j < associated.size(); j++)
        {
          SingleDayMemory oldMemory = associated.get(j);

          for (int k = 0; k < memories.size(); k++)
          {
            if (memories.get(k) instanceof SingleDayMemory)
            {
              SingleDayMemory memory =
                  (SingleDayMemory) memories.get(k);

              if (oldMemory.getTitle().equals(memory.getTitle())
                  && oldMemory.getDate().equals(memory.getDate())
                  && oldMemory.getDescription().equals(
                  memory.getDescription()))
              {
                period.removeSingleDayMemory(oldMemory);
                period.addSingleDayMemory(memory);
                break;
              }
            }
          }
        }
      }
    }
  }
}