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
public final class LogoMediaType implements ToQueryParam {
    /** The value {@code "image/svg+xml"}. */
    public static final LogoMediaType IMAGE_SVG_PLUS_XML =
            new LogoMediaType("image/svg+xml", Value.IMAGE_SVG_PLUS_XML);

    /** The value {@code "image/png"}. */
    public static final LogoMediaType IMAGE_PNG = new LogoMediaType("image/png", Value.IMAGE_PNG);

    private static final Map<String, LogoMediaType> constants =
            Map.ofEntries(
                    Map.entry("image/svg+xml", IMAGE_SVG_PLUS_XML),
                    Map.entry("image/png", IMAGE_PNG));

    private final String value;
    private final Value variant;

    private LogoMediaType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LogoMediaType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LogoMediaType of(String value) {
        LogoMediaType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LogoMediaType(value, Value._UNKNOWN);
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
                    "unknown LogoMediaType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LogoMediaType && Objects.equals(value, ((LogoMediaType) o).value);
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
        /** The {@code IMAGE_SVG_PLUS_XML} constant. */
        IMAGE_SVG_PLUS_XML,
        /** The {@code IMAGE_PNG} constant. */
        IMAGE_PNG
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code IMAGE_SVG_PLUS_XML} constant. */
        IMAGE_SVG_PLUS_XML,
        /** The {@code IMAGE_PNG} constant. */
        IMAGE_PNG,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
