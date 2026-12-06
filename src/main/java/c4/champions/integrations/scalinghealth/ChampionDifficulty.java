package c4.champions.integrations.scalinghealth;

import c4.champions.common.config.ConfigHandler;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class ChampionDifficulty {

    private static final Map<Integer, Double> MODIFIERS = new TreeMap<>();
    private static final NavigableMap<Double, Integer> CAPS = new TreeMap<>();

    public static void loadConfigs() {
        MODIFIERS.clear();
        CAPS.clear();
        for (String rule : ConfigHandler.scalingHealth.areaDifficultyTierCaps) {
            String[] fields = rule.split(";", -1);
            try {
                if (fields.length != 2) throw new IllegalArgumentException();
                double bound = Double.parseDouble(fields[0].trim());
                int tier = Integer.parseInt(fields[1].trim());
                if (!Double.isFinite(bound) || tier < 0) throw new IllegalArgumentException();
                CAPS.put(bound, tier);
            } catch (IllegalArgumentException invalid) {
                org.apache.logging.log4j.LogManager.getLogger("champions").warn("Ignoring invalid area difficulty tier cap: {}", rule);
            }
        }

        for (String s : ConfigHandler.scalingHealth.spawnModifiers) {
            String[] parsed = s.split(";");

            if (parsed.length > 1) {
                int tier = Integer.parseInt(parsed[0]);
                double modifier = Double.parseDouble(parsed[1]);

                if (tier > 0 && modifier > 0) {
                    MODIFIERS.put(tier, modifier);
                }
            }
        }
    }

    public static double getSpawnModifier(int tier) {
        return MODIFIERS.getOrDefault(tier, 0.0d);
    }

    public static boolean usesAreaDifficulty() {
        return !CAPS.isEmpty() || !MODIFIERS.isEmpty();
    }

    public static int getTierCap(double difficulty) {
        Map.Entry<Double, Integer> rule = CAPS.ceilingEntry(difficulty);
        return rule == null ? Integer.MAX_VALUE : rule.getValue();
    }
}
