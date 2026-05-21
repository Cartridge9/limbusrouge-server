package dev.pjmin.limbusrougeserver.repository;

import dev.pjmin.limbusrougeserver.domain.Slot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SlotRepository extends JpaRepository<Slot, Long> {
    List<Slot> findByUserIdOrderBySlotIndexAsc(Long userId);
    Optional<Slot> findByUserIdAndSlotIndex(Long userId, Integer slotIndex);
}
