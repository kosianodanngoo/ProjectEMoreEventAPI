package io.github.kosianodangoo.projectemoreeventapi.mixin;

import io.github.kosianodangoo.projectemoreeventapi.event.PlayerEmcChangeEvent;
import moze_intel.projecte.api.capabilities.IKnowledgeProvider;
import moze_intel.projecte.impl.capability.KnowledgeImpl;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.MinecraftForge;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.math.BigInteger;

@Mixin(value = KnowledgeImpl.DefaultImpl.class, remap = false)
public abstract class KnowledgeImpl$DefaultImplMixin implements IKnowledgeProvider {
    @Shadow @Final private @Nullable Player player;

    @ModifyVariable(method = "setEmc", at = @At("HEAD"), ordinal = 0, argsOnly = true)
    public BigInteger setEmcInject(BigInteger newEmc) {
        if (player != null && player.level().isClientSide)
            return newEmc;
        PlayerEmcChangeEvent event = new PlayerEmcChangeEvent(newEmc, this.getEmc(), this);
        return MinecraftForge.EVENT_BUS.post(event) ? this.getEmc() : event.getNewEmc();
    }
}
