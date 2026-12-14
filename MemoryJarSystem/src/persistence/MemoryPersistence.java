package persistence;

import model.MemoryOwner;
import parser.ParserException;

public interface MemoryPersistence
{
  void save(MemoryOwner owner) throws ParserException;
  MemoryOwner load() throws ParserException;
}