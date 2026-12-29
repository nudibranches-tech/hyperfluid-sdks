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
public final class FlinkUpgradeModeDto implements ToQueryParam {
    /** The value {@code "savepoint"}. */
    public static final FlinkUpgradeModeDto SAVEPOINT =
            new FlinkUpgradeModeDto("savepoint", Value.SAVEPOINT);

    /** The value {@code "last_state"}. */
    public static final FlinkUpgradeModeDto LAST_STATE =
            new FlinkUpgradeModeDto("last_state", Value.LAST_STATE);

    /** The value {@code "stateless"}. */
    public static final FlinkUpgradeModeDto STATELESS =
            new FlinkUpgradeModeDto("stateless", Value.STATELESS);

    private static final Map<String, FlinkUpgradeModeDto> constants =
            Map.ofEntries(
                    Map.entry("savepoint", SAVEPOINT),
                    Map.entry("last_state", LAST_STATE),
                    Map.entry("stateless", STATELESS));

    private final String value;
    private final Value variant;

    private FlinkUpgradeModeDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown FlinkUpgradeModeDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FlinkUpgradeModeDto of(String value) {
        FlinkUpgradeModeDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new FlinkUpgradeModeDto(value, Value._UNKNOWN);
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
                    "unknown FlinkUpgradeModeDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FlinkUpgradeModeDto
                && Objects.equals(value, ((FlinkUpgradeModeDto) o).value);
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
        /** The {@code SAVEPOINT} constant. */
        SAVEPOINT,
        /** The {@code LAST_STATE} constant. */
        LAST_STATE,
        /** The {@code STATELESS} constant. */
        STATELESS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SAVEPOINT} constant. */
        SAVEPOINT,
        /** The {@code LAST_STATE} constant. */
        LAST_STATE,
        /** The {@code STATELESS} constant. */
        STATELESS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
