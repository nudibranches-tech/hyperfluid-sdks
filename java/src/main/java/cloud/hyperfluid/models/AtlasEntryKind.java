// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class AtlasEntryKind implements ToQueryParam {
    /** The value {@code "bookmark"}. */
    public static final AtlasEntryKind BOOKMARK = new AtlasEntryKind("bookmark", Value.BOOKMARK);

    /** The value {@code "note"}. */
    public static final AtlasEntryKind NOTE = new AtlasEntryKind("note", Value.NOTE);

    /** The value {@code "progress"}. */
    public static final AtlasEntryKind PROGRESS = new AtlasEntryKind("progress", Value.PROGRESS);

    /** The value {@code "collection"}. */
    public static final AtlasEntryKind COLLECTION =
            new AtlasEntryKind("collection", Value.COLLECTION);

    /** The value {@code "procedure"}. */
    public static final AtlasEntryKind PROCEDURE = new AtlasEntryKind("procedure", Value.PROCEDURE);

    private static final Map<String, AtlasEntryKind> constants =
            Map.ofEntries(
                    Map.entry("bookmark", BOOKMARK),
                    Map.entry("note", NOTE),
                    Map.entry("progress", PROGRESS),
                    Map.entry("collection", COLLECTION),
                    Map.entry("procedure", PROCEDURE));

    private final String value;
    private final Value variant;

    private AtlasEntryKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AtlasEntryKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AtlasEntryKind of(String value) {
        AtlasEntryKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AtlasEntryKind(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws cloud.hyperfluid.exceptions.InvalidDataException when this version of the SDK does
     *     not know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown AtlasEntryKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AtlasEntryKind && Objects.equals(value, ((AtlasEntryKind) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code BOOKMARK} constant. */
        BOOKMARK,
        /** The {@code NOTE} constant. */
        NOTE,
        /** The {@code PROGRESS} constant. */
        PROGRESS,
        /** The {@code COLLECTION} constant. */
        COLLECTION,
        /** The {@code PROCEDURE} constant. */
        PROCEDURE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BOOKMARK} constant. */
        BOOKMARK,
        /** The {@code NOTE} constant. */
        NOTE,
        /** The {@code PROGRESS} constant. */
        PROGRESS,
        /** The {@code COLLECTION} constant. */
        COLLECTION,
        /** The {@code PROCEDURE} constant. */
        PROCEDURE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
