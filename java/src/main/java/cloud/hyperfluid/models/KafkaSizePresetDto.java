// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A sizing preset: brokers, replication, storage and resources chosen together.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class KafkaSizePresetDto implements ToQueryParam {
    /** The value {@code "dev"}. */
    public static final KafkaSizePresetDto DEV = new KafkaSizePresetDto("dev", Value.DEV);

    /** The value {@code "standard"}. */
    public static final KafkaSizePresetDto STANDARD =
            new KafkaSizePresetDto("standard", Value.STANDARD);

    /** The value {@code "ha"}. */
    public static final KafkaSizePresetDto HA = new KafkaSizePresetDto("ha", Value.HA);

    private static final Map<String, KafkaSizePresetDto> constants =
            Map.ofEntries(
                    Map.entry("dev", DEV), Map.entry("standard", STANDARD), Map.entry("ha", HA));

    private final String value;
    private final Value variant;

    private KafkaSizePresetDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown KafkaSizePresetDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static KafkaSizePresetDto of(String value) {
        KafkaSizePresetDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new KafkaSizePresetDto(value, Value._UNKNOWN);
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
                    "unknown KafkaSizePresetDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof KafkaSizePresetDto
                && Objects.equals(value, ((KafkaSizePresetDto) o).value);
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
        /** The {@code DEV} constant. */
        DEV,
        /** The {@code STANDARD} constant. */
        STANDARD,
        /** The {@code HA} constant. */
        HA
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DEV} constant. */
        DEV,
        /** The {@code STANDARD} constant. */
        STANDARD,
        /** The {@code HA} constant. */
        HA,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
