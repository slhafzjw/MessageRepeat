package plugin.listener;

import cn.hutool.core.util.StrUtil;
import net.mamoe.mirai.event.EventHandler;
import net.mamoe.mirai.event.SimpleListenerHost;
import net.mamoe.mirai.event.events.GroupMessageEvent;
import net.mamoe.mirai.message.code.MiraiCode;
import net.mamoe.mirai.message.data.*;
import plugin.constant.MiraiConstant;

import java.util.Arrays;
import java.util.HashMap;

import static plugin.App.logger;

/**
 * @author SLHAF
 */
public class GroupMessageListener extends SimpleListenerHost {

    private static HashMap<Long,String> groupMessagesLast = new HashMap<>();
    private static HashMap<Long,String> groupMessagesUsed = new HashMap<>();

    @EventHandler
    public void onGroupMessage(GroupMessageEvent event){
        String message = event.getMessage().serializeToMiraiCode();
        Long groupId = event.getGroup().getId();
        //检查Last中是否存在当前群聊对应消息，如果没有则添加至Last
        if ((!groupMessagesLast.containsKey(groupId)) || groupMessagesLast.get(groupId) == null){
            groupMessagesLast.put(groupId,message);
            return;
        }
        //如果存在，则检查是否一致&&last与used是否相等，若一致，则发送，并将当前message存到Used中
//        if (StrUtil.similar(message,groupMessagesLast.get(groupId)) > MiraiConstant.SIMILAR){
        if(isSame(message,groupMessagesLast.get(groupId))){
//            if (!groupMessagesUsed.containsKey(groupId)||(StrUtil.similar(groupMessagesLast.get(groupId),groupMessagesUsed.get(groupId)) <= MiraiConstant.SIMILAR)){
            if(!groupMessagesUsed.containsKey(groupId) || !isSame(groupMessagesLast.get(groupId),groupMessagesUsed.get(groupId))){
                //检查是否包含复杂信息
                MessageChainBuilder messageToSend = new MessageChainBuilder();
                MessageChain chain = MiraiCode.deserializeMiraiCode(message);
                for (SingleMessage singleMessage : chain) {
                    messageToSend.append(singleMessage);
                }
                event.getGroup().sendMessage(messageToSend.build());
                groupMessagesUsed.put(groupId,message);
            }
        }else {
            groupMessagesLast.put(groupId,message);
        }

    }

    private static boolean isSame(String msg1,String msg2){
        MessageChain chain1 = MiraiCode.deserializeMiraiCode(msg1);
        MessageChain chain2 = MiraiCode.deserializeMiraiCode(msg2);
//        MessageChainBuilder chainBuilder1 = new MessageChainBuilder();
//        MessageChainBuilder chainBuilder2 = new MessageChainBuilder();
//        for (SingleMessage singleMessage : chain1) {
//            chainBuilder1.append(singleMessage);
//        }
//        for (SingleMessage singleMessage : chain2) {
//            chainBuilder2.append(singleMessage);
//        }
//        System.out.println(chainBuilder1.build());
//        System.out.println(chainBuilder2.build());
//        return chainBuilder1.build().equals(chainBuilder2.build());
        if (chain1.size() != chain2.size()) {
            return false;
        }
        for (int i = 0; i < chain1.size(); i++) {
            if (chain1.get(i) instanceof Image image1&& chain2.get(i) instanceof Image image2) {
                if (StrUtil.similar(image1.getImageId(),image2.getImageId()) < MiraiConstant.SIMILAR){
                    return false;
                }
            }else {
                if (!chain1.get(i).equals(chain2.get(i))) {
                    return false;
                }
            }

        }
        return true;
    }


}
