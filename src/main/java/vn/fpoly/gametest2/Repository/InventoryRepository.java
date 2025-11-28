package vn.fpoly.gametest2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.fpoly.gametest2.Entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Integer> {
}
