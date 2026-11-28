package me.yozupi.command.impl;

import me.yozupi.command.MyCommand;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;

import java.util.Collections;
import java.util.List;

public class HelpCommand extends MyCommand {

    public HelpCommand() {
        super("help", "查看服务器命令帮助", "/help");
    }

    @Override
    protected boolean onCommand(CommandSender sender, String label, String[] args) {
        sender.sendMessage(
                ChatColor.YELLOW + "===========[命令帮助]===========",
                ChatColor.AQUA + "/spawn" + ChatColor.WHITE + " 回到主世界出生点",
                ChatColor.AQUA + "/nether" + ChatColor.WHITE + " 传送到地狱PVP场地",
                ChatColor.AQUA + "/clear" + ChatColor.WHITE + " 清理背包",
                ChatColor.AQUA + "/suicide" + ChatColor.WHITE + " 自杀",
                ChatColor.AQUA + "/rkit" + ChatColor.WHITE + " 传送到kit制作室",
                ChatColor.AQUA + "/kit create <Kit名称>" + ChatColor.WHITE + " 创建kit",
                ChatColor.AQUA + "/kit delete <Kit名称>" + ChatColor.WHITE + " 删除kit",
                ChatColor.AQUA + "/kit rename <原Kit名称> <新Kit名称>" + ChatColor.WHITE + " 重命名kit",
                ChatColor.AQUA + "/kit <Kit名称>" + ChatColor.WHITE + " 选择kit",
                ChatColor.YELLOW + "===========[命令帮助]==========="
        );
        return true;
    }

    @Override
    protected List<String> onTabComplete(CommandSender sender, String alias, String[] args) {
        return Collections.emptyList();
    }
}
