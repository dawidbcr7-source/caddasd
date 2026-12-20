package dev.zyron.client.modules;
import dev.zyron.client.modules.combat.*;
import dev.zyron.client.modules.movement.*;
import dev.zyron.client.modules.player.*;
import dev.zyron.client.modules.render.*;
import dev.zyron.client.modules.utility.*;
public final class ModuleRegistry {
 private ModuleRegistry(){}
 public static void registerAll(ModuleManager m){
 m.register(new CpsCounterModule());m.register(new AttackCooldownModule());m.register(new HitTimingTrainerModule());m.register(new ClickIntervalStatsModule());m.register(new CombatSessionStatsModule());
 m.register(new SpeedometerModule());m.register(new JumpCounterModule());m.register(new SprintStatusModule());m.register(new MovementStatsModule());m.register(new CoordinatesDisplayModule());
 m.register(new CustomCrosshairModule());m.register(new ArmorHudModule());m.register(new ItemDurabilityHudModule());m.register(new PotionEffectsModule());m.register(new StatusIndicatorsModule());m.register(new DirectionHudModule());
 m.register(new InventoryHudModule());m.register(new SelectedItemDisplayModule());m.register(new PlayerStatusModule());m.register(new EquipmentInfoModule());
 m.register(new KeystrokesModule());m.register(new FpsModule());m.register(new PingModule());m.register(new SessionTimerModule());m.register(new CoordinateHudModule());m.register(new ActiveModulesModule());m.register(new ClientInfoModule());
 }
}
