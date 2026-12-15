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
public final class CodeSessionPurposeDto implements ToQueryParam {
    /** The value {@code "general"}. */
    public static final CodeSessionPurposeDto GENERAL =
            new CodeSessionPurposeDto("general", Value.GENERAL);

    /** The value {@code "security_review"}. */
    public static final CodeSessionPurposeDto SECURITY_REVIEW =
            new CodeSessionPurposeDto("security_review", Value.SECURITY_REVIEW);

    /** The value {@code "automated"}. */
    public static final CodeSessionPurposeDto AUTOMATED =
            new CodeSessionPurposeDto("automated", Value.AUTOMATED);

    private static final Map<String, CodeSessionPurposeDto> constants =
            Map.ofEntries(
                    Map.entry("general", GENERAL),
                    Map.entry("security_review", SECURITY_REVIEW),
                    Map.entry("automated", AUTOMATED));

    private final String value;
    private final Value variant;

    private CodeSessionPurposeDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CodeSessionPurposeDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CodeSessionPurposeDto of(String value) {
        CodeSessionPurposeDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CodeSessionPurposeDto(value, Value._UNKNOWN);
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
                    "unknown CodeSessionPurposeDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CodeSessionPurposeDto
                && Objects.equals(value, ((CodeSessionPurposeDto) o).value);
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
        /** The {@code GENERAL} constant. */
        GENERAL,
        /** The {@code SECURITY_REVIEW} constant. */
        SECURITY_REVIEW,
        /** The {@code AUTOMATED} constant. */
        AUTOMATED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code GENERAL} constant. */
        GENERAL,
        /** The {@code SECURITY_REVIEW} constant. */
        SECURITY_REVIEW,
        /** The {@code AUTOMATED} constant. */
        AUTOMATED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
