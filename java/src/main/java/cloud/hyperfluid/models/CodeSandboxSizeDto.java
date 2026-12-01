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
public final class CodeSandboxSizeDto implements ToQueryParam {
    /** The value {@code "small"}. */
    public static final CodeSandboxSizeDto SMALL = new CodeSandboxSizeDto("small", Value.SMALL);

    /** The value {@code "medium"}. */
    public static final CodeSandboxSizeDto MEDIUM = new CodeSandboxSizeDto("medium", Value.MEDIUM);

    /** The value {@code "large"}. */
    public static final CodeSandboxSizeDto LARGE = new CodeSandboxSizeDto("large", Value.LARGE);

    private static final Map<String, CodeSandboxSizeDto> constants =
            Map.ofEntries(
                    Map.entry("small", SMALL),
                    Map.entry("medium", MEDIUM),
                    Map.entry("large", LARGE));

    private final String value;
    private final Value variant;

    private CodeSandboxSizeDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CodeSandboxSizeDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CodeSandboxSizeDto of(String value) {
        CodeSandboxSizeDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CodeSandboxSizeDto(value, Value._UNKNOWN);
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
                    "unknown CodeSandboxSizeDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CodeSandboxSizeDto
                && Objects.equals(value, ((CodeSandboxSizeDto) o).value);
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
        /** The {@code SMALL} constant. */
        SMALL,
        /** The {@code MEDIUM} constant. */
        MEDIUM,
        /** The {@code LARGE} constant. */
        LARGE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SMALL} constant. */
        SMALL,
        /** The {@code MEDIUM} constant. */
        MEDIUM,
        /** The {@code LARGE} constant. */
        LARGE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
