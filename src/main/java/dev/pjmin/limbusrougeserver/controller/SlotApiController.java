package dev.pjmin.limbusrougeserver.controller;

import dev.pjmin.limbusrougeserver.dto.SaveRunDataRequest;
import dev.pjmin.limbusrougeserver.dto.SlotResponse;
import dev.pjmin.limbusrougeserver.security.CustomUserDetails;
import dev.pjmin.limbusrougeserver.service.RunDataService;
import dev.pjmin.limbusrougeserver.service.SlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/slots")
public class SlotApiController {
    private final SlotService slotService;
    private final RunDataService runDataService;

    @GetMapping
    public ResponseEntity<List<SlotResponse>> getSlots(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        List<SlotResponse> slots = slotService.getSlots(userDetails.getUser().getId());
        return ResponseEntity.ok(slots);
    }

    @PutMapping("/{slotIndex}")
    public ResponseEntity<SlotResponse> saveRunData(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable Integer slotIndex,
            @RequestBody SaveRunDataRequest request
    ) {
        SlotResponse response = runDataService.saveRunData(
                userDetails.getUser().getId(),
                slotIndex,
                request.getData()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{slotIndex}")
    public ResponseEntity<SaveRunDataRequest> getRunData(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable Integer slotIndex
    ) {
        SaveRunDataRequest response = runDataService.getRunData(
                userDetails.getUser().getId(),
                slotIndex
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{slotIndex}")
    public ResponseEntity<Void> deleteRunData(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable Integer slotIndex
    ) {
        runDataService.deleteRunData(userDetails.getUser().getId(), slotIndex);
        return ResponseEntity.noContent().build();
    }
}
