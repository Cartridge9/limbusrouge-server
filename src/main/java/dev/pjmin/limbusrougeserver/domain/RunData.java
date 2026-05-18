package dev.pjmin.limbusrougeserver.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "run_data")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RunData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "slot_id",
            nullable = false,
            unique = true,
            foreignKey = @ForeignKey(name = "fk_run_data_slot")
    )
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Slot slot;

    @Lob
    @Column(name = "data", nullable = false)
    private String data;

    public RunData(Slot slot, String data) {
        this.slot = slot;
        this.data = data;
    }

    public RunData update(String data) {
        this.data = data;
        return this;
    }
}
