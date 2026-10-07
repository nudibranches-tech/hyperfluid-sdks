// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which way (if any) this app's measured CPU usage diverges from its current plan — the banner
 * variant for #3636's advisory surface.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RightsizingDirection implements ToQueryParam {
    /** The value {@code "underSized"}. */
    public static final RightsizingDirection UNDER_SIZED =
            new RightsizingDirection("underSized", Value.UNDER_SIZED);

    /** The value {@code "overSized"}. */
    public static final RightsizingDirection OVER_SIZED =
            new RightsizingDirection("overSized", Value.OVER_SIZED);

    private static final Map<String, RightsizingDirection> constants =
            Map.ofEntries(Map.entry("underSized", UNDER_SIZED), Map.entry("overSized", OVER_SIZED));

    private final String value;
    private final Value variant;

    private RightsizingDirection(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RightsizingDirection holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RightsizingDirection of(String value) {
        RightsizingDirection constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RightsizingDirection(value, Value._UNKNOWN);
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
                    "unknown RightsizingDirection: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RightsizingDirection
                && Objects.equals(value, ((RightsizingDirection) o).value);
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
        /** The {@code UNDER_SIZED} constant. */
        UNDER_SIZED,
        /** The {@code OVER_SIZED} constant. */
        OVER_SIZED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code UNDER_SIZED} constant. */
        UNDER_SIZED,
        /** The {@code OVER_SIZED} constant. */
        OVER_SIZED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
