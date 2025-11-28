package vn.fpoly.gametest2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.fpoly.gametest2.Entity.PlayerOwnedStatus;

import java.util.List;

public interface OwnedRepository extends JpaRepository<PlayerOwnedStatus, Integer> {
    public List<PlayerOwnedStatus> findByPlayersId(int id);
}
