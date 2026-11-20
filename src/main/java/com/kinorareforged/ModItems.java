package com.kinorareforged;

import java.util.List;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, KinoraReforged.MOD_ID);

    public static final ArmorMaterial MANTYD_HELMET_MATERIAL = new ArmorMaterial() {
        @Override
        public int getDurabilityForType(ArmorItem.Type type) {
            return 0;
        }

        @Override
        public int getDefenseForType(ArmorItem.Type type) {
            return type == ArmorItem.Type.HELMET ? 4 : 0;
        }

        @Override
        public int getEnchantmentValue() {
            return 15;
        }

        @Override
        public SoundEvent getEquipSound() {
            return SoundEvents.ARMOR_EQUIP_TURTLE;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return Ingredient.EMPTY;
        }

        @Override
        public String getName() {
            return KinoraReforged.MOD_ID + ":mantydhelmet";
        }

        @Override
        public float getToughness() {
            return 2.0F;
        }

        @Override
        public float getKnockbackResistance() {
            return 0.1F;
        }
    };

    public static final RegistryObject<AncestralBagItem> ANCESTRAL_BAG = ITEMS.register("ancestral_bag", () -> new AncestralBagItem(epicStackProperties()));
    public static final RegistryObject<MantydFluteItem> MANTYD_FLUTE = ITEMS.register("mantyd_flute", () -> new MantydFluteItem(epicStackProperties()));
    public static final RegistryObject<MantydMedicineItem> MANTYD_MEDICINE = ITEMS.register("mantyd_medicine", () -> new MantydMedicineItem(epicStackProperties()));
    public static final RegistryObject<PlantationRuneItem> PLANTATION_RUNE = ITEMS.register("plantation_rune", () -> new PlantationRuneItem(epicStackProperties()));
    public static final RegistryObject<MantydScytheItem> MANTYD_SCYTHE = ITEMS.register("mantyd_scythe", MantydScytheItem::new);
    public static final RegistryObject<MantydHelmetItem> MANTYD_HELMET = ITEMS.register("mantydhelmet_helmet", () -> new MantydHelmetItem(MANTYD_HELMET_MATERIAL));
    public static final RegistryObject<Item> BOSS_MANTYD_SPAWN_EGG = ITEMS.register("boss_mantyd_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.BOSS_MANTYD, -3980848, -12469716, new Item.Properties()));
    public static final RegistryObject<Item> MANTYD_BLOOM_SPAWN_EGG = ITEMS.register("mantyd_bloom_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.MANTYD_BLOOM, -26374, -9728, new Item.Properties()));
    public static final RegistryObject<Item> MANTYD_BOSS_SPAWN_SPAWN_EGG = ITEMS.register("mantyd_boss_spawn_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.MANTYD_BOSS_SPAWN, -2265900, -13921492, new Item.Properties()));
    public static final RegistryObject<Item> MANTYDBOSSDEAD_SPAWN_EGG = ITEMS.register("mantydbossdead_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.MANTYDBOSSDEAD, -2265900, -13921492, new Item.Properties()));
    public static final RegistryObject<Item> MANTYDBOSSSITING_SPAWN_EGG = ITEMS.register("mantydbosssiting_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.MANTYDBOSSSITING, -2265900, -13921492, new Item.Properties()));
    public static final RegistryObject<Item> MANTYD_BOSS_ECHO_SPAWN_EGG = ITEMS.register("mantydboss_echo_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.MANTYD_BOSS_ECHO, -13882172, -12613889, new Item.Properties()));
    public static final RegistryObject<Item> MANTYDBOSSSITINGTWO_SPAWN_EGG = ITEMS.register("mantydbosssitingtwo_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.MANTYDBOSSSITINGTWO, -2265900, -13921492, new Item.Properties()));

    private static Item.Properties epicStackProperties() {
        return new Item.Properties().stacksTo(64).rarity(Rarity.EPIC);
    }

    private static class DescribedItem extends Item {
        private final String[] descriptionKeys;

        private DescribedItem(Properties properties, String... descriptionKeys) {
            super(properties);
            this.descriptionKeys = descriptionKeys;
        }

        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> lines, TooltipFlag flag) {
            super.appendHoverText(stack, level, lines, flag);
            for (String key : descriptionKeys) {
                lines.add(Component.translatable(key));
            }
        }
    }

    public static final class AncestralBagItem extends DescribedItem {
        private AncestralBagItem(Properties properties) {
            super(properties, "item.kinora_reforged.ancestral_bag.description");
        }

        @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (level.isClientSide) {
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> com.kinorareforged.client.KinoraClientEffects.displayItemActivation(new ItemStack(this)));
            }
            if (!level.isClientSide && stack.is(this)) {
                stack.shrink(1);
                ServerLevel server = (ServerLevel) level;
                drop(server, player, new ItemStack(MANTYD_SCYTHE.get()));
                drop(server, player, new ItemStack(MANTYD_HELMET.get()));
                if (level.random.nextDouble() <= 0.5D) {
                    drop(server, player, new ItemStack(Items.NETHER_STAR));
                    if (level.random.nextDouble() <= 0.5D) {
                        drop(server, player, new ItemStack(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE));
                    }
                }
                if (level.random.nextDouble() <= 0.9D) {
                    for (int i = 0; i < 4; i++) {
                        drop(server, player, new ItemStack(Items.DIAMOND));
                    }
                    if (level.random.nextDouble() <= 0.4D) {
                        drop(server, player, new ItemStack(Items.DIAMOND));
                        drop(server, player, new ItemStack(Items.DIAMOND));
                        if (level.random.nextDouble() <= 0.4D) {
                            drop(server, player, new ItemStack(Items.DIAMOND));
                        }
                    }
                }
                if (level.random.nextDouble() <= 0.5D) {
                    drop(server, player, new ItemStack(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE));
                }
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }

        private static void drop(ServerLevel level, Player player, ItemStack stack) {
            ItemEntity entity = new ItemEntity(level, player.getX(), player.getY() + 0.5D, player.getZ(), stack);
            entity.setPickUpDelay(0);
            entity.setUnlimitedLifetime();
            level.addFreshEntity(entity);
        }
    }

    public static final class MantydFluteItem extends DescribedItem {
        private MantydFluteItem(Properties properties) {
            super(properties, "item.kinora_reforged.mantyd_flute.description");
        }

        @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (player.getCooldowns().isOnCooldown(this)) {
                return InteractionResultHolder.fail(stack);
            }
            player.getCooldowns().addCooldown(this, 2000);
            if (!level.isClientSide) {
                level.playSound(null, player.blockPosition(), ModSounds.MANTYD_FLUTE_SOUND.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 2, false, false));
                player.getPersistentData().putInt("KinoraFluteTicks", 80);
                player.getPersistentData().putString("KinoraFluteDimension", player.level().dimension().location().toString());
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }
    }

    public static final class MantydMedicineItem extends DescribedItem {
        private MantydMedicineItem(Properties properties) {
            super(properties, "item.kinora_reforged.mantyd_medicine.description_0", "item.kinora_reforged.mantyd_medicine.description_1");
        }
    }

    public static final class PlantationRuneItem extends DescribedItem {
        private PlantationRuneItem(Properties properties) {
            super(properties, "item.kinora_reforged.plantation_rune.description");
        }
    }

    public static final class MantydScytheItem extends SwordItem {
        private MantydScytheItem() {
            super(new MantydScytheTier(), 3, -2.6F, new Item.Properties().stacksTo(1).fireResistant());
        }

        @Override
        public boolean isDamageable(ItemStack stack) {
            return false;
        }

        @Override
        public boolean isRepairable(ItemStack stack) {
            return false;
        }

        @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (hand != InteractionHand.MAIN_HAND || player.getCooldowns().isOnCooldown(this)) {
                return InteractionResultHolder.pass(stack);
            }
            if (!level.isClientSide) {
                KinoraScythe.startCombo(player);
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }

        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> lines, TooltipFlag flag) {
            super.appendHoverText(stack, level, lines, flag);
            lines.add(Component.translatable("item.kinora_reforged.mantyd_scythe.wave").withStyle(ChatFormatting.LIGHT_PURPLE));
            lines.add(Component.translatable("item.kinora_reforged.mantyd_scythe.combo", KinoraConfig.SCYTHE_COMBO_COOLDOWN.get() / 20.0D).withStyle(ChatFormatting.LIGHT_PURPLE));
        }
    }

    public static final class MantydHelmetItem extends ArmorItem {
        private MantydHelmetItem(ArmorMaterial material) {
            super(material, Type.HELMET, new Item.Properties().stacksTo(1).fireResistant());
        }

        @Override
        public boolean isDamageable(ItemStack stack) {
            return false;
        }

        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> lines, TooltipFlag flag) {
            super.appendHoverText(stack, level, lines, flag);
            lines.add(Component.translatable("item.kinora_reforged.mantydhelmet_helmet.description"));
        }

        @Override
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return KinoraReforged.MOD_ID + ":textures/entities/mantydhelmettexture.png";
        }

        @Override
        public void initializeClient(Consumer<IClientItemExtensions> consumer) {
            consumer.accept(com.kinorareforged.client.MantydHelmetModel.createClientExtensions());
        }
    }

    private static final class MantydScytheTier implements Tier {
        @Override
        public int getUses() {
            return 0;
        }

        @Override
        public float getSpeed() {
            return 4.0F;
        }

        @Override
        public float getAttackDamageBonus() {
            return 7.0F;
        }

        @Override
        public int getLevel() {
            return 1;
        }

        @Override
        public int getEnchantmentValue() {
            return 15;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return Ingredient.EMPTY;
        }
    }

    private ModItems() {
    }
}
