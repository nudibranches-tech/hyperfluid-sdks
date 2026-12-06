// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * When a manual run of a pipeline starts (ADR-0084 D17).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TriggerAt implements ToQueryParam {
    /** The value {@code "now"}. */
    public static final TriggerAt NOW = new TriggerAt("now", Value.NOW);

    /** The value {@code "offpeak"}. */
    public static final TriggerAt OFFPEAK = new TriggerAt("offpeak", Value.OFFPEAK);

    private static final Map<String, TriggerAt> constants =
            Map.ofEntries(Map.entry("now", NOW), Map.entry("offpeak", OFFPEAK));

    private final String value;
    private final Value variant;

    private TriggerAt(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TriggerAt holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TriggerAt of(String value) {
        TriggerAt constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TriggerAt(value, Value._UNKNOWN);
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
                    "unknown TriggerAt: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TriggerAt && Objects.equals(value, ((TriggerAt) o).value);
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
        /** The {@code NOW} constant. */
        NOW,
        /** The {@code OFFPEAK} constant. */
        OFFPEAK
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOW} constant. */
        NOW,
        /** The {@code OFFPEAK} constant. */
        OFFPEAK,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
