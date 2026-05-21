package dev.pjmin.limbusrougeserver.dto;

import lombok.Getter;

@Getter
public class SlotResponse {
    private final Integer slotIndex;
    private final String runData;

    public SlotResponse(Integer slotIndex, String runData) {
        this.slotIndex = slotIndex;
        this.runData = runData;
    }
}
