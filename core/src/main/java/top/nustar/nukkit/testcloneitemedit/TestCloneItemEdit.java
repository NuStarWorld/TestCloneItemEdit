package top.nustar.nukkit.testcloneitemedit;

import cn.nukkit.command.PluginIdentifiableCommand;
import cn.nukkit.command.PluginCommand;
import cn.nukkit.plugin.PluginBase;
import top.nustar.nukkit.testcloneitemedit.core.TestCommand;


public class TestCloneItemEdit extends PluginBase {

    public static TestCloneItemEdit INSTANCE;

    @Override
    public void onLoad() {

    }

    /**
     * 初始化插件命令。
     */
    @Override
    public void onEnable() {
        INSTANCE = this;
        PluginIdentifiableCommand command = getCommand("testclone");
        if (command == null) {
            getLogger().error("命令 testclone 未在 plugin.yml 中注册");
            return;
        }
        if (!(command instanceof PluginCommand)) {
            getLogger().error("命令 testclone 不是插件命令，无法绑定执行器");
            return;
        }
        ((PluginCommand<?>) command).setExecutor(new TestCommand());
    }

    /**
     * 重载插件配置。
     */
    public void reload() {
        reloadConfig();
    }

    @Override
    public void onDisable() {

    }
}
