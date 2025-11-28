package vn.fpoly.gametest2.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.fpoly.gametest2.Entity.Inventory;
import vn.fpoly.gametest2.Entity.Player;
import vn.fpoly.gametest2.Entity.PlayerOwnedStatus;
import vn.fpoly.gametest2.Service.GameService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Controller
@RequiredArgsConstructor
public class GameController {
    private final GameService gameService;
    Double bossHpNow = 0.0;
    boolean map1;
    boolean map2;
    boolean map3;
    Integer currentHp = 0;

    List<String> skillSet = new ArrayList<>();
    public void setUp(){
        skillSet.add("Swift Attack");
        skillSet.add("Fire Arrow");
        skillSet.add("Final Flash");
        skillSet.add("Potential Unleash");
    }

    public int getPlayerLevel(Player player){
        int level = (player.getAtk() + player.getDef() + player.getSpd());
        return level;
    }

    public Double getEnemyHP(int level){
        int min = 70;
        int max = 75;
        Double baseHp = Math.random() * (max - min) + min;
        Double realHp = level * (baseHp * 100);
        return realHp;
    }

    public Double getEnemyDamages(int level){
        int min = 70;
        int max = 75;
        Double baseDMG = Math.random() * (max - min) + min;
        Double realDMG = level * (baseDMG * 0.5);
        return realDMG;
    }

    @GetMapping("api/game/status")
    public String game(Model model) {
        setUp();
        Player players = gameService.getPlayer();

        List<Inventory> inventory = gameService.getInventoryWherePlayerOwned();

        model.addAttribute("players", players);
        model.addAttribute("inventory", inventory);
        model.addAttribute("skillSet", skillSet);
        return "view/viewGame";
    }


    public Double getNewHp(int idBtl){
        Double enemyHp;
        enemyHp = getEnemyHP(idBtl);
        bossHpNow = enemyHp;

        return enemyHp;
    }

    public Double getEnemyDamage(int idBtl){
        Double enemyDmg;
        enemyDmg = getEnemyDamages(idBtl);
        return enemyDmg;
    }

    @GetMapping("api/game/{battle}")
    public String gameplay(@PathVariable int battle, Model model) {
        if(skillSet.size() == 0){
            setUp();
        }
        Player players = gameService.getPlayer();
        List<Inventory> inventory = gameService.getInventoryWherePlayerOwned();
        int playerLvl = getPlayerLevel(players);
        Double enemyHp;

        if(bossHpNow == null){
            bossHpNow = getNewHp(battle);
            enemyHp = bossHpNow;
        }

        if(bossHpNow == 0.0){
            enemyHp = getNewHp(battle);
        }else{
            enemyHp = bossHpNow;
        }



        Player playerNew = new Player();

        model.addAttribute("playerLvl", playerLvl);
        model.addAttribute("enemyHp", enemyHp);
        model.addAttribute("battle", battle);
        double enemyBaseHp = getEnemyHP(battle);



        if(currentHp == 0){
            int playerBaseHp =  (players.getAtk() + players.getDef() + players.getSpd()) * 6;
            currentHp = playerBaseHp;
        }

            playerNew.setAtk(getTotalAtk(players.getAtk(), inventory));
            playerNew.setDef(getTotalDef(players.getDef(), inventory));
            playerNew.setSpd(getTotalSpd(players.getSpd(), inventory));
            model.addAttribute("players", playerNew);

        model.addAttribute("inventory", inventory);
        model.addAttribute("skillSet", skillSet);

        return "view/viewGameplay";
    }

    public int getTotalAtk(int atk, List<Inventory> inventories){
        int totalAtk = 0;
        for(int i = 0 ; i < inventories.size() ; i++){
            totalAtk += inventories.get(i).getAtkBoost();
        }
        totalAtk += atk;
        return totalAtk;
    }
    public int getTotalDef(int def, List<Inventory> inventories){
        int totalDef = 0;
        for(int i = 0 ; i < inventories.size() ; i++){
            totalDef += inventories.get(i).getDefBoost();
        }
        totalDef += def;
        return totalDef;
    }
    public int getTotalSpd(int spd, List<Inventory> inventories){
        int totalSpd = 0;
        for(int i = 0 ; i < inventories.size() ; i++){
            totalSpd += inventories.get(i).getSpdBoost();
        }
        totalSpd += spd;
        return totalSpd;
    }

