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
public final class CodeSessionActivityDto implements ToQueryParam {
    /** The value {@code "working"}. */
    public static final CodeSessionActivityDto WORKING =
            new CodeSessionActivityDto("working", Value.WORKING);

    /** The value {@code "waiting"}. */
    public static final CodeSessionActivityDto WAITING =
            new CodeSessionActivityDto("waiting", Value.WAITING);

    /** The value {@code "background"}. */
    public static final CodeSessionActivityDto BACKGROUND =
            new CodeSessionActivityDto("background", Value.BACKGROUND);

    /** The value {@code "idle"}. */
    public static final CodeSessionActivityDto IDLE =
            new CodeSessionActivityDto("idle", Value.IDLE);

    private static final Map<String, CodeSessionActivityDto> constants =
            Map.ofEntries(
                    Map.entry("working", WORKING),
                    Map.entry("waiting", WAITING),
                    Map.entry("background", BACKGROUND),
                    Map.entry("idle", IDLE));

    private final String value;
    private final Value variant;

    private CodeSessionActivityDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CodeSessionActivityDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CodeSessionActivityDto of(String value) {
        CodeSessionActivityDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CodeSessionActivityDto(value, Value._UNKNOWN);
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
                    "unknown CodeSessionActivityDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CodeSessionActivityDto
                && Objects.equals(value, ((CodeSessionActivityDto) o).value);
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
        /** The {@code WORKING} constant. */
        WORKING,
        /** The {@code WAITING} constant. */
        WAITING,
        /** The {@code BACKGROUND} constant. */
        BACKGROUND,
        /** The {@code IDLE} constant. */
        IDLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code WORKING} constant. */
        WORKING,
        /** The {@code WAITING} constant. */
        WAITING,
        /** The {@code BACKGROUND} constant. */
        BACKGROUND,
        /** The {@code IDLE} constant. */
        IDLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
