// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a rule comes from.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RuleOrigin implements ToQueryParam {
    /** The value {@code "preset"}. */
    public static final RuleOrigin PRESET = new RuleOrigin("preset", Value.PRESET);

    /** The value {@code "platform"}. */
    public static final RuleOrigin PLATFORM = new RuleOrigin("platform", Value.PLATFORM);

    /** The value {@code "organization"}. */
    public static final RuleOrigin ORGANIZATION =
            new RuleOrigin("organization", Value.ORGANIZATION);

    private static final Map<String, RuleOrigin> constants =
            Map.ofEntries(
                    Map.entry("preset", PRESET),
                    Map.entry("platform", PLATFORM),
                    Map.entry("organization", ORGANIZATION));

    private final String value;
    private final Value variant;

    private RuleOrigin(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RuleOrigin holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RuleOrigin of(String value) {
        RuleOrigin constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RuleOrigin(value, Value._UNKNOWN);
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
                    "unknown RuleOrigin: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RuleOrigin && Objects.equals(value, ((RuleOrigin) o).value);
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
        /** The {@code PRESET} constant. */
        PRESET,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PRESET} constant. */
        PRESET,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
