package model;

import java.util.ArrayList;

public class MemoryOwner
{
  private String name;
  private String email;
  private char gender;
  private int birthYear;
  private final ArrayList<Memory> memories;

  public MemoryOwner(String name, String email, char gender, int birthYear)
  {
    setName(name);
    setEmail(email);

    char normalizedGender = Character.toUpperCase(gender);
    if (normalizedGender != 'M'
        && normalizedGender != 'F'
        && normalizedGender != 'X')
    {
      throw new IllegalArgumentException("Invalid gender");
    }

    if (birthYear < 1900 || birthYear > java.time.Year.now().getValue())
    {
      throw new IllegalArgumentException("Invalid birth year");
    }

    this.gender = normalizedGender;
    this.birthYear = birthYear;
    this.memories = new ArrayList<>();
  }
  public String getName()
  {
    return name;
  }

  public String getEmail()
  {
    return email;
  }

  public char getGender()
  {
    return gender;
  }

  public int getBirthYear()
  {
    return birthYear;
  }

  public void setName(String name)
  {
    if (name == null || name.isBlank())
    {
      throw new IllegalArgumentException("Name cannot be null or blank");
    }

    this.name = name;
  }

  public void setEmail(String email)
  {
    if (email == null || email.isBlank())
    {
      throw new IllegalArgumentException("Email cannot be null or blank");
    }

    this.email = email;
  }

  public void addMemory(Memory memory)
  {
    if (memory == null)
    {
      throw new IllegalArgumentException("Memory cannot be null");
    }

    memories.add(memory);
  }

  public void removeMemory(Memory memory)
  {
    memories.remove(memory);
  }

  public ArrayList<Memory> getMemories()
  {
    return new ArrayList<>(memories);
  }

  @Override public String toString()
  {
    return "Name: " + name
        + ", email: " + email
        + ", gender: " + gender
        + ", birth year: " + birthYear
        + ", memories: " + memories.size();
  }
}
