// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Who or what stopped a Preview.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class StopCause implements ToQueryParam {
    /** The value {@code "person"}. */
    public static final StopCause PERSON = new StopCause("person", Value.PERSON);

    /** The value {@code "no_build"}. */
    public static final StopCause NO_BUILD = new StopCause("no_build", Value.NO_BUILD);

    /** The value {@code "outside"}. */
    public static final StopCause OUTSIDE = new StopCause("outside", Value.OUTSIDE);

    private static final Map<String, StopCause> constants =
            Map.ofEntries(
                    Map.entry("person", PERSON),
                    Map.entry("no_build", NO_BUILD),
                    Map.entry("outside", OUTSIDE));

    private final String value;
    private final Value variant;

    private StopCause(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown StopCause holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static StopCause of(String value) {
        StopCause constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new StopCause(value, Value._UNKNOWN);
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
                    "unknown StopCause: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof StopCause && Objects.equals(value, ((StopCause) o).value);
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
        /** The {@code PERSON} constant. */
        PERSON,
        /** The {@code NO_BUILD} constant. */
        NO_BUILD,
        /** The {@code OUTSIDE} constant. */
        OUTSIDE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PERSON} constant. */
        PERSON,
        /** The {@code NO_BUILD} constant. */
        NO_BUILD,
        /** The {@code OUTSIDE} constant. */
        OUTSIDE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
