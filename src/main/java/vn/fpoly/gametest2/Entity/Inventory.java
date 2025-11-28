package vn.fpoly.gametest2.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "inventories")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private int atkBoost;

    private int defBoost;

    private int spdBoost;

    private int itemType;

    private String uniqueEffect;

    @OneToMany(mappedBy = "inventories")
    private List<PlayerOwnedStatus> owner;
}
