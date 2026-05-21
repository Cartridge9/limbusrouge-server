package dev.pjmin.limbusrougeserver.domain;

import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Check(constraints = "slot_index between 0 and 4")
@Table(
        name = "slot",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_id", "slot_index"})
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Slot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", updatable = false, nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_slots_user")
    )
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @Column(name="slot_index", updatable = false, nullable = false)
    private Integer slotIndex;

    @OneToOne(mappedBy = "slot", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private RunData runData;

    @Builder
    public Slot(User user,
                Integer slotIndex) {
        this.user = user;
        this.slotIndex = slotIndex;
    }

    public void assignRunData(RunData runData) {
        this.runData = runData;
    }

    public void clearRunData() {
        this.runData = null;
    }
}
