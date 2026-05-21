package dev.pjmin.limbusrougeserver.service;

import dev.pjmin.limbusrougeserver.domain.RunData;
import dev.pjmin.limbusrougeserver.domain.Slot;
import dev.pjmin.limbusrougeserver.dto.SaveRunDataRequest;
import dev.pjmin.limbusrougeserver.dto.SlotResponse;

public interface RunDataService {
    public RunData createRunData(Slot slot);
    public SlotResponse saveRunData(Long userId, Integer slotIndex, String data);
    public SaveRunDataRequest getRunData(Long userId, Integer slotIndex);
    public void deleteRunData(Long userId, Integer slotIndex);
}
