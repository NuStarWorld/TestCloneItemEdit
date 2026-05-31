package top.nustar.nukkit.testcloneitemedit.core;

import cn.nukkit.Player;
import cn.nukkit.command.Command;
import cn.nukkit.command.CommandExecutor;
import cn.nukkit.command.CommandSender;
import cn.nukkit.item.Item;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author NuStar
 * @since 2026/5/31 23:53
 */
public class TestCommand implements CommandExecutor {

    /**
     * 执行测试克隆物品命令。
     */
    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String label, String[] args) {
        if (!commandSender.isPlayer()) {
            commandSender.sendMessage("该命令只能由玩家执行");
            return false;
        }

        Player player = (Player) commandSender;
        // if ItemLore as ["abc"]
        Item itemInHand = player.getInventory().getItemInHand();

        // message: "before: [abc]"
        player.sendMessage("before: " + Arrays.toString(itemInHand.getLore()));

        Item item = itemInHand.clone();
        item.setLore("newLore");

        // message: "after original: [newLore]"
        // message: "after clone: [newLore]"
        player.sendMessage("after original: " + Arrays.toString(itemInHand.getLore()));
        player.sendMessage("after clone: " + Arrays.toString(item.getLore()));

        Item newClone = itemInHand.clone();
        List<String> lore = new ArrayList<>(Arrays.asList(newClone.getLore()));
        lore.add("newLore1");
        newClone.setLore(lore.toArray(new String[0]));
        player.getInventory().setItemInHand(newClone);
        // message: "after new clone: [newLore, newLore1]"
        player.sendMessage("after new clone: " + Arrays.toString(newClone.getLore()));

        return true;
    }
}
