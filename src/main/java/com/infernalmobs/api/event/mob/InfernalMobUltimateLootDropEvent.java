package com.infernalmobs.api.event.mob;

import com.infernalmobs.api.InfernalMobHandle;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * 本次死亡掉落处理完成后，为已生成到世界的每笔终极战利品同步触发。
 *
 * <p>数量取自落地时的物品实体。击杀玩家是此笔掉落的归属玩家，拾取由游戏另行处理。</p>
 */
public final class InfernalMobUltimateLootDropEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();

    private final InfernalMobHandle handle;
    private final Player killer;
    private final String lootId;
    private final String itemId;
    private final int amount;
    private final boolean compensation;

    public InfernalMobUltimateLootDropEvent(InfernalMobHandle handle, Player killer,
                                            String lootId, String itemId,
                                            int amount, boolean compensation) {
        this.handle = Objects.requireNonNull(handle, "炒鸡怪句柄不能为空");
        this.killer = Objects.requireNonNull(killer, "击杀玩家不能为空");
        this.lootId = Objects.requireNonNull(lootId, "终极战利品规则 ID 不能为空");
        this.itemId = Objects.requireNonNull(itemId, "终极战利品物品 ID 不能为空");
        if (amount <= 0) throw new IllegalArgumentException("终极战利品数量必须大于 0");
        this.amount = amount;
        this.compensation = compensation;
    }

    public @NotNull LivingEntity getEntity() { return handle.getEntity(); }
    public @NotNull InfernalMobHandle getHandle() { return handle; }
    public @NotNull Player getKiller() { return killer; }
    public int getLevel() { return handle.getLevel(); }
    public @NotNull String getLootId() { return lootId; }
    public @NotNull String getItemId() { return itemId; }
    public int getAmount() { return amount; }
    public boolean isCompensation() { return compensation; }

    @Override
    public @NotNull HandlerList getHandlers() { return HANDLERS; }
    public static HandlerList getHandlerList() { return HANDLERS; }
}
