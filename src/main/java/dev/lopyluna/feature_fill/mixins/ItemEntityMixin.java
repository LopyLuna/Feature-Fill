package dev.lopyluna.feature_fill.mixins;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TraceableEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin extends Entity implements TraceableEntity {
    @Shadow public abstract ItemStack getItem();

    @Unique private Player ff$followingPlayer;

    public ItemEntityMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "tick", at = @At(value = "TAIL"))
    public void tick(CallbackInfo ci) {
        if (this.getItem().onEntityItemUpdate((ItemEntity) (Object) this)) return;
        if (this.getItem().isEmpty()) return;
        if (this.tickCount % 20 == 1) ff$scanForEntities();
        if (this.ff$followingPlayer != null && (this.ff$followingPlayer.isSpectator() || this.ff$followingPlayer.isDeadOrDying())) this.ff$followingPlayer = null;
        if (this.ff$followingPlayer != null) {
            Vec3 vec3 = new Vec3(this.ff$followingPlayer.getX() - this.getX(), this.ff$followingPlayer.getY() + (double)this.ff$followingPlayer.getEyeHeight() / (double)2.0F - this.getY(), this.ff$followingPlayer.getZ() - this.getZ());
            double d0 = vec3.lengthSqr();
            if (d0 < (double)64.0F) {
                double d1 = (double)1.0F - Math.sqrt(d0) / (double)8.0F;
                this.setDeltaMovement(this.getDeltaMovement().add(vec3.normalize().scale(d1 * d1 * 0.0087)));
            }
        }
    }

    @Unique
    private void ff$scanForEntities() {
        if (this.ff$followingPlayer == null || this.ff$followingPlayer.distanceToSqr(this) > (double)64.0F) this.ff$followingPlayer = level().getNearestPlayer(this, 8);
    }
}
