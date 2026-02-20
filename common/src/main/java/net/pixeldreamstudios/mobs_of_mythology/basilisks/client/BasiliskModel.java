package net.pixeldreamstudios.mobs_of_mythology.basilisks.client;

import mod.azure.azurelib.common.api.client.model.GeoModel;
import mod.azure.azurelib.common.internal.client.model.data.EntityModelData;
import mod.azure.azurelib.common.internal.common.constant.DataTickets;
import mod.azure.azurelib.core.animatable.model.CoreGeoBone;
import mod.azure.azurelib.core.animation.AnimationState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.MythBasilisks;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.entity.BasiliskEntity;

public class BasiliskModel extends GeoModel<BasiliskEntity> {

    @Override
    public ResourceLocation getModelResource(BasiliskEntity object) {
        return ResourceLocation.fromNamespaceAndPath(MythBasilisks.MOD_ID, "geo/entity/basilisk.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(BasiliskEntity object) {
        return ResourceLocation.fromNamespaceAndPath(MythBasilisks.MOD_ID, "textures/entity/basilisk.png");
    }

    @Override
    public ResourceLocation getAnimationResource(BasiliskEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MythBasilisks.MOD_ID, "animations/entity/basilisk.animation.json");
    }

    @Override
    public void setCustomAnimations(BasiliskEntity animatable, long instanceId, AnimationState<BasiliskEntity> animationState) {
        CoreGeoBone head = getAnimationProcessor().getBone("head");

        if (head != null) {
            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(entityData.headPitch() * Mth.DEG_TO_RAD);
            head.setRotY(entityData.netHeadYaw() * Mth.DEG_TO_RAD);
        }
    }
}
