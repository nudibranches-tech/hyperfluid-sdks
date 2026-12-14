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
public final class DataNoteCode implements ToQueryParam {
    /** The value {@code "field_added"}. */
    public static final DataNoteCode FIELD_ADDED =
            new DataNoteCode("field_added", Value.FIELD_ADDED);

    /** The value {@code "field_added_required"}. */
    public static final DataNoteCode FIELD_ADDED_REQUIRED =
            new DataNoteCode("field_added_required", Value.FIELD_ADDED_REQUIRED);

    /** The value {@code "field_removed"}. */
    public static final DataNoteCode FIELD_REMOVED =
            new DataNoteCode("field_removed", Value.FIELD_REMOVED);

    /** The value {@code "entity_added"}. */
    public static final DataNoteCode ENTITY_ADDED =
            new DataNoteCode("entity_added", Value.ENTITY_ADDED);

    /** The value {@code "entity_removed"}. */
    public static final DataNoteCode ENTITY_REMOVED =
            new DataNoteCode("entity_removed", Value.ENTITY_REMOVED);

    /** The value {@code "state_removed"}. */
    public static final DataNoteCode STATE_REMOVED =
            new DataNoteCode("state_removed", Value.STATE_REMOVED);

    /** The value {@code "app_missing"}. */
    public static final DataNoteCode APP_MISSING =
            new DataNoteCode("app_missing", Value.APP_MISSING);

    /** The value {@code "will_reset"}. */
    public static final DataNoteCode WILL_RESET = new DataNoteCode("will_reset", Value.WILL_RESET);

    private static final Map<String, DataNoteCode> constants =
            Map.ofEntries(
                    Map.entry("field_added", FIELD_ADDED),
                    Map.entry("field_added_required", FIELD_ADDED_REQUIRED),
                    Map.entry("field_removed", FIELD_REMOVED),
                    Map.entry("entity_added", ENTITY_ADDED),
                    Map.entry("entity_removed", ENTITY_REMOVED),
                    Map.entry("state_removed", STATE_REMOVED),
                    Map.entry("app_missing", APP_MISSING),
                    Map.entry("will_reset", WILL_RESET));

    private final String value;
    private final Value variant;

    private DataNoteCode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DataNoteCode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DataNoteCode of(String value) {
        DataNoteCode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DataNoteCode(value, Value._UNKNOWN);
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
                    "unknown DataNoteCode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DataNoteCode && Objects.equals(value, ((DataNoteCode) o).value);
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
        /** The {@code FIELD_ADDED} constant. */
        FIELD_ADDED,
        /** The {@code FIELD_ADDED_REQUIRED} constant. */
        FIELD_ADDED_REQUIRED,
        /** The {@code FIELD_REMOVED} constant. */
        FIELD_REMOVED,
        /** The {@code ENTITY_ADDED} constant. */
        ENTITY_ADDED,
        /** The {@code ENTITY_REMOVED} constant. */
        ENTITY_REMOVED,
        /** The {@code STATE_REMOVED} constant. */
        STATE_REMOVED,
        /** The {@code APP_MISSING} constant. */
        APP_MISSING,
        /** The {@code WILL_RESET} constant. */
        WILL_RESET
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FIELD_ADDED} constant. */
        FIELD_ADDED,
        /** The {@code FIELD_ADDED_REQUIRED} constant. */
        FIELD_ADDED_REQUIRED,
        /** The {@code FIELD_REMOVED} constant. */
        FIELD_REMOVED,
        /** The {@code ENTITY_ADDED} constant. */
        ENTITY_ADDED,
        /** The {@code ENTITY_REMOVED} constant. */
        ENTITY_REMOVED,
        /** The {@code STATE_REMOVED} constant. */
        STATE_REMOVED,
        /** The {@code APP_MISSING} constant. */
        APP_MISSING,
        /** The {@code WILL_RESET} constant. */
        WILL_RESET,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
