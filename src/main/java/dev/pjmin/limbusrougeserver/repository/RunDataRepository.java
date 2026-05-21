package dev.pjmin.limbusrougeserver.repository;

import dev.pjmin.limbusrougeserver.domain.RunData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RunDataRepository extends JpaRepository<RunData, Long> {
}
