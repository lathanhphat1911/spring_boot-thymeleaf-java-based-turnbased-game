package vn.fpoly.gametest2.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "players")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private int atk;
    private int def;
    private int spd;

    @OneToMany(mappedBy = "players")
    private List<PlayerOwnedStatus> inventoryItem;
}
