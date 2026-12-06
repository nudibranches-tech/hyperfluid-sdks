// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Whether the availability chart has anything to show.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AvailabilityState implements ToQueryParam {
    /** The value {@code "ok"}. */
    public static final AvailabilityState OK = new AvailabilityState("ok", Value.OK);

    /** The value {@code "no_capacity_data"}. */
    public static final AvailabilityState NO_CAPACITY_DATA =
            new AvailabilityState("no_capacity_data", Value.NO_CAPACITY_DATA);

    private static final Map<String, AvailabilityState> constants =
            Map.ofEntries(Map.entry("ok", OK), Map.entry("no_capacity_data", NO_CAPACITY_DATA));

    private final String value;
    private final Value variant;

    private AvailabilityState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AvailabilityState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AvailabilityState of(String value) {
        AvailabilityState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AvailabilityState(value, Value._UNKNOWN);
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
                    "unknown AvailabilityState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AvailabilityState
                && Objects.equals(value, ((AvailabilityState) o).value);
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
        /** The {@code OK} constant. */
        OK,
        /** The {@code NO_CAPACITY_DATA} constant. */
        NO_CAPACITY_DATA
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OK} constant. */
        OK,
        /** The {@code NO_CAPACITY_DATA} constant. */
        NO_CAPACITY_DATA,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
