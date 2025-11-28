package vn.fpoly.gametest2.Service;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.fpoly.gametest2.Entity.Inventory;
import vn.fpoly.gametest2.Entity.Player;
import vn.fpoly.gametest2.Entity.PlayerOwnedStatus;
import vn.fpoly.gametest2.Repository.InventoryRepository;
import vn.fpoly.gametest2.Repository.OwnedRepository;
import vn.fpoly.gametest2.Repository.PlayerRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GameService {
    private final PlayerRepository playerRepository;
    private final InventoryRepository inventoryRepository;
    private final OwnedRepository ownedRepository;

    public List<Player> getAllPlayer() {
        return playerRepository.findAll();
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public Player getPlayer() {
        return playerRepository.findById(1).get();
    }

    public List<PlayerOwnedStatus> getAllOwnedStatus() {
        return ownedRepository.findByPlayersId(1);
    }

    public List<Inventory> getInventoryWherePlayerOwned(){
        List<PlayerOwnedStatus> ownedList = ownedRepository.findByPlayersId(1);

        return ownedList.stream()
                .map(PlayerOwnedStatus::getInventories)
                .toList();
    }


    public boolean saveStatus(PlayerOwnedStatus playerOwnedStatus) {
        ownedRepository.save(playerOwnedStatus);
        return true;
    }
}
