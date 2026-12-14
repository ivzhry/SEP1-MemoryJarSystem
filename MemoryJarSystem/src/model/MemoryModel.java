package model;

import java.util.ArrayList;

public interface MemoryModel
{
  ArrayList<Memory> getMemories();

  void addMemory(Memory memory);

  void removeMemory(Memory memory);

  MemoryOwner getMemoryOwner();

  void save();

  void load();

  ArrayList<String> getMemoryDetails(Memory memory);

  String getCategoryName(Memory memory);

  ArrayList<String> getAdditionalDetails(Memory memory);

  ArrayList<Category> getCategories();

  ArrayList<Memory> searchByTitle(String title);

  ArrayList<Memory> getMemoriesByCategory(Category category);

  void updateMemory(Memory memory);

  void setFavorite(Memory memory, boolean favorite);

  void associateMemory(SingleDayMemory singleMemory,
      PeriodMemory periodMemory);

  void dissociateMemory(SingleDayMemory singleMemory,
      PeriodMemory periodMemory);

  Memory getRandomMemory();

  ArrayList<Memory> getOnThisDayMemories(Date date);

  int getTotalMemoryCount();

  int getMemoryCountByCategory(Category category);

  int getMemoryCountByYear(int year);
}