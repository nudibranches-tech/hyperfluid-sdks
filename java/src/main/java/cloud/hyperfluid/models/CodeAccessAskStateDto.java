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
public final class CodeAccessAskStateDto implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final CodeAccessAskStateDto PENDING =
            new CodeAccessAskStateDto("pending", Value.PENDING);

    /** The value {@code "granted"}. */
    public static final CodeAccessAskStateDto GRANTED =
            new CodeAccessAskStateDto("granted", Value.GRANTED);

    /** The value {@code "denied"}. */
    public static final CodeAccessAskStateDto DENIED =
            new CodeAccessAskStateDto("denied", Value.DENIED);

    /** The value {@code "cancelled"}. */
    public static final CodeAccessAskStateDto CANCELLED =
            new CodeAccessAskStateDto("cancelled", Value.CANCELLED);

    /** The value {@code "revoked"}. */
    public static final CodeAccessAskStateDto REVOKED =
            new CodeAccessAskStateDto("revoked", Value.REVOKED);

    private static final Map<String, CodeAccessAskStateDto> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("granted", GRANTED),
                    Map.entry("denied", DENIED),
                    Map.entry("cancelled", CANCELLED),
                    Map.entry("revoked", REVOKED));

    private final String value;
    private final Value variant;

    private CodeAccessAskStateDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CodeAccessAskStateDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CodeAccessAskStateDto of(String value) {
        CodeAccessAskStateDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CodeAccessAskStateDto(value, Value._UNKNOWN);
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
                    "unknown CodeAccessAskStateDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CodeAccessAskStateDto
                && Objects.equals(value, ((CodeAccessAskStateDto) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code GRANTED} constant. */
        GRANTED,
        /** The {@code DENIED} constant. */
        DENIED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code REVOKED} constant. */
        REVOKED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code GRANTED} constant. */
        GRANTED,
        /** The {@code DENIED} constant. */
        DENIED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code REVOKED} constant. */
        REVOKED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
