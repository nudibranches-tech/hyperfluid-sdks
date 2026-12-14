// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The invariants of the Plan: what a machine checks, and nothing else.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InvariantId implements ToQueryParam {
    /** The value {@code "I1"}. */
    public static final InvariantId I1 = new InvariantId("I1", Value.I1);

    /** The value {@code "I2"}. */
    public static final InvariantId I2 = new InvariantId("I2", Value.I2);

    /** The value {@code "I3"}. */
    public static final InvariantId I3 = new InvariantId("I3", Value.I3);

    /** The value {@code "I5"}. */
    public static final InvariantId I5 = new InvariantId("I5", Value.I5);

    /** The value {@code "I6"}. */
    public static final InvariantId I6 = new InvariantId("I6", Value.I6);

    /** The value {@code "I7"}. */
    public static final InvariantId I7 = new InvariantId("I7", Value.I7);

    /** The value {@code "I8"}. */
    public static final InvariantId I8 = new InvariantId("I8", Value.I8);

    /** The value {@code "I9"}. */
    public static final InvariantId I9 = new InvariantId("I9", Value.I9);

    private static final Map<String, InvariantId> constants =
            Map.ofEntries(
                    Map.entry("I1", I1),
                    Map.entry("I2", I2),
                    Map.entry("I3", I3),
                    Map.entry("I5", I5),
                    Map.entry("I6", I6),
                    Map.entry("I7", I7),
                    Map.entry("I8", I8),
                    Map.entry("I9", I9));

    private final String value;
    private final Value variant;

    private InvariantId(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InvariantId holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InvariantId of(String value) {
        InvariantId constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InvariantId(value, Value._UNKNOWN);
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
                    "unknown InvariantId: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InvariantId && Objects.equals(value, ((InvariantId) o).value);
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
        /** The {@code I1} constant. */
        I1,
        /** The {@code I2} constant. */
        I2,
        /** The {@code I3} constant. */
        I3,
        /** The {@code I5} constant. */
        I5,
        /** The {@code I6} constant. */
        I6,
        /** The {@code I7} constant. */
        I7,
        /** The {@code I8} constant. */
        I8,
        /** The {@code I9} constant. */
        I9
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code I1} constant. */
        I1,
        /** The {@code I2} constant. */
        I2,
        /** The {@code I3} constant. */
        I3,
        /** The {@code I5} constant. */
        I5,
        /** The {@code I6} constant. */
        I6,
        /** The {@code I7} constant. */
        I7,
        /** The {@code I8} constant. */
        I8,
        /** The {@code I9} constant. */
        I9,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
