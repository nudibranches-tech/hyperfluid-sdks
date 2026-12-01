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
public final class CodeVisibilityDto implements ToQueryParam {
    /** The value {@code "private"}. */
    public static final CodeVisibilityDto PRIVATE = new CodeVisibilityDto("private", Value.PRIVATE);

    /** The value {@code "team_view"}. */
    public static final CodeVisibilityDto TEAM_VIEW =
            new CodeVisibilityDto("team_view", Value.TEAM_VIEW);

    private static final Map<String, CodeVisibilityDto> constants =
            Map.ofEntries(Map.entry("private", PRIVATE), Map.entry("team_view", TEAM_VIEW));

    private final String value;
    private final Value variant;

    private CodeVisibilityDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CodeVisibilityDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CodeVisibilityDto of(String value) {
        CodeVisibilityDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CodeVisibilityDto(value, Value._UNKNOWN);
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
                    "unknown CodeVisibilityDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CodeVisibilityDto
                && Objects.equals(value, ((CodeVisibilityDto) o).value);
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
        /** The {@code PRIVATE} constant. */
        PRIVATE,
        /** The {@code TEAM_VIEW} constant. */
        TEAM_VIEW
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PRIVATE} constant. */
        PRIVATE,
        /** The {@code TEAM_VIEW} constant. */
        TEAM_VIEW,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
