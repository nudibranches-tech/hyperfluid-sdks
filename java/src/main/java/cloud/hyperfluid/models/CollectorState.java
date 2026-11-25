// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Whether the map can be trusted to be complete.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CollectorState implements ToQueryParam {
    /** The value {@code "healthy"}. */
    public static final CollectorState HEALTHY = new CollectorState("healthy", Value.HEALTHY);

    /** The value {@code "disabled"}. */
    public static final CollectorState DISABLED = new CollectorState("disabled", Value.DISABLED);

    /** The value {@code "pending"}. */
    public static final CollectorState PENDING = new CollectorState("pending", Value.PENDING);

    /** The value {@code "unavailable"}. */
    public static final CollectorState UNAVAILABLE =
            new CollectorState("unavailable", Value.UNAVAILABLE);

    /** The value {@code "stale"}. */
    public static final CollectorState STALE = new CollectorState("stale", Value.STALE);

    private static final Map<String, CollectorState> constants =
            Map.ofEntries(
                    Map.entry("healthy", HEALTHY),
                    Map.entry("disabled", DISABLED),
                    Map.entry("pending", PENDING),
                    Map.entry("unavailable", UNAVAILABLE),
                    Map.entry("stale", STALE));

    private final String value;
    private final Value variant;

    private CollectorState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CollectorState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CollectorState of(String value) {
        CollectorState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CollectorState(value, Value._UNKNOWN);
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
                    "unknown CollectorState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CollectorState && Objects.equals(value, ((CollectorState) o).value);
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
        /** The {@code HEALTHY} constant. */
        HEALTHY,
        /** The {@code DISABLED} constant. */
        DISABLED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE,
        /** The {@code STALE} constant. */
        STALE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code HEALTHY} constant. */
        HEALTHY,
        /** The {@code DISABLED} constant. */
        DISABLED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE,
        /** The {@code STALE} constant. */
        STALE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
