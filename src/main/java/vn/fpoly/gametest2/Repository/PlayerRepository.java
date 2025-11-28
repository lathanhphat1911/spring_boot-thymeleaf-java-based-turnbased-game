package vn.fpoly.gametest2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.fpoly.gametest2.Entity.Player;

public interface PlayerRepository extends JpaRepository<Player, Integer> {
}
