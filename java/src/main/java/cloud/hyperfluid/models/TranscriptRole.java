// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Who wrote a message of the session.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TranscriptRole implements ToQueryParam {
    /** The value {@code "prompt"}. */
    public static final TranscriptRole PROMPT = new TranscriptRole("prompt", Value.PROMPT);

    /** The value {@code "builder"}. */
    public static final TranscriptRole BUILDER = new TranscriptRole("builder", Value.BUILDER);

    private static final Map<String, TranscriptRole> constants =
            Map.ofEntries(Map.entry("prompt", PROMPT), Map.entry("builder", BUILDER));

    private final String value;
    private final Value variant;

    private TranscriptRole(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TranscriptRole holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TranscriptRole of(String value) {
        TranscriptRole constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TranscriptRole(value, Value._UNKNOWN);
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
                    "unknown TranscriptRole: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TranscriptRole && Objects.equals(value, ((TranscriptRole) o).value);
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
        /** The {@code PROMPT} constant. */
        PROMPT,
        /** The {@code BUILDER} constant. */
        BUILDER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PROMPT} constant. */
        PROMPT,
        /** The {@code BUILDER} constant. */
        BUILDER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
