package c4.champions.common.affix;

import javax.annotation.Nullable;

public final class AffixCompatibility {
    private AffixCompatibility() {}

    public static boolean canCoexist(Affix first, Affix second) {
        return !first.getIdentifier().equals(second.getIdentifier())
                && (first.getExclusiveGroup() == AffixGroup.NONE || first.getExclusiveGroup() != second.getExclusiveGroup())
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
