package net.kakos1220.oldchunkborders.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.kakos1220.oldchunkborders.config.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.debug.ChunkBorderRenderer;
import net.minecraft.core.SectionPos;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.util.ARGB;
import net.minecraft.util.debug.DebugValueAccess;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

@Environment(EnvType.CLIENT)
public class MyChunkBorderRenderer extends ChunkBorderRenderer {
    private static final float THICK_WIDTH = 4.0F;
    private static final float THIN_WIDTH = 1.0F;
    private final Minecraft mc;
    private static final int CELL_BORDER = ARGB.color(255, 0, 155, 155);
    private static final int YELLOW = ARGB.color(255, 255, 255, 0);
    private static final int MAJOR_LINES = ARGB.colorFromFloat(1.0F, 0.25F, 0.25F, 1.0F);

    public MyChunkBorderRenderer(Minecraft minecraft) {
        super(minecraft);
        this.mc = minecraft;
    }

    public void emitGizmos(double d, double e, double f, DebugValueAccess debugValueAccess, Frustum frustum, float g) {
        if (ModConfig.getConfig().isOldChunkBordersEnabled()) {
            Entity entity = this.mc.getCameraEntity();
            float h = (float) this.mc.level.getMinY();
            float i = (float) (this.mc.level.getMaxY() + 1);
            SectionPos sectionPos = SectionPos.of(entity.blockPosition());
            double j = (double) sectionPos.minBlockX();
            double k = (double) sectionPos.minBlockZ();

            for (int l = -16; l <= 32; l += 16) {
                for (int m = -16; m <= 32; m += 16) {
                    Gizmos.line(new Vec3(j + (double) l, (double) h, k + (double) m), new Vec3(j + (double) l, (double) i, k + (double) m), ARGB.colorFromFloat(0.5F, 1.0F, 0.0F, 0.0F), 1.5F);
                }
            }

            for (int l = 2; l < 16; l += 2) {
                int m = l % 4 == 0 ? CELL_BORDER : YELLOW;
                Gizmos.line(new Vec3(j + (double) l, (double) h, k), new Vec3(j + (double) l, (double) i, k), m, 1.5F);
                Gizmos.line(new Vec3(j + (double) l, (double) h, k + (double) 16.0F), new Vec3(j + (double) l, (double) i, k + (double) 16.0F), m, 1.5F);
            }

            for (int l = 2; l < 16; l += 2) {
                int m = l % 4 == 0 ? CELL_BORDER : YELLOW;
                Gizmos.line(new Vec3(j, (double) h, k + (double) l), new Vec3(j, (double) i, k + (double) l), m, 1.5F);
                Gizmos.line(new Vec3(j + (double) 16.0F, (double) h, k + (double) l), new Vec3(j + (double) 16.0F, (double) i, k + (double) l), m, 1.5F);
            }

            for (int l = this.mc.level.getMinY(); l <= this.mc.level.getMaxY() + 1; l += 2) {
                float n = (float) l;
                int o = l % 8 == 0 ? CELL_BORDER : YELLOW;
                Gizmos.line(new Vec3(j, (double) n, k), new Vec3(j, (double) n, k + (double) 16.0F), o, 1.5F);
                Gizmos.line(new Vec3(j, (double) n, k + (double) 16.0F), new Vec3(j + (double) 16.0F, (double) n, k + (double) 16.0F), o, 1.5F);
                Gizmos.line(new Vec3(j + (double) 16.0F, (double) n, k + (double) 16.0F), new Vec3(j + (double) 16.0F, (double) n, k), o, 1.5F);
                Gizmos.line(new Vec3(j + (double) 16.0F, (double) n, k), new Vec3(j, (double) n, k), o, 1.5F);
            }

            for (int l = 0; l <= 16; l += 16) {
                for (int m = 0; m <= 16; m += 16) {
                    Gizmos.line(new Vec3(j + (double) l, (double) h, k + (double) m), new Vec3(j + (double) l, (double) i, k + (double) m), MAJOR_LINES, 1.5F);
                }
            }

            for (int l = this.mc.level.getMinY(); l <= this.mc.level.getMaxY() + 1; l += 16) {
                Gizmos.line(new Vec3(j, (double) l, k), new Vec3(j, (double) l, k + (double) 16.0F), MAJOR_LINES, 1.5F);
                Gizmos.line(new Vec3(j, (double) l, k + (double) 16.0F), new Vec3(j + (double) 16.0F, (double) l, k + (double) 16.0F), MAJOR_LINES, 1.5F);
                Gizmos.line(new Vec3(j + (double) 16.0F, (double) l, k + (double) 16.0F), new Vec3(j + (double) 16.0F, (double) l, k), MAJOR_LINES, 1.5F);
                Gizmos.line(new Vec3(j + (double) 16.0F, (double) l, k), new Vec3(j, (double) l, k), MAJOR_LINES, 1.5F);
            }
        } else {
            Entity entity = this.mc.getCameraEntity();
            float h = (float)this.mc.level.getMinY();
            float i = (float)(this.mc.level.getMaxY() + 1);
            SectionPos sectionPos = SectionPos.of(entity.blockPosition());
            double j = (double)sectionPos.minBlockX();
            double k = (double)sectionPos.minBlockZ();

            for(int l = -16; l <= 32; l += 16) {
                for(int m = -16; m <= 32; m += 16) {
                    Gizmos.line(new Vec3(j + (double)l, (double)h, k + (double)m), new Vec3(j + (double)l, (double)i, k + (double)m), ARGB.colorFromFloat(0.5F, 1.0F, 0.0F, 0.0F), 4.0F);
                }
            }

            for(int l = 2; l < 16; l += 2) {
                int m = l % 4 == 0 ? CELL_BORDER : YELLOW;
                Gizmos.line(new Vec3(j + (double)l, (double)h, k), new Vec3(j + (double)l, (double)i, k), m, 1.0F);
                Gizmos.line(new Vec3(j + (double)l, (double)h, k + (double)16.0F), new Vec3(j + (double)l, (double)i, k + (double)16.0F), m, 1.0F);
            }

            for(int l = 2; l < 16; l += 2) {
                int m = l % 4 == 0 ? CELL_BORDER : YELLOW;
                Gizmos.line(new Vec3(j, (double)h, k + (double)l), new Vec3(j, (double)i, k + (double)l), m, 1.0F);
                Gizmos.line(new Vec3(j + (double)16.0F, (double)h, k + (double)l), new Vec3(j + (double)16.0F, (double)i, k + (double)l), m, 1.0F);
            }

            for(int l = this.mc.level.getMinY(); l <= this.mc.level.getMaxY() + 1; l += 2) {
                float n = (float)l;
                int o = l % 8 == 0 ? CELL_BORDER : YELLOW;
                Gizmos.line(new Vec3(j, (double)n, k), new Vec3(j, (double)n, k + (double)16.0F), o, 1.0F);
                Gizmos.line(new Vec3(j, (double)n, k + (double)16.0F), new Vec3(j + (double)16.0F, (double)n, k + (double)16.0F), o, 1.0F);
                Gizmos.line(new Vec3(j + (double)16.0F, (double)n, k + (double)16.0F), new Vec3(j + (double)16.0F, (double)n, k), o, 1.0F);
                Gizmos.line(new Vec3(j + (double)16.0F, (double)n, k), new Vec3(j, (double)n, k), o, 1.0F);
            }

            for(int l = 0; l <= 16; l += 16) {
                for(int m = 0; m <= 16; m += 16) {
                    Gizmos.line(new Vec3(j + (double)l, (double)h, k + (double)m), new Vec3(j + (double)l, (double)i, k + (double)m), MAJOR_LINES, 4.0F);
                }
            }

            Gizmos.cuboid(new AABB((double)sectionPos.minBlockX(), (double)sectionPos.minBlockY(), (double)sectionPos.minBlockZ(), (double)(sectionPos.maxBlockX() + 1), (double)(sectionPos.maxBlockY() + 1), (double)(sectionPos.maxBlockZ() + 1)), GizmoStyle.stroke(MAJOR_LINES, 1.0F)).setAlwaysOnTop();

            for(int l = this.mc.level.getMinY(); l <= this.mc.level.getMaxY() + 1; l += 16) {
                Gizmos.line(new Vec3(j, (double)l, k), new Vec3(j, (double)l, k + (double)16.0F), MAJOR_LINES, 4.0F);
                Gizmos.line(new Vec3(j, (double)l, k + (double)16.0F), new Vec3(j + (double)16.0F, (double)l, k + (double)16.0F), MAJOR_LINES, 4.0F);
                Gizmos.line(new Vec3(j + (double)16.0F, (double)l, k + (double)16.0F), new Vec3(j + (double)16.0F, (double)l, k), MAJOR_LINES, 4.0F);
                Gizmos.line(new Vec3(j + (double)16.0F, (double)l, k), new Vec3(j, (double)l, k), MAJOR_LINES, 4.0F);
            }
        }
    }
}