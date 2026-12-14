package model;

public class Photo
{
  private String fileName;

  public Photo(String fileName)
  {
    setFileName(fileName);
  }
  public String getFileName()
  {
    return fileName;
  }
  public void setFileName(String fileName)
  {
    if (fileName == null || fileName.isBlank())
    {
      throw new IllegalArgumentException("File cannot be null or blank");
    }
    this.fileName = fileName;
  }
  @Override public boolean equals(Object obj)
  {
    if (obj == null || getClass() != obj.getClass())
      return false;
    Photo other = (Photo) obj;
    return fileName.equals(other.fileName);
  }
  @Override public String toString()
  {
    return "File name: " + fileName;
  }

}
