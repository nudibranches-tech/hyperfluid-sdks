// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How a screen-state at one width moved.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DiffStatus implements ToQueryParam {
    /** The value {@code "changed"}. */
    public static final DiffStatus CHANGED = new DiffStatus("changed", Value.CHANGED);

    /** The value {@code "added"}. */
    public static final DiffStatus ADDED = new DiffStatus("added", Value.ADDED);

    /** The value {@code "removed"}. */
    public static final DiffStatus REMOVED = new DiffStatus("removed", Value.REMOVED);

    /** The value {@code "unchanged"}. */
    public static final DiffStatus UNCHANGED = new DiffStatus("unchanged", Value.UNCHANGED);

    /** The value {@code "not_compared"}. */
    public static final DiffStatus NOT_COMPARED =
            new DiffStatus("not_compared", Value.NOT_COMPARED);

    private static final Map<String, DiffStatus> constants =
            Map.ofEntries(
                    Map.entry("changed", CHANGED),
                    Map.entry("added", ADDED),
                    Map.entry("removed", REMOVED),
                    Map.entry("unchanged", UNCHANGED),
                    Map.entry("not_compared", NOT_COMPARED));

    private final String value;
    private final Value variant;

    private DiffStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DiffStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DiffStatus of(String value) {
        DiffStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DiffStatus(value, Value._UNKNOWN);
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
                    "unknown DiffStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DiffStatus && Objects.equals(value, ((DiffStatus) o).value);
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
        /** The {@code CHANGED} constant. */
        CHANGED,
        /** The {@code ADDED} constant. */
        ADDED,
        /** The {@code REMOVED} constant. */
        REMOVED,
        /** The {@code UNCHANGED} constant. */
        UNCHANGED,
        /** The {@code NOT_COMPARED} constant. */
        NOT_COMPARED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CHANGED} constant. */
        CHANGED,
        /** The {@code ADDED} constant. */
        ADDED,
        /** The {@code REMOVED} constant. */
        REMOVED,
        /** The {@code UNCHANGED} constant. */
        UNCHANGED,
        /** The {@code NOT_COMPARED} constant. */
        NOT_COMPARED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
