package io.github.kosianodangoo.projectemoreeventapi.event;

import moze_intel.projecte.api.capabilities.IKnowledgeProvider;
import net.minecraftforge.eventbus.api.Event;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.math.BigInteger;

public class PlayerEmcChangeEvent extends Event {
    private BigInteger newEmc;
    private final BigInteger oldEmc;
    private final IKnowledgeProvider knowledgeProvider;

    public PlayerEmcChangeEvent(@NotNull BigInteger newEmc, @NotNull BigInteger oldEmc, @Nullable IKnowledgeProvider knowledgeProvider) {
        this.newEmc = newEmc;
        this.oldEmc = oldEmc;
        this.knowledgeProvider = knowledgeProvider;
    }

    @NotNull
    public BigInteger getNewEmc() {
        return newEmc;
    }

    public void setNewEmc(@NotNull BigInteger emc) {
        this.newEmc = emc;
    }

    @NotNull
    public BigInteger getOldEmc() {
        return this.oldEmc;
    }

    @Nullable
    public IKnowledgeProvider getKnowledgeProvider() {
        return this.knowledgeProvider;
    }
}
