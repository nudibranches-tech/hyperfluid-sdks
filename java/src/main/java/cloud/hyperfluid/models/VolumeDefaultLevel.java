// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The catalogue level a default comes from (ADR-0056 D5 levels 2-4). Levels 5-6 (Helm fallback,
 * cluster default) are reported as no default: the platform chooses.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VolumeDefaultLevel implements ToQueryParam {
    /** The value {@code "Harbor"}. */
    public static final VolumeDefaultLevel HARBOR = new VolumeDefaultLevel("Harbor", Value.HARBOR);

    /** The value {@code "Organization"}. */
    public static final VolumeDefaultLevel ORGANIZATION =
            new VolumeDefaultLevel("Organization", Value.ORGANIZATION);

    /** The value {@code "Platform"}. */
    public static final VolumeDefaultLevel PLATFORM =
            new VolumeDefaultLevel("Platform", Value.PLATFORM);

    private static final Map<String, VolumeDefaultLevel> constants =
            Map.ofEntries(
                    Map.entry("Harbor", HARBOR),
                    Map.entry("Organization", ORGANIZATION),
                    Map.entry("Platform", PLATFORM));

    private final String value;
    private final Value variant;

    private VolumeDefaultLevel(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VolumeDefaultLevel holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VolumeDefaultLevel of(String value) {
        VolumeDefaultLevel constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VolumeDefaultLevel(value, Value._UNKNOWN);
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
                    "unknown VolumeDefaultLevel: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VolumeDefaultLevel
                && Objects.equals(value, ((VolumeDefaultLevel) o).value);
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
        /** The {@code HARBOR} constant. */
        HARBOR,
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION,
        /** The {@code PLATFORM} constant. */
        PLATFORM
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code HARBOR} constant. */
        HARBOR,
        /** The {@code ORGANIZATION} constant. */
        ORGANIZATION,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
