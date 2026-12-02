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
public final class ArgocdHealthStatus implements ToQueryParam {
    /** The value {@code "healthy"}. */
    public static final ArgocdHealthStatus HEALTHY =
            new ArgocdHealthStatus("healthy", Value.HEALTHY);

    /** The value {@code "progressing"}. */
    public static final ArgocdHealthStatus PROGRESSING =
            new ArgocdHealthStatus("progressing", Value.PROGRESSING);

    /** The value {@code "degraded"}. */
    public static final ArgocdHealthStatus DEGRADED =
            new ArgocdHealthStatus("degraded", Value.DEGRADED);

    /** The value {@code "suspended"}. */
    public static final ArgocdHealthStatus SUSPENDED =
            new ArgocdHealthStatus("suspended", Value.SUSPENDED);

    /** The value {@code "missing"}. */
    public static final ArgocdHealthStatus MISSING =
            new ArgocdHealthStatus("missing", Value.MISSING);

    /** The value {@code "unknown"}. */
    public static final ArgocdHealthStatus UNKNOWN =
            new ArgocdHealthStatus("unknown", Value.UNKNOWN);

    private static final Map<String, ArgocdHealthStatus> constants =
            Map.ofEntries(
                    Map.entry("healthy", HEALTHY),
                    Map.entry("progressing", PROGRESSING),
                    Map.entry("degraded", DEGRADED),
                    Map.entry("suspended", SUSPENDED),
                    Map.entry("missing", MISSING),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private ArgocdHealthStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ArgocdHealthStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ArgocdHealthStatus of(String value) {
        ArgocdHealthStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ArgocdHealthStatus(value, Value._UNKNOWN);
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
                    "unknown ArgocdHealthStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ArgocdHealthStatus
                && Objects.equals(value, ((ArgocdHealthStatus) o).value);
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
        /** The {@code HEALTHY} constant. */
        HEALTHY,
        /** The {@code PROGRESSING} constant. */
        PROGRESSING,
        /** The {@code DEGRADED} constant. */
        DEGRADED,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code MISSING} constant. */
        MISSING,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code HEALTHY} constant. */
        HEALTHY,
        /** The {@code PROGRESSING} constant. */
        PROGRESSING,
        /** The {@code DEGRADED} constant. */
        DEGRADED,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code MISSING} constant. */
        MISSING,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
