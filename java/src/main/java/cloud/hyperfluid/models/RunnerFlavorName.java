// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A named rung's identity in the catalog.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RunnerFlavorName implements ToQueryParam {
    /** The value {@code "s"}. */
    public static final RunnerFlavorName S = new RunnerFlavorName("s", Value.S);

    /** The value {@code "m"}. */
    public static final RunnerFlavorName M = new RunnerFlavorName("m", Value.M);

    /** The value {@code "l"}. */
    public static final RunnerFlavorName L = new RunnerFlavorName("l", Value.L);

    /** The value {@code "xl"}. */
    public static final RunnerFlavorName XL = new RunnerFlavorName("xl", Value.XL);

    /** The value {@code "c2"}. */
    public static final RunnerFlavorName C2 = new RunnerFlavorName("c2", Value.C2);

    /** The value {@code "c3"}. */
    public static final RunnerFlavorName C3 = new RunnerFlavorName("c3", Value.C3);

    /** The value {@code "c4"}. */
    public static final RunnerFlavorName C4 = new RunnerFlavorName("c4", Value.C4);

    /** The value {@code "c8"}. */
    public static final RunnerFlavorName C8 = new RunnerFlavorName("c8", Value.C8);

    private static final Map<String, RunnerFlavorName> constants =
            Map.ofEntries(
                    Map.entry("s", S),
                    Map.entry("m", M),
                    Map.entry("l", L),
                    Map.entry("xl", XL),
                    Map.entry("c2", C2),
                    Map.entry("c3", C3),
                    Map.entry("c4", C4),
                    Map.entry("c8", C8));

    private final String value;
    private final Value variant;

    private RunnerFlavorName(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RunnerFlavorName holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RunnerFlavorName of(String value) {
        RunnerFlavorName constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RunnerFlavorName(value, Value._UNKNOWN);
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
                    "unknown RunnerFlavorName: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RunnerFlavorName && Objects.equals(value, ((RunnerFlavorName) o).value);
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
        /** The {@code S} constant. */
        S,
        /** The {@code M} constant. */
        M,
        /** The {@code L} constant. */
        L,
        /** The {@code XL} constant. */
        XL,
        /** The {@code C2} constant. */
        C2,
        /** The {@code C3} constant. */
        C3,
        /** The {@code C4} constant. */
        C4,
        /** The {@code C8} constant. */
        C8
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code S} constant. */
        S,
        /** The {@code M} constant. */
        M,
        /** The {@code L} constant. */
        L,
        /** The {@code XL} constant. */
        XL,
        /** The {@code C2} constant. */
        C2,
        /** The {@code C3} constant. */
        C3,
        /** The {@code C4} constant. */
        C4,
        /** The {@code C8} constant. */
        C8,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
