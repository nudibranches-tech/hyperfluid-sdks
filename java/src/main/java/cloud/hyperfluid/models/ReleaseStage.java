// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where the release that carries an applied Change stands.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ReleaseStage implements ToQueryParam {
    /** The value {@code "building"}. */
    public static final ReleaseStage BUILDING = new ReleaseStage("building", Value.BUILDING);

    /** The value {@code "built"}. */
    public static final ReleaseStage BUILT = new ReleaseStage("built", Value.BUILT);

    /** The value {@code "on_staging"}. */
    public static final ReleaseStage ON_STAGING = new ReleaseStage("on_staging", Value.ON_STAGING);

    /** The value {@code "signed_off"}. */
    public static final ReleaseStage SIGNED_OFF = new ReleaseStage("signed_off", Value.SIGNED_OFF);

    /** The value {@code "in_production"}. */
    public static final ReleaseStage IN_PRODUCTION =
            new ReleaseStage("in_production", Value.IN_PRODUCTION);

    /** The value {@code "replaced"}. */
    public static final ReleaseStage REPLACED = new ReleaseStage("replaced", Value.REPLACED);

    /** The value {@code "failed"}. */
    public static final ReleaseStage FAILED = new ReleaseStage("failed", Value.FAILED);

    /** The value {@code "superseded"}. */
    public static final ReleaseStage SUPERSEDED = new ReleaseStage("superseded", Value.SUPERSEDED);

    private static final Map<String, ReleaseStage> constants =
            Map.ofEntries(
                    Map.entry("building", BUILDING),
                    Map.entry("built", BUILT),
                    Map.entry("on_staging", ON_STAGING),
                    Map.entry("signed_off", SIGNED_OFF),
                    Map.entry("in_production", IN_PRODUCTION),
                    Map.entry("replaced", REPLACED),
                    Map.entry("failed", FAILED),
                    Map.entry("superseded", SUPERSEDED));

    private final String value;
    private final Value variant;

    private ReleaseStage(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ReleaseStage holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ReleaseStage of(String value) {
        ReleaseStage constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ReleaseStage(value, Value._UNKNOWN);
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
                    "unknown ReleaseStage: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ReleaseStage && Objects.equals(value, ((ReleaseStage) o).value);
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
        /** The {@code BUILDING} constant. */
        BUILDING,
        /** The {@code BUILT} constant. */
        BUILT,
        /** The {@code ON_STAGING} constant. */
        ON_STAGING,
        /** The {@code SIGNED_OFF} constant. */
        SIGNED_OFF,
        /** The {@code IN_PRODUCTION} constant. */
        IN_PRODUCTION,
        /** The {@code REPLACED} constant. */
        REPLACED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code SUPERSEDED} constant. */
        SUPERSEDED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BUILDING} constant. */
        BUILDING,
        /** The {@code BUILT} constant. */
        BUILT,
        /** The {@code ON_STAGING} constant. */
        ON_STAGING,
        /** The {@code SIGNED_OFF} constant. */
        SIGNED_OFF,
        /** The {@code IN_PRODUCTION} constant. */
        IN_PRODUCTION,
        /** The {@code REPLACED} constant. */
        REPLACED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code SUPERSEDED} constant. */
        SUPERSEDED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
