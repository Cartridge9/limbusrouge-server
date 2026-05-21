package dev.pjmin.limbusrougeserver.service;

import dev.pjmin.limbusrougeserver.dto.SlotResponse;

import java.util.List;

public interface SlotService {
    List<SlotResponse> getSlots(Long userId);
    void createDefaultSlotsForUser(Long userId);
    void createSlot(Long userId, Integer slotIndex);
    void deleteSlot(Long userId, Integer slotIndex);
}
