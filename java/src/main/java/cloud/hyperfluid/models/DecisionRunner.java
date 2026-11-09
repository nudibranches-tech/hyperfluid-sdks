// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * vLLM runner for a decision serving.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DecisionRunner implements ToQueryParam {
    /** The value {@code "generate"}. */
    public static final DecisionRunner GENERATE = new DecisionRunner("generate", Value.GENERATE);

    /** The value {@code "pooling"}. */
    public static final DecisionRunner POOLING = new DecisionRunner("pooling", Value.POOLING);

    private static final Map<String, DecisionRunner> constants =
            Map.ofEntries(Map.entry("generate", GENERATE), Map.entry("pooling", POOLING));

    private final String value;
    private final Value variant;

    private DecisionRunner(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DecisionRunner holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DecisionRunner of(String value) {
        DecisionRunner constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DecisionRunner(value, Value._UNKNOWN);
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
                    "unknown DecisionRunner: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DecisionRunner && Objects.equals(value, ((DecisionRunner) o).value);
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
        /** The {@code GENERATE} constant. */
        GENERATE,
        /** The {@code POOLING} constant. */
        POOLING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code GENERATE} constant. */
        GENERATE,
        /** The {@code POOLING} constant. */
        POOLING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
