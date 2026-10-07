// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Medallion architecture tiers for data lake house governance
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class MedallionTier implements ToQueryParam {
    /** The value {@code "bronze"}. */
    public static final MedallionTier BRONZE = new MedallionTier("bronze", Value.BRONZE);

    /** The value {@code "silver"}. */
    public static final MedallionTier SILVER = new MedallionTier("silver", Value.SILVER);

    /** The value {@code "gold"}. */
    public static final MedallionTier GOLD = new MedallionTier("gold", Value.GOLD);

    private static final Map<String, MedallionTier> constants =
            Map.ofEntries(
                    Map.entry("bronze", BRONZE),
                    Map.entry("silver", SILVER),
                    Map.entry("gold", GOLD));

    private final String value;
    private final Value variant;

    private MedallionTier(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown MedallionTier holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static MedallionTier of(String value) {
        MedallionTier constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new MedallionTier(value, Value._UNKNOWN);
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
                    "unknown MedallionTier: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof MedallionTier && Objects.equals(value, ((MedallionTier) o).value);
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
        /** The {@code BRONZE} constant. */
        BRONZE,
        /** The {@code SILVER} constant. */
        SILVER,
        /** The {@code GOLD} constant. */
        GOLD
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BRONZE} constant. */
        BRONZE,
        /** The {@code SILVER} constant. */
        SILVER,
        /** The {@code GOLD} constant. */
        GOLD,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
