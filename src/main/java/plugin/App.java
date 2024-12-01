package plugin;

import net.mamoe.mirai.console.plugin.jvm.JavaPlugin;
import net.mamoe.mirai.console.plugin.jvm.JvmPluginDescriptionBuilder;
import net.mamoe.mirai.event.GlobalEventChannel;
import net.mamoe.mirai.event.events.GroupMessageEvent;
import net.mamoe.mirai.utils.MiraiLogger;
import plugin.config.Config;
import plugin.listener.GroupMessageListener;
import plugin.listener.OwnerMessageListener;
import plugin.util.ConfigUtil;

import java.io.IOException;


/**
 * @author SLHAF
 */
public final class App extends JavaPlugin {
    public static final App INSTANCE = new App();
    private static final String PLUGIN_NAME = "MessageRepeat";
    public static MiraiLogger logger;

    private App() {
        super(new JvmPluginDescriptionBuilder("com.plugin." + PLUGIN_NAME, "0.1.0")
                .name(PLUGIN_NAME)
                .author("SLHAF")

                .build());
    }


    private static Config config;

    @Override
    public void onEnable() {
        getLogger().info(PLUGIN_NAME + " loaded!");
        logger = getLogger();
        try {
            ConfigUtil.load();
            config = ConfigUtil.getConfig();
            logger.info(config.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        //群聊监听
        GlobalEventChannel.INSTANCE
                .filterIsInstance(GroupMessageEvent.class)
                .filter(event -> !config.getBlacklistGroupIds().contains(event.getGroup().getId()) && !event.getMessage().contentToString().startsWith("/mr "))
                .registerListenerHost(new GroupMessageListener());

        //所有者监听
        GlobalEventChannel.INSTANCE
                .filterIsInstance(GroupMessageEvent.class)
                .filter(event -> config.getOwner() == event.getSender().getId() && event.getMessage().contentToString().startsWith("/mr "))
                .registerListenerHost(new OwnerMessageListener());

    }

    @Override
    public void onDisable() {
        getLogger().info(PLUGIN_NAME + " disabled!");
    }
}