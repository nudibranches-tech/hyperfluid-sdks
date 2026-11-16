// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which invitations the bot accepts.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class MatrixAutoJoinDto implements ToQueryParam {
    /** The value {@code "allowlisted"}. */
    public static final MatrixAutoJoinDto ALLOWLISTED =
            new MatrixAutoJoinDto("allowlisted", Value.ALLOWLISTED);

    /** The value {@code "invited"}. */
    public static final MatrixAutoJoinDto INVITED = new MatrixAutoJoinDto("invited", Value.INVITED);

    /** The value {@code "never"}. */
    public static final MatrixAutoJoinDto NEVER = new MatrixAutoJoinDto("never", Value.NEVER);

    private static final Map<String, MatrixAutoJoinDto> constants =
            Map.ofEntries(
                    Map.entry("allowlisted", ALLOWLISTED),
                    Map.entry("invited", INVITED),
                    Map.entry("never", NEVER));

    private final String value;
    private final Value variant;

    private MatrixAutoJoinDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown MatrixAutoJoinDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static MatrixAutoJoinDto of(String value) {
        MatrixAutoJoinDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new MatrixAutoJoinDto(value, Value._UNKNOWN);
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
                    "unknown MatrixAutoJoinDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof MatrixAutoJoinDto
                && Objects.equals(value, ((MatrixAutoJoinDto) o).value);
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
        /** The {@code ALLOWLISTED} constant. */
        ALLOWLISTED,
        /** The {@code INVITED} constant. */
        INVITED,
        /** The {@code NEVER} constant. */
        NEVER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ALLOWLISTED} constant. */
        ALLOWLISTED,
        /** The {@code INVITED} constant. */
        INVITED,
        /** The {@code NEVER} constant. */
        NEVER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
