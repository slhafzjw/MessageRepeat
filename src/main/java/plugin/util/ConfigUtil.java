package plugin.util;

import cn.hutool.core.bean.BeanUtil;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import plugin.config.Config;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;

import static plugin.App.logger;

/**
 * @author SLHAF
 */
public class ConfigUtil {

    private static Yaml yaml;
    private static final String CONFIG_PATH = "./config/com.plugin.MessageRepeat/config.yaml";
    private static Config config = new Config();


    private ConfigUtil() {
    }

    public static void load() throws IOException {
        //设置yaml
        DumperOptions dumperOptions = new DumperOptions();
        dumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        yaml = new Yaml(dumperOptions);
        //检查文件是否存在
        File file = new File(CONFIG_PATH);
        if (!file.exists()) {
            if (file.getParentFile().mkdirs()) {
                logger.info("创建配置文件目录");
            }
            if (file.createNewFile()) {
                logger.info("创建配置文件");
            }
            //写入模板黑名单群聊配置
            config.setOwner(123456789L);
            config.getBlacklistGroupIds().add(123456789L);
            config.getBlacklistGroupIds().add(987654321L);
            dump();
            logger.warning("请前往 " + CONFIG_PATH + "进行配置所有者");
            System.exit(0);
        } else {
            config = BeanUtil.toBean(yaml.load(new FileInputStream(CONFIG_PATH)), Config.class);
        }
        logger.info("配置加载完毕");
    }

    public static Config getConfig() {
        return config;
    }

    public static String add(Long groupId) throws IOException {
        if (config.getBlacklistGroupIds().add(groupId)) {
            dump();
            logger.info("MessageRepeat 屏蔽群聊: " + groupId);
            return "MessageRepeat 群聊: " + groupId + "已屏蔽";
        } else {
            return "群聊已屏蔽";
        }
    }

    public static String remove(Long groupId) throws IOException {
        if (config.getBlacklistGroupIds().remove(groupId)) {
            dump();
            logger.info("MessageRepeat 取消屏蔽群聊: " + groupId);
            return "MessageRepeat 群聊: " + groupId + "已取消屏蔽";
        } else {
            return "MessageRepeat 群聊未屏蔽";
        }
    }

    private static void dump() throws IOException {
        yaml.dump(BeanUtil.beanToMap(config), new FileWriter(CONFIG_PATH));
    }


}
