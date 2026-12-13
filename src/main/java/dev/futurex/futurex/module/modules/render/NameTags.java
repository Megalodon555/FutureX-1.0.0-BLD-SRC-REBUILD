package dev.futurex.futurex.module.modules.render;

import dev.futurex.futurex.managers.GearManager;
import dev.futurex.futurex.managers.social.enemy.EnemyManager;
import dev.futurex.futurex.managers.social.friend.FriendManager;
import dev.futurex.futurex.mixin.MixinInterface;
import dev.futurex.futurex.module.Module;
import dev.futurex.futurex.setting.checkbox.Checkbox;
import dev.futurex.futurex.setting.checkbox.SubCheckbox;
import dev.futurex.futurex.setting.color.ColorPicker;
import dev.futurex.futurex.setting.slider.Slider;
import dev.futurex.futurex.util.client.MathUtil;
import dev.futurex.futurex.util.combat.EnemyUtil;
import dev.futurex.futurex.util.render.FontUtil;
import dev.futurex.futurex.util.render.RenderUtil;
import dev.futurex.futurex.util.world.EntityUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class NameTags extends Module {
   public static Checkbox health = new Checkbox("Health", true);
   public static Checkbox ping = new Checkbox("Ping", true);
   public static Checkbox gamemode = new Checkbox("GameMode", false);
   public static Checkbox totemPops = new Checkbox("Totem Pops", false);
   public static Checkbox armor = new Checkbox("Armor", true);
   public static Checkbox durability = new Checkbox("Durability", true);
   public static Checkbox mainhand = new Checkbox("Mainhand", true);
   public static SubCheckbox itemName = new SubCheckbox(mainhand, "Item Name", false);
   public static Checkbox offhand = new Checkbox("Offhand", true);
   public static Checkbox enchants = new Checkbox("Enchants", true);
   public static Checkbox exp = new Checkbox("EXP", false);
   public static Checkbox onlyInViewFrustrum = new Checkbox("View Frustrum", false);
   public static Slider scale = new Slider("Scale", 0.0, 2.0, 10.0, 1);
   public static Checkbox scaleByDistance = new Checkbox("Scale By Distance", false);
   public static Checkbox background = new Checkbox("Background", true);
   public static ColorPicker colorPicker = new ColorPicker(background, "Color Picker", new Color(0, 0, 0, 70));

   public NameTags() {
      super("NameTags", Module.Category.RENDER, "Draws useful information at player's heads");
   }

   @Override
   public void setup() {
      this.addSetting(health);
      this.addSetting(ping);
      this.addSetting(gamemode);
      this.addSetting(totemPops);
      this.addSetting(armor);
      this.addSetting(durability);
      this.addSetting(mainhand);
      this.addSetting(offhand);
      this.addSetting(enchants);
      this.addSetting(exp);
      this.addSetting(onlyInViewFrustrum);
      this.addSetting(scale);
      this.addSetting(scaleByDistance);
      this.addSetting(background);
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent event) {
      if (!this.nullCheck()
         && MixinInterface.mc.field_71446_o != null
         && MixinInterface.mc.func_175598_ae() != null
         && MixinInterface.mc.func_175598_ae().field_78733_k != null) {
         List<EntityPlayer> nametagEntities = new ArrayList<>();
         MixinInterface.mc
            .field_71441_e
            .field_73010_i
            .stream()
            .filter(entity -> entity instanceof EntityPlayer && EntityUtil.isLiving(entity) && entity != MixinInterface.mc.func_175606_aa())
            .forEach(
               entityPlayer -> {
                  RenderUtil.camera
                     .func_78547_a(
                        MixinInterface.mc.func_175606_aa().field_70165_t,
                        MixinInterface.mc.func_175606_aa().field_70163_u,
                        MixinInterface.mc.func_175606_aa().field_70161_v
                     );
                  if (RenderUtil.camera.func_78546_a(entityPlayer.field_70121_D) || !onlyInViewFrustrum.getValue()) {
                     nametagEntities.add(entityPlayer);
                  }
               }
            );
         nametagEntities.stream().forEach(entityPlayer -> {
            Entity viewEntity = MixinInterface.mc.func_175606_aa();
            Vec3d nametagPosition = EntityUtil.interpolateEntityByTicks(entityPlayer, event.getPartialTicks());
            double x = nametagPosition.field_72450_a;
            double distance = nametagPosition.field_72448_b + 0.65;
            double z = nametagPosition.field_72449_c;
            double y = distance + (entityPlayer.func_70093_af() ? 0.0 : 0.08);
            nametagPosition = EntityUtil.interpolateEntityByTicks(viewEntity, event.getPartialTicks());
            double posX = viewEntity.field_70165_t;
            double posY = viewEntity.field_70163_u;
            double posZ = viewEntity.field_70161_v;
            viewEntity.field_70165_t = nametagPosition.field_72450_a;
            viewEntity.field_70163_u = nametagPosition.field_72448_b;
            viewEntity.field_70161_v = nametagPosition.field_72449_c;
            double distanceScale = scale.getValue();
            if (distance > 0.0 && scaleByDistance.getValue()) {
               distanceScale = 2.0 + scale.getValue() / 10.0 * distance;
            }

            String nameTag = this.generateNameTag(entityPlayer);
            float width = FontUtil.getStringWidth(nameTag) / 2.0F;
            float height = MixinInterface.mc.field_71466_p.field_78288_b;
            GlStateManager.func_179094_E();
            RenderHelper.func_74519_b();
            RenderUtil.drawNametag(nameTag, x, y, z, width, height, distanceScale, background.getValue());
            GlStateManager.func_179094_E();
            Iterator<ItemStack> armorStack = entityPlayer.func_184193_aE().iterator();
            ArrayList<ItemStack> stacks = new ArrayList<>();
            if (offhand.getValue()) {
               stacks.add(entityPlayer.func_184592_cb());
            }

            while (armorStack.hasNext()) {
               ItemStack stack = armorStack.next();
               if (!stack.func_190926_b() && armor.getValue()) {
                  stacks.add(stack);
               }
            }

            if (mainhand.getValue()) {
               stacks.add(entityPlayer.func_184614_ca());
            }

            Collections.reverse(stacks);
            int offset = stacks.size();
            int offsetScaled = -(8 * offset);
            if (exp.getValue()) {
               this.renderItemStack(entityPlayer, Items.field_151062_by.func_190903_i(), offsetScaled, -32, 0, true);
               offset++;
               offsetScaled += 16;
            }

            if (itemName.getValue()) {
               this.renderItemName(entityPlayer.func_184614_ca(), (int)(-width) / 2, -78);
            }

            for (ItemStack stack : stacks) {
               this.renderItemStack(entityPlayer, stack, offsetScaled, -32, 0, false);
               this.renderItemEnchantments(stack, offsetScaled, -62);
               offsetScaled += 16;
            }

            GlStateManager.func_179121_F();
            GlStateManager.func_179126_j();
            GlStateManager.func_179084_k();
            GlStateManager.func_179113_r();
            GlStateManager.func_179136_a(1.0F, 1500000.0F);
            GlStateManager.func_179121_F();
            MixinInterface.mc.func_175606_aa().field_70165_t = posX;
            MixinInterface.mc.func_175606_aa().field_70163_u = posY;
            MixinInterface.mc.func_175606_aa().field_70161_v = posZ;
         });
      }
   }

   public String getEnchantName(Enchantment enchantment, int translated) {
      if (enchants.getValue()) {
         if (enchantment.func_77316_c(translated).contains("Vanish")) {
            return TextFormatting.RED + "Van";
         } else if (enchantment.func_77316_c(translated).contains("Bind")) {
            return TextFormatting.RED + "Bind";
         } else {
            String substring = enchantment.func_77316_c(translated);
            int translation = translated > 1 ? 2 : 3;
            if (substring.length() > translation) {
               substring = substring.substring(0, translation);
            }

            StringBuilder builder = new StringBuilder();
            String finalString = builder.insert(0, substring.substring(0, 1).toUpperCase()).append(substring.substring(1)).toString();
            if (translated > 1) {
               finalString = new StringBuilder().insert(0, finalString).append(translated).toString();
            }

            return finalString;
         }
      } else {
         return "";
      }
   }

   public void renderItemName(ItemStack itemStack, int x, int y) {
      GlStateManager.func_179152_a(0.5F, 0.5F, 0.5F);
      FontUtil.drawString(itemStack.func_82833_r(), x * 2, y, -1);
      GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
   }

   public void renderItemEnchantments(ItemStack itemStack, int x, int y) {
      GlStateManager.func_179152_a(0.5F, 0.5F, 0.5F);
      Iterator<Enchantment> iterator2;
      Iterator<Enchantment> iterator = iterator2 = EnchantmentHelper.func_82781_a(itemStack).keySet().iterator();
      float durabilityScaled = (float)(itemStack.func_77958_k() - itemStack.func_77952_i()) / itemStack.func_77958_k() * 100.0F;
      int color = 2096896;
      if (durabilityScaled > 30.0F && durabilityScaled < 70.0F) {
         color = 16776960;
      } else if (durabilityScaled <= 30.0F) {
         color = 16711680;
      }

      if (durability.getValue() && (itemStack.func_77973_b() instanceof ItemArmor || itemStack.func_77973_b() instanceof ItemTool)) {
         GlStateManager.func_179097_i();
         FontUtil.drawString(new StringBuilder().insert(0, (int)durabilityScaled).append('%').toString(), x * 2, y - 8.0F, color);
         GlStateManager.func_179126_j();
      }

      if (enchants.getValue()) {
         while (iterator.hasNext()) {
            Enchantment enchantment;
            if ((enchantment = iterator2.next()) == null) {
               iterator = iterator2;
            } else {
               FontUtil.drawString(this.getEnchantName(enchantment, EnchantmentHelper.func_77506_a(enchantment, itemStack)), x * 2, y, -1);
               y += 8;
               iterator = iterator2;
            }
         }
      }

      if (itemStack.func_77973_b().equals(Items.field_151153_ao) && itemStack.func_77962_s()) {
         FontUtil.drawString(TextFormatting.DARK_RED + "God", x * 2, y, -1);
      }

      GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
   }

   public void renderItemStack(EntityPlayer entityPlayer, ItemStack itemStack, int x, int y, int scaled, boolean custom) {
      GlStateManager.func_179094_E();
      GlStateManager.func_179132_a(true);
      GlStateManager.func_179086_m(256);
      RenderHelper.func_74519_b();
      MixinInterface.mc.func_175599_af().field_77023_b = -150.0F;
      GlStateManager.func_179118_c();
      GlStateManager.func_179126_j();
      GlStateManager.func_179129_p();
      int scaledFinal = scaled > 4 ? (scaled - 4) * 8 / 2 : 0;
      MixinInterface.mc.func_175599_af().func_180450_b(itemStack, x, y + scaledFinal);
      if (custom) {
         MixinInterface.mc
            .field_71466_p
            .func_175063_a(
               GearManager.expMap.get(entityPlayer) == null ? String.valueOf(0) : String.valueOf(GearManager.expMap.get(entityPlayer)),
               x
                  + 17
                  - MixinInterface.mc
                     .field_71466_p
                     .func_78256_a(GearManager.expMap.get(entityPlayer) == null ? String.valueOf(0) : String.valueOf(GearManager.expMap.get(entityPlayer))),
               y + 9,
               16777215
            );
      } else {
         MixinInterface.mc.func_175599_af().func_175030_a(MixinInterface.mc.field_71466_p, itemStack, x, y + scaledFinal);
      }

      MixinInterface.mc.func_175599_af().field_77023_b = 0.0F;
      RenderHelper.func_74518_a();
      GlStateManager.func_179089_o();
      GlStateManager.func_179141_d();
      GlStateManager.func_179152_a(0.5F, 0.5F, 0.5F);
      GlStateManager.func_179097_i();
      GlStateManager.func_179126_j();
      GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
      GlStateManager.func_179121_F();
   }

   public String generateNameTag(EntityPlayer entityPlayer) {
      try {
         return this.generateName(entityPlayer)
            + this.generateGamemode(entityPlayer)
            + TextFormatting.RESET
            + this.generateTotemPops(entityPlayer)
            + this.getPingText(entityPlayer, MixinInterface.mc.func_147114_u().func_175102_a(entityPlayer.func_110124_au()).func_178853_c())
            + this.generatePing(entityPlayer)
            + this.getHealthText(EnemyUtil.getHealth(entityPlayer))
            + this.generateHealth(entityPlayer);
      } catch (Exception var3) {
         return "";
      }
   }

   public String generateName(EntityPlayer entityPlayer) {
      if (FriendManager.isFriend(entityPlayer.func_70005_c_())) {
         return TextFormatting.AQUA + entityPlayer.func_70005_c_() + TextFormatting.RESET;
      } else if (EnemyManager.isEnemy(entityPlayer.func_70005_c_())) {
         return TextFormatting.DARK_RED + entityPlayer.func_70005_c_() + TextFormatting.RESET;
      } else {
         return entityPlayer.func_70093_af() ? TextFormatting.GOLD + entityPlayer.func_70005_c_() + TextFormatting.RESET : entityPlayer.func_70005_c_();
      }
   }

   public String generateHealth(EntityPlayer entityPlayer) {
      return health.getValue() ? " " + MathUtil.roundAvoid(EnemyUtil.getHealth(entityPlayer), 1) : "";
   }

   public String generateGamemode(EntityPlayer entityPlayer) {
      if (gamemode.getValue()) {
         if (entityPlayer.func_184812_l_()) {
            return (FriendManager.isFriend(entityPlayer.func_70005_c_()) ? TextFormatting.AQUA : "") + " [C]";
         } else {
            return entityPlayer.func_175149_v()
               ? (FriendManager.isFriend(entityPlayer.func_70005_c_()) ? TextFormatting.AQUA : "") + " [I]"
               : (FriendManager.isFriend(entityPlayer.func_70005_c_()) ? TextFormatting.AQUA : "") + " [S]";
         }
      } else {
         return "";
      }
   }

   public String generatePing(EntityPlayer entityPlayer) {
      if (!MixinInterface.mc.func_71356_B()) {
         return ping.getValue() ? " " + MixinInterface.mc.func_147114_u().func_175102_a(entityPlayer.func_110124_au()).func_178853_c() + "ms" : "";
      } else {
         return ping.getValue() ? " -1 ms" : "";
      }
   }

   public String generateTotemPops(EntityPlayer entityPlayer) {
      if (totemPops.getValue()) {
         return GearManager.totemMap.containsKey(entityPlayer.func_70005_c_())
            ? (FriendManager.isFriend(entityPlayer.func_70005_c_()) ? TextFormatting.AQUA : TextFormatting.RESET)
               + " "
               + GearManager.totemMap.get(entityPlayer.func_70005_c_())
            : " 0";
      } else {
         return "";
      }
   }

   public TextFormatting getPingText(EntityPlayer entityPlayer, float ping) {
      if (FriendManager.isFriend(entityPlayer.func_70005_c_())) {
         return TextFormatting.AQUA;
      } else if (ping <= 20.0F) {
         return TextFormatting.DARK_GREEN;
      } else if (ping <= 50.0F) {
         return TextFormatting.GREEN;
      } else if (ping <= 90.0F) {
         return TextFormatting.YELLOW;
      } else {
         return ping <= 130.0F ? TextFormatting.GOLD : TextFormatting.RED;
      }
   }

   public TextFormatting getHealthText(float health) {
      if (health <= 4.0F) {
         return TextFormatting.RED;
      } else if (health <= 8.0F) {
         return TextFormatting.GOLD;
      } else if (health <= 12.0F) {
         return TextFormatting.YELLOW;
      } else {
         return health <= 16.0F ? TextFormatting.DARK_GREEN : TextFormatting.GREEN;
      }
   }
}
