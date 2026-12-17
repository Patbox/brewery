package eu.pb4.brewery.other;

import eu.pb4.polymer.core.api.other.PolymerGameRule;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;

import static eu.pb4.brewery.BreweryInit.id;

public class BrewGameRules {
    public static GameRuleCategory CATEGORY = GameRuleCategory.register(id("gamerules")) ;

    public static GameRule<Boolean> AGE_UNLOADED = register(
            id("aging_unloaded"), GameRuleBuilder.forBoolean(true)
    );

    public static GameRule<Double> BARREL_AGING_MULTIPLIER = register(
            id("barrel_aging_multiplier"), GameRuleBuilder.forDouble(1).minValue(0d)
    );

    public static GameRule<Double> CAULDRON_COOKING_TIME_MULTIPLIER = register(
            id("cauldron_cooking_time_multiplier"), GameRuleBuilder.forDouble(1).minValue(0d)
    );

    public static GameRule<Double> ALCOHOL_MULTIPLIER = register(
            id("alcohol_value_multiplier"), GameRuleBuilder.forDouble(1).minValue(0d)
    );

    public static GameRule<Boolean> SHOW_AGE = register(
            id("show_age"), GameRuleBuilder.forBoolean(true)
    );

    public static GameRule<Boolean> SHOW_QUALITY = register(
            id("show_quality"), GameRuleBuilder.forBoolean(true)
    );

    private static <T> GameRule<T> register(Identifier identifier, GameRuleBuilder<T> t) {
        var rule = Registry.register(BuiltInRegistries.GAME_RULE, identifier, t.category(CATEGORY).build());
        PolymerGameRule.registerOverlay(rule);
        return rule;
    }

    public static void register() {
    }
}
