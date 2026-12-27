package formerr.bupu.net.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStackRenderState.LayerRenderState.class)
public class SwordTintMixin {
    @WrapOperation(method = "submit", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILnet/minecraft/client/resources/model/geometry/ItemQuads;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"))
    private void bupu$tintSword(SubmitNodeCollector collector, PoseStack pose,
            ItemDisplayContext context, int light, int overlay, int outline,
            int[] tints, ItemQuads quads, ItemStackRenderState.FoilType foil,
            Operation<Void> original) {
        var player = Minecraft.getInstance().player;
        if (player != null && context.firstPerson()) {
            var mainContext = player.getMainArm() == HumanoidArm.RIGHT
                ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND
                : ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
            if (context == mainContext && player.getMainHandItem().is(ItemTags.SWORDS)) {
                boolean ready = player.getAttackStrengthScale(0.5f) > 0.9f;
                tints = new int[] { ready ? 0xFF55FF55 : 0xFFFF5555 };
            }
        }
        original.call(collector, pose, context, light, overlay, outline, tints, quads, foil);
    }
}
