package plugin.listener;

import net.mamoe.mirai.event.EventHandler;
import net.mamoe.mirai.event.SimpleListenerHost;
import net.mamoe.mirai.event.events.GroupMessageEvent;
import plugin.util.ConfigUtil;

import java.io.IOException;

import static plugin.App.logger;

/**
 * @author SLHAF
 */
public class OwnerMessageListener extends SimpleListenerHost {

    @EventHandler
    public void onGroupMessage(GroupMessageEvent event) throws IOException {
        String message = event.getMessage().contentToString().substring("/mr ".length());
        String response = switch (message){
            case "闭嘴" -> ConfigUtil.add(event.getGroup().getId());
            case "说话" -> ConfigUtil.remove(event.getGroup().getId());
            default -> "啊？";
        };

        event.getGroup().sendMessage(response);
    }
}
