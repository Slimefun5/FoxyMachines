package me.gallowsdove.foxymachines.implementation.consumables;

import io.github.thebusybiscuit.slimefun5.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun5.api.items.groups.SubItemGroup;
import io.github.thebusybiscuit.slimefun5.api.recipes.RecipeType;
import io.github.thebusybiscuit.slimefun5.core.handlers.ItemUseHandler;
import io.github.thebusybiscuit.slimefun5.implementation.items.SimpleSlimefunItem;
import io.github.thebusybiscuit.slimefun5.utils.compatibility.InventoryCompat;
import me.gallowsdove.foxymachines.Items;
import me.gallowsdove.foxymachines.utils.CompatUtils;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Arrays;

public class SimpleConsumable extends SimpleSlimefunItem<ItemUseHandler> {

    private final PotionEffect[] effects;

    @ParametersAreNonnullByDefault
    public SimpleConsumable(SlimefunItemStack item, RecipeType recipeType, ItemStack[] recipe, PotionEffect[] effects, int amount) {
        this(Items.MATERIALS_ITEM_GROUP, item, recipeType, recipe, effects, amount);
    }

    @ParametersAreNonnullByDefault
    public SimpleConsumable(SubItemGroup itemGroup, SlimefunItemStack item, RecipeType recipeType, ItemStack[] recipe, PotionEffect[] effects, int amount) {
        super(itemGroup, item, recipeType, recipe, new SlimefunItemStack(item, amount).item());
        this.effects = effects;
        setGuideType("food");
    }

    @Nonnull
    @Override
    public ItemUseHandler getItemHandler() {
        return e -> {
            e.cancel();
            Player p = e.getPlayer();

            InventoryCompat.consumeHeldItem(p, e.getHand(), 1, false);

            double health = p.getHealth();
            p.addPotionEffects(Arrays.asList(effects));
            p.setHealth(health);
            CompatUtils.playSound(p.getLocation(), "ENTITY_GENERIC_EAT", 1, 1);
        };
    }
}
