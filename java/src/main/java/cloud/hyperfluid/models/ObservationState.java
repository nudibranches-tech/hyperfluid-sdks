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
public final class ObservationState implements ToQueryParam {
    /** The value {@code "none"}. */
    public static final ObservationState NONE = new ObservationState("none", Value.NONE);

    /** The value {@code "matches"}. */
    public static final ObservationState MATCHES = new ObservationState("matches", Value.MATCHES);

    /** The value {@code "drift"}. */
    public static final ObservationState DRIFT = new ObservationState("drift", Value.DRIFT);

    /** The value {@code "missing"}. */
    public static final ObservationState MISSING = new ObservationState("missing", Value.MISSING);

    /** The value {@code "unreadable"}. */
    public static final ObservationState UNREADABLE =
            new ObservationState("unreadable", Value.UNREADABLE);

    private static final Map<String, ObservationState> constants =
            Map.ofEntries(
                    Map.entry("none", NONE),
                    Map.entry("matches", MATCHES),
                    Map.entry("drift", DRIFT),
                    Map.entry("missing", MISSING),
                    Map.entry("unreadable", UNREADABLE));

    private final String value;
    private final Value variant;

    private ObservationState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ObservationState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ObservationState of(String value) {
        ObservationState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ObservationState(value, Value._UNKNOWN);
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
                    "unknown ObservationState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ObservationState && Objects.equals(value, ((ObservationState) o).value);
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
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code MATCHES} constant. */
        MATCHES,
        /** The {@code DRIFT} constant. */
        DRIFT,
        /** The {@code MISSING} constant. */
        MISSING,
        /** The {@code UNREADABLE} constant. */
        UNREADABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code MATCHES} constant. */
        MATCHES,
        /** The {@code DRIFT} constant. */
        DRIFT,
        /** The {@code MISSING} constant. */
        MISSING,
        /** The {@code UNREADABLE} constant. */
        UNREADABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
