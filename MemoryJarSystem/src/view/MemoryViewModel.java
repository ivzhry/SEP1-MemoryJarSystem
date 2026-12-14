package view;

import model.Memory;

public class MemoryViewModel
{
    private final Memory memory;

    public MemoryViewModel(Memory memory)
    {
        if (memory == null)
        {
            throw new IllegalArgumentException("model.Memory cannot be null");
        }

        this.memory = memory;
    }

    public String getTitle()
    {
        return memory.getTitle();
    }

    public String getDate()
    {
        return memory.getFormattedDate();
    }

    public Memory getMemory()
    {
        return memory;
    }
}
