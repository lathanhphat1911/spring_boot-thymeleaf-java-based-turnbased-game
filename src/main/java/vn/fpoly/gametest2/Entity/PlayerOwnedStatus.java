package vn.fpoly.gametest2.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "playerOwned")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class PlayerOwnedStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    private Player players;

    @ManyToOne
    private Inventory inventories;
}
