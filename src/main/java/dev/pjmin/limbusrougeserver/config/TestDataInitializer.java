package dev.pjmin.limbusrougeserver.config;

import dev.pjmin.limbusrougeserver.domain.RunData;
import dev.pjmin.limbusrougeserver.domain.Slot;
import dev.pjmin.limbusrougeserver.domain.User;
import dev.pjmin.limbusrougeserver.domain.UserRole;
import dev.pjmin.limbusrougeserver.repository.RunDataRepository;
import dev.pjmin.limbusrougeserver.repository.SlotRepository;
import dev.pjmin.limbusrougeserver.repository.UserRepository;
import dev.pjmin.limbusrougeserver.service.SlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class TestDataInitializer implements CommandLineRunner {
    private static final String TEST_EMAIL = "example@gmail.com";
    private static final String TEST_PASSWORD = "1";
    private static final int TEST_SLOT_INDEX = 1;
    private static final String TEST_RUN_DATA = "{\"test\":\"text\"}";

    private final UserRepository userRepository;
    private final SlotRepository slotRepository;
    private final RunDataRepository runDataRepository;
    private final SlotService slotService;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        User user = userRepository.findByEmail(TEST_EMAIL).orElseGet(() ->
                userRepository.save(
                        User.builder()
                                .email(TEST_EMAIL)
                                .password(passwordEncoder.encode(TEST_PASSWORD))
                                .role(UserRole.USER)
                                .build()
                )
        );

        slotService.createDefaultSlotsForUser(user.getId());

        Slot slot = slotRepository.findByUserIdAndSlotIndex(user.getId(), TEST_SLOT_INDEX)
                .orElseThrow(() -> new IllegalStateException("slot is not exists"));

        RunData runData = slot.getRunData();
        if (runData == null) {
            runData = new RunData(slot, TEST_RUN_DATA);
            slot.assignRunData(runData);
            runDataRepository.save(runData);
        } else {
            runData.update(TEST_RUN_DATA);
        }
    }
}
