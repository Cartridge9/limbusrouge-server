package dev.pjmin.limbusrougeserver.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.pjmin.limbusrougeserver.domain.RunData;
import dev.pjmin.limbusrougeserver.domain.Slot;
import dev.pjmin.limbusrougeserver.dto.SaveRunDataRequest;
import dev.pjmin.limbusrougeserver.dto.SlotResponse;
import dev.pjmin.limbusrougeserver.repository.RunDataRepository;
import dev.pjmin.limbusrougeserver.repository.SlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RunDataServiceImpl implements RunDataService {
    private static final int MIN_SLOT_INDEX = 0;
    private static final int MAX_SLOT_INDEX = 4;

    private final SlotRepository slotRepository;
    private final RunDataRepository runDataRepository;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional
    public RunData createRunData(Slot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("slot is required");
        }
        RunData runData = slot.getRunData();
        if (runData != null) {
            return runData;
        }
        RunData created = new RunData(slot, "{}");
        slot.assignRunData(created);
        return runDataRepository.save(created);
    }

    @Override
    @Transactional
    public SlotResponse saveRunData(Long userId, Integer slotIndex, String data) {
        validateSlotIndex(slotIndex);
        if (data == null || data.isBlank()) {
            throw new IllegalArgumentException("run data is required");
        }
        validateJson(data);
        Slot slot = slotRepository.findByUserIdAndSlotIndex(userId, slotIndex)
                .orElseThrow(() -> new IllegalStateException("slot is not exists"));

        RunData runData = slot.getRunData();
        if (runData == null) {
            runData = new RunData(slot, data);
            slot.assignRunData(runData);
            runDataRepository.save(runData);
        } else {
            runData.update(data);
        }

        return new SlotResponse(slotIndex, data);
    }

    @Override
    @Transactional(readOnly = true)
    public SaveRunDataRequest getRunData(Long userId, Integer slotIndex) {
        validateSlotIndex(slotIndex);
        Slot slot = slotRepository.findByUserIdAndSlotIndex(userId, slotIndex)
                .orElseThrow(() -> new IllegalStateException("slot is not exists"));
        RunData runData = slot.getRunData();
        SaveRunDataRequest response = new SaveRunDataRequest();
        response.setData(runData == null ? null : runData.getData());
        return response;
    }

    @Override
    @Transactional
    public void deleteRunData(Long userId, Integer slotIndex) {
        validateSlotIndex(slotIndex);
        Slot slot = slotRepository.findByUserIdAndSlotIndex(userId, slotIndex)
                .orElseThrow(() -> new IllegalStateException("slot is not exists"));
        RunData runData = slot.getRunData();
        if (runData == null) {
            return;
        }
        slot.clearRunData();
        runDataRepository.delete(runData);
    }

    private void validateSlotIndex(Integer slotIndex) {
        if (slotIndex == null || slotIndex < MIN_SLOT_INDEX || slotIndex > MAX_SLOT_INDEX) {
            throw new IllegalArgumentException("slot index must be between 0 and 4");
        }
    }

    private void validateJson(String data) {
        try {
            objectMapper.readTree(data);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("run data must be valid json", e);
        }
    }
}
