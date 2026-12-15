package com.pigcrown;

import net.minecraft.client.model.*;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PigEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.PigEntity;
import net.minecraft.util.Identifier;

public class CrownFeature extends FeatureRenderer<PigEntity, PigEntityModel<PigEntity>> {
    private static final Identifier GOLD = new Identifier("minecraft", "textures/block/gold_block.png");
    private final ModelPart crown = build();

    public CrownFeature(FeatureRendererContext<PigEntity, PigEntityModel<PigEntity>> context) {
        super(context);
    }

    private static ModelPart build() {
        ModelData data = new ModelData();
        ModelPartBuilder b = ModelPartBuilder.create().uv(0, 0)
                .cuboid(-3, -6, -7, 6, 2, 1)   // front band
                .cuboid(-3, -6, -2, 6, 2, 1)   // back band
                .cuboid(-3, -6, -6, 1, 2, 4)   // left band
                .cuboid(2, -6, -6, 1, 2, 4)    // right band
                .cuboid(-3, -8, -7, 1, 2, 1)   // points
                .cuboid(-0.5f, -8, -7, 1, 2, 1)
                .cuboid(2, -8, -7, 1, 2, 1)
                .cuboid(-3, -8, -2, 1, 2, 1)
                .cuboid(-0.5f, -8, -2, 1, 2, 1)
                .cuboid(2, -8, -2, 1, 2, 1);
        data.getRoot().addChild("crown", b, ModelTransform.NONE);
        return TexturedModelData.of(data, 16, 16).createModel();
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertices, int light, PigEntity pig,
            float limbAngle, float limbDistance, float tickDelta, float age, float headYaw, float headPitch) {
        if (pig.isInvisible() || pig.isBaby() || !PigCrown.isTechnoblade(pig)) return;
        matrices.push();
        getContextModel().head.rotate(matrices); // crown follows the head
        crown.render(matrices, vertices.getBuffer(RenderLayer.getEntityCutoutNoCull(GOLD)),
                light, OverlayTexture.DEFAULT_UV);
        matrices.pop();
    }
}
