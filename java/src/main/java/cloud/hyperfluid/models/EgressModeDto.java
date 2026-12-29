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
public final class EgressModeDto implements ToQueryParam {
    /** The value {@code "Off"}. */
    public static final EgressModeDto OFF = new EgressModeDto("Off", Value.OFF);

    /** The value {@code "Audit"}. */
    public static final EgressModeDto AUDIT = new EgressModeDto("Audit", Value.AUDIT);

    /** The value {@code "Enforced"}. */
    public static final EgressModeDto ENFORCED = new EgressModeDto("Enforced", Value.ENFORCED);

    private static final Map<String, EgressModeDto> constants =
            Map.ofEntries(
                    Map.entry("Off", OFF),
                    Map.entry("Audit", AUDIT),
                    Map.entry("Enforced", ENFORCED));

    private final String value;
    private final Value variant;

    private EgressModeDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EgressModeDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EgressModeDto of(String value) {
        EgressModeDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EgressModeDto(value, Value._UNKNOWN);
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
                    "unknown EgressModeDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EgressModeDto && Objects.equals(value, ((EgressModeDto) o).value);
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
        /** The {@code OFF} constant. */
        OFF,
        /** The {@code AUDIT} constant. */
        AUDIT,
        /** The {@code ENFORCED} constant. */
        ENFORCED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OFF} constant. */
        OFF,
        /** The {@code AUDIT} constant. */
        AUDIT,
        /** The {@code ENFORCED} constant. */
        ENFORCED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
