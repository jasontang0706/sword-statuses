package formerr.bupu.net.client.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import formerr.bupu.net.client.SwordTintState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.PlayerItemInHandLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(PlayerItemInHandLayer.class)
public class PlayerSwordMixin {
    @WrapMethod(method = "submitArmWithItem(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lnet/minecraft/client/renderer/item/ItemStackRenderState;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/HumanoidArm;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V")
    private void bupu$markOwnPlayer(AvatarRenderState state, ItemStackRenderState item,
            ItemStack stack, HumanoidArm arm, PoseStack pose,
            SubmitNodeCollector collector, int light, Operation<Void> original) {
        var player = Minecraft.getInstance().player;
        SwordTintState.renderingOwnPlayer = player != null && state.id == player.getId();
        try {
            original.call(state, item, stack, arm, pose, collector, light);
        } finally {
            SwordTintState.renderingOwnPlayer = false;
        }
    }
}