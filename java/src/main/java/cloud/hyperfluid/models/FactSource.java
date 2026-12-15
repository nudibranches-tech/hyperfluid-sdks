// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a fact was read.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class FactSource implements ToQueryParam {
    /** The value {@code "settings"}. */
    public static final FactSource SETTINGS = new FactSource("settings", Value.SETTINGS);

    /** The value {@code "spec"}. */
    public static final FactSource SPEC = new FactSource("spec", Value.SPEC);

    /** The value {@code "dockerfile"}. */
    public static final FactSource DOCKERFILE = new FactSource("dockerfile", Value.DOCKERFILE);

    /** The value {@code "migrations"}. */
    public static final FactSource MIGRATIONS = new FactSource("migrations", Value.MIGRATIONS);

    /** The value {@code "template"}. */
    public static final FactSource TEMPLATE = new FactSource("template", Value.TEMPLATE);

    /** The value {@code "release"}. */
    public static final FactSource RELEASE = new FactSource("release", Value.RELEASE);

    /** The value {@code "platform"}. */
    public static final FactSource PLATFORM = new FactSource("platform", Value.PLATFORM);

    private static final Map<String, FactSource> constants =
            Map.ofEntries(
                    Map.entry("settings", SETTINGS),
                    Map.entry("spec", SPEC),
                    Map.entry("dockerfile", DOCKERFILE),
                    Map.entry("migrations", MIGRATIONS),
                    Map.entry("template", TEMPLATE),
                    Map.entry("release", RELEASE),
                    Map.entry("platform", PLATFORM));

    private final String value;
    private final Value variant;

    private FactSource(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown FactSource holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FactSource of(String value) {
        FactSource constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new FactSource(value, Value._UNKNOWN);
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
                    "unknown FactSource: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FactSource && Objects.equals(value, ((FactSource) o).value);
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
        /** The {@code SETTINGS} constant. */
        SETTINGS,
        /** The {@code SPEC} constant. */
        SPEC,
        /** The {@code DOCKERFILE} constant. */
        DOCKERFILE,
        /** The {@code MIGRATIONS} constant. */
        MIGRATIONS,
        /** The {@code TEMPLATE} constant. */
        TEMPLATE,
        /** The {@code RELEASE} constant. */
        RELEASE,
        /** The {@code PLATFORM} constant. */
        PLATFORM
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SETTINGS} constant. */
        SETTINGS,
        /** The {@code SPEC} constant. */
        SPEC,
        /** The {@code DOCKERFILE} constant. */
        DOCKERFILE,
        /** The {@code MIGRATIONS} constant. */
        MIGRATIONS,
        /** The {@code TEMPLATE} constant. */
        TEMPLATE,
        /** The {@code RELEASE} constant. */
        RELEASE,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
