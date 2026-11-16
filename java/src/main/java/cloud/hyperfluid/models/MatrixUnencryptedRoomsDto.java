// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Whether the bot answers in unencrypted rooms.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class MatrixUnencryptedRoomsDto implements ToQueryParam {
    /** The value {@code "never"}. */
    public static final MatrixUnencryptedRoomsDto NEVER =
            new MatrixUnencryptedRoomsDto("never", Value.NEVER);

    /** The value {@code "allowlisted"}. */
    public static final MatrixUnencryptedRoomsDto ALLOWLISTED =
            new MatrixUnencryptedRoomsDto("allowlisted", Value.ALLOWLISTED);

    /** The value {@code "any"}. */
    public static final MatrixUnencryptedRoomsDto ANY =
            new MatrixUnencryptedRoomsDto("any", Value.ANY);

    private static final Map<String, MatrixUnencryptedRoomsDto> constants =
            Map.ofEntries(
                    Map.entry("never", NEVER),
                    Map.entry("allowlisted", ALLOWLISTED),
                    Map.entry("any", ANY));

    private final String value;
    private final Value variant;

    private MatrixUnencryptedRoomsDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown MatrixUnencryptedRoomsDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static MatrixUnencryptedRoomsDto of(String value) {
        MatrixUnencryptedRoomsDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new MatrixUnencryptedRoomsDto(value, Value._UNKNOWN);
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
                    "unknown MatrixUnencryptedRoomsDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof MatrixUnencryptedRoomsDto
                && Objects.equals(value, ((MatrixUnencryptedRoomsDto) o).value);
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
        /** The {@code NEVER} constant. */
        NEVER,
        /** The {@code ALLOWLISTED} constant. */
        ALLOWLISTED,
        /** The {@code ANY} constant. */
        ANY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NEVER} constant. */
        NEVER,
        /** The {@code ALLOWLISTED} constant. */
        ALLOWLISTED,
        /** The {@code ANY} constant. */
        ANY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