    @GetMapping("api/journey")
    public String getJourney(Model model){
        if(map1){
            map1 = true;
            model.addAttribute("map_1", map1);
        }
        if(map2){
            map2 = true;
            model.addAttribute("map_2", map2);
        }
        if(map3){
            map3 = true;
            model.addAttribute("map_3", map3);
        }
        return "view/viewJourney";
    }

    @GetMapping("api/use-skill/{index}")
    public String useSkill(@PathVariable int index, @RequestParam(required = false) Double enemyHp, RedirectAttributes redirectAttributes,
                           @RequestParam(required = false) Integer damageDealt, @RequestParam(required = false) int battle, Model model) {
        Player players = gameService.getPlayer();
        List<Inventory> inventory = gameService.getInventoryWherePlayerOwned();
        int manaUsed;
        int atkUpCount = 0;

        Player playerNew = new Player();
        playerNew.setAtk(getTotalAtk(players.getAtk(), inventory));
        playerNew.setDef(getTotalDef(players.getDef(), inventory));
        playerNew.setSpd(getTotalSpd(players.getSpd(), inventory));

        for(int i = 0; i < inventory.size(); i++){
            atkUpCount += inventory.get(i).getAtkBoost();
        }

        if(index == 0){
            damageDealt = 30 * (playerNew.getAtk() + atkUpCount);
            manaUsed = 15 - playerNew.getSpd() * 2;
            enemyHp = bossHpNow - damageDealt;
            bossHpNow = enemyHp;
        }else if(index == 1){
            damageDealt = 70 * (playerNew.getAtk() + atkUpCount);
            manaUsed = 60 - playerNew.getSpd() * 2;
            enemyHp = bossHpNow - damageDealt;
            bossHpNow = enemyHp;
        }else if(index == 2){
            damageDealt = 190 * (playerNew.getAtk() + atkUpCount);
            manaUsed = 230 - playerNew.getSpd() * 2;
            enemyHp = bossHpNow - damageDealt;
            bossHpNow = enemyHp;
        }else{
            playerNew.setAtk(playerNew.getAtk() * 6);
            damageDealt = 230 * (playerNew.getAtk());
            manaUsed = 300;
            enemyHp = bossHpNow - damageDealt;
            bossHpNow = enemyHp;
        }



        if(bossHpNow <= 0){
            bossHpNow = 0.0;
            if(battle == 1 || map1){
                map1 = true;
                model.addAttribute("map_1", map1);
            }
            if(battle == 2 || map2){
                map2 = true;
                model.addAttribute("map_2", map2);
            }
            if(battle == 3 || map3){
                map3 = true;
                model.addAttribute("map_3", map3);
            }

            PlayerOwnedStatus playerOwnedStatus = new PlayerOwnedStatus();
            playerOwnedStatus.setPlayers(players);
            Random rd = new Random();
            int random = rd.nextInt(gameService.getAllInventory().size());
            Inventory inventory1 = gameService.getAllInventory().get(random);
            playerOwnedStatus.setInventories(inventory1);

            boolean a = gameService.saveStatus(playerOwnedStatus);
            if(a){
                redirectAttributes.addFlashAttribute("modalSet", a);
                redirectAttributes.addFlashAttribute("itemGet", inventory1);
                redirectAttributes.addFlashAttribute("itemGetName", inventory1.getName());
            }


            return "redirect:/api/journey";
        }

        if(skillSet.size() == 0){
            setUp();
        }


        model.addAttribute("enemyHp", enemyHp);
        model.addAttribute("playerLvl", getPlayerLevel(players));
        redirectAttributes.addFlashAttribute("players", playerNew);

        model.addAttribute("skillSet", skillSet);
        redirectAttributes.addFlashAttribute("damageDealt", damageDealt);
        redirectAttributes.addFlashAttribute("manaUsed", manaUsed);
        double dmgTook = getEnemyDamage(battle);
        redirectAttributes.addFlashAttribute("damageTook", dmgTook);

        if (currentHp == null) {
            int playerBaseHp =  (players.getAtk() + players.getDef() + players.getSpd()) * 6;
            currentHp = playerBaseHp;
        }
        currentHp = currentHp - (int) dmgTook;

        if (currentHp < 0){
            currentHp = 0;
            bossHpNow = null;
            return "redirect:/api/journey";
        }

        redirectAttributes.addFlashAttribute("playerHp", currentHp);


        return "redirect:/api/game/" + battle;
    }
}
