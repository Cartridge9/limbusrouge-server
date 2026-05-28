package dev.pjmin.limbusrougeserver.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.pjmin.limbusrougeserver.domain.Slot;
import dev.pjmin.limbusrougeserver.domain.User;
import dev.pjmin.limbusrougeserver.dto.SlotResponse;
import dev.pjmin.limbusrougeserver.repository.SlotRepository;
import dev.pjmin.limbusrougeserver.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SlotServiceImpl implements SlotService {
    private static final int MIN_SLOT_INDEX = 0;
    private static final int MAX_SLOT_INDEX = 4;

    private final SlotRepository slotRepository;
    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional(readOnly = true)
    public List<SlotResponse> getSlots(Long userId) {
        List<Slot> slots = slotRepository.findByUserIdOrderBySlotIndexAsc(userId);
        Map<Integer, Slot> slotByIndex = slots.stream()
                .collect(Collectors.toMap(Slot::getSlotIndex, Function.identity()));

        List<SlotResponse> responses = new ArrayList<>();
        for (int index = MIN_SLOT_INDEX; index <= MAX_SLOT_INDEX; index++) {
            Slot slot = slotByIndex.get(index);
            String runData = slot == null || slot.getRunData() == null ? null : slot.getRunData().getData();
            responses.add(new SlotResponse(index, runData));
        }
        return responses;
    }

    @Override
    @Transactional
    public void createDefaultSlotsForUser(Long userId) {
        List<Slot> existingSlots = slotRepository.findByUserIdOrderBySlotIndexAsc(userId);
        Set<Integer> existingIndices = existingSlots.stream()
                .map(Slot::getSlotIndex)
                .collect(Collectors.toSet());

        User userRef = userRepository.getReferenceById(userId);
        List<Slot> slotsToCreate = new ArrayList<>();
        for (int index = MIN_SLOT_INDEX; index <= MAX_SLOT_INDEX; index++) {
            if (existingIndices.contains(index)) {
                continue;
            }
            slotsToCreate.add(Slot.builder().user(userRef).slotIndex(index).build());
        }

        if (slotsToCreate.isEmpty() == false) {
            slotRepository.saveAll(slotsToCreate);
        }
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
