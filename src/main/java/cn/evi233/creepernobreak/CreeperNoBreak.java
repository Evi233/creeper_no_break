package cn.evi233.creepernobreak;

import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class CreeperNoBreak extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getLogger().info("CreeperNoBreak 插件已启用!");
        getServer().getPluginManager().registerEvents(this, this);
        
        saveDefaultConfig();
    }

    @Override
    public void onDisable() {
        getLogger().info("CreeperNoBreak 插件已禁用!");
    }

    @EventHandler
    public void onEntityExplode(EntityExplodeEvent event) {
        // 检查是否是苦力怕爆炸
        if (event.getEntityType() == EntityType.CREEPER) {
            // 阻止苦力怕破坏方块
            event.blockList().clear();
            
            // 可选：保留爆炸效果（声音、粒子等）
            if (getConfig().getBoolean("keep-explosion-effects", true)) {
                event.getLocation().getWorld().createExplosion(
                    event.getLocation(), 
                    0.0f, // 爆炸威力设为0，不破坏方块
                    false, // 不引起火灾
                    false  // 不破坏方块
                );
            }
            
            getLogger().fine("阻止了苦力怕爆炸破坏方块");
        }
        // 其他实体（TNT、悦灵等）的爆炸不受影响
    }
}