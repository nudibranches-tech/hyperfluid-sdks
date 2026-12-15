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
public final class RowStatus implements ToQueryParam {
    /** The value {@code "proposed"}. */
    public static final RowStatus PROPOSED = new RowStatus("proposed", Value.PROPOSED);

    /** The value {@code "kept"}. */
    public static final RowStatus KEPT = new RowStatus("kept", Value.KEPT);

    /** The value {@code "dropped"}. */
    public static final RowStatus DROPPED = new RowStatus("dropped", Value.DROPPED);

    private static final Map<String, RowStatus> constants =
            Map.ofEntries(
                    Map.entry("proposed", PROPOSED),
                    Map.entry("kept", KEPT),
                    Map.entry("dropped", DROPPED));

    private final String value;
    private final Value variant;

    private RowStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RowStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RowStatus of(String value) {
        RowStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RowStatus(value, Value._UNKNOWN);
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
                    "unknown RowStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RowStatus && Objects.equals(value, ((RowStatus) o).value);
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
        /** The {@code PROPOSED} constant. */
        PROPOSED,
        /** The {@code KEPT} constant. */
        KEPT,
        /** The {@code DROPPED} constant. */
        DROPPED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PROPOSED} constant. */
        PROPOSED,
        /** The {@code KEPT} constant. */
        KEPT,
        /** The {@code DROPPED} constant. */
        DROPPED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
