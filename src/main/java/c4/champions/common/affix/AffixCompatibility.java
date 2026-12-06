package c4.champions.common.affix;

import javax.annotation.Nullable;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.SetMultimap;

public final class AffixCompatibility {
    private AffixCompatibility() {}

    private static final SetMultimap<String, String> conflicts = HashMultimap.create();

    public static void loadGroups(String[] groups) {
        conflicts.clear();
        for (String group : groups) {
            String[] ids = group.split(",");
            for (int index = 0; index < ids.length; index++) ids[index] = ids[index].trim();
            for (String first : ids) {
                for (String second : ids) {
                    if (!first.isEmpty() && !second.isEmpty() && !first.equals(second)) conflicts.put(first, second);
                }
            }
        }
    }

    public static boolean canCoexist(Affix first, Affix second) {
        return !first.getIdentifier().equals(second.getIdentifier())
                && !conflicts.containsEntry(first.getIdentifier(), second.getIdentifier())
                && first.isCompatibleWith(second) && second.isCompatibleWith(first);
    }

    @Nullable
    public static String firstConflict(Affix candidate, Iterable<String> selected) {
        for (String id : selected) {
            Affix other = AffixRegistry.getAffix(id);
            if (other == null || !canCoexist(candidate, other)) return id;
        }
        return null;
    }
}
