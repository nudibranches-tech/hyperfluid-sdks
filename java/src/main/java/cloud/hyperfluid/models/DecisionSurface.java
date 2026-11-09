// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A decision API a serving exposes (<code>docs/architecture/decision-models.md</code> §3).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DecisionSurface implements ToQueryParam {
    /** The value {@code "systemone"}. */
    public static final DecisionSurface SYSTEMONE =
            new DecisionSurface("systemone", Value.SYSTEMONE);

    /** The value {@code "score"}. */
    public static final DecisionSurface SCORE = new DecisionSurface("score", Value.SCORE);

    /** The value {@code "chat-logprobs"}. */
    public static final DecisionSurface CHAT_LOGPROBS =
            new DecisionSurface("chat-logprobs", Value.CHAT_LOGPROBS);

    private static final Map<String, DecisionSurface> constants =
            Map.ofEntries(
                    Map.entry("systemone", SYSTEMONE),
                    Map.entry("score", SCORE),
                    Map.entry("chat-logprobs", CHAT_LOGPROBS));

    private final String value;
    private final Value variant;

    private DecisionSurface(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DecisionSurface holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DecisionSurface of(String value) {
        DecisionSurface constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DecisionSurface(value, Value._UNKNOWN);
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
                    "unknown DecisionSurface: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DecisionSurface && Objects.equals(value, ((DecisionSurface) o).value);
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
        /** The {@code SYSTEMONE} constant. */
        SYSTEMONE,
        /** The {@code SCORE} constant. */
        SCORE,
        /** The {@code CHAT_LOGPROBS} constant. */
        CHAT_LOGPROBS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SYSTEMONE} constant. */
        SYSTEMONE,
        /** The {@code SCORE} constant. */
        SCORE,
        /** The {@code CHAT_LOGPROBS} constant. */
        CHAT_LOGPROBS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
