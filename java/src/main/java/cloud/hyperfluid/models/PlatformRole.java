// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a platform component does for the environment (ADR-0080). Clients decode it tolerantly: a
 * later release may add a value.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PlatformRole implements ToQueryParam {
    /** The value {@code "monitoring"}. */
    public static final PlatformRole MONITORING = new PlatformRole("monitoring", Value.MONITORING);

    /** The value {@code "health_check"}. */
    public static final PlatformRole HEALTH_CHECK =
            new PlatformRole("health_check", Value.HEALTH_CHECK);

    /** The value {@code "database_operator"}. */
    public static final PlatformRole DATABASE_OPERATOR =
            new PlatformRole("database_operator", Value.DATABASE_OPERATOR);

    /** The value {@code "kubernetes_api"}. */
    public static final PlatformRole KUBERNETES_API =
            new PlatformRole("kubernetes_api", Value.KUBERNETES_API);

    /** The value {@code "hyperfluid_core"}. */
    public static final PlatformRole HYPERFLUID_CORE =
            new PlatformRole("hyperfluid_core", Value.HYPERFLUID_CORE);

    /** The value {@code "dns"}. */
    public static final PlatformRole DNS = new PlatformRole("dns", Value.DNS);

    /** The value {@code "other"}. */
    public static final PlatformRole OTHER = new PlatformRole("other", Value.OTHER);

    private static final Map<String, PlatformRole> constants =
            Map.ofEntries(
                    Map.entry("monitoring", MONITORING),
                    Map.entry("health_check", HEALTH_CHECK),
                    Map.entry("database_operator", DATABASE_OPERATOR),
                    Map.entry("kubernetes_api", KUBERNETES_API),
                    Map.entry("hyperfluid_core", HYPERFLUID_CORE),
                    Map.entry("dns", DNS),
                    Map.entry("other", OTHER));

    private final String value;
    private final Value variant;

    private PlatformRole(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PlatformRole holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PlatformRole of(String value) {
        PlatformRole constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PlatformRole(value, Value._UNKNOWN);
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
                    "unknown PlatformRole: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PlatformRole && Objects.equals(value, ((PlatformRole) o).value);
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
        /** The {@code MONITORING} constant. */
        MONITORING,
        /** The {@code HEALTH_CHECK} constant. */
        HEALTH_CHECK,
        /** The {@code DATABASE_OPERATOR} constant. */
        DATABASE_OPERATOR,
        /** The {@code KUBERNETES_API} constant. */
        KUBERNETES_API,
        /** The {@code HYPERFLUID_CORE} constant. */
        HYPERFLUID_CORE,
        /** The {@code DNS} constant. */
        DNS,
        /** The {@code OTHER} constant. */
        OTHER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MONITORING} constant. */
        MONITORING,
        /** The {@code HEALTH_CHECK} constant. */
        HEALTH_CHECK,
        /** The {@code DATABASE_OPERATOR} constant. */
        DATABASE_OPERATOR,
        /** The {@code KUBERNETES_API} constant. */
        KUBERNETES_API,
        /** The {@code HYPERFLUID_CORE} constant. */
        HYPERFLUID_CORE,
        /** The {@code DNS} constant. */
        DNS,
        /** The {@code OTHER} constant. */
        OTHER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
