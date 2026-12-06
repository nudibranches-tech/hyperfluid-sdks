// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A closed list of screens a fix can point at; a fix never carries a command.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class FixTarget implements ToQueryParam {
    /** The value {@code "app_environment"}. */
    public static final FixTarget APP_ENVIRONMENT =
            new FixTarget("app_environment", Value.APP_ENVIRONMENT);

    /** The value {@code "app_workload"}. */
    public static final FixTarget APP_WORKLOAD = new FixTarget("app_workload", Value.APP_WORKLOAD);

    /** The value {@code "app_deploys"}. */
    public static final FixTarget APP_DEPLOYS = new FixTarget("app_deploys", Value.APP_DEPLOYS);

    /** The value {@code "database_overview"}. */
    public static final FixTarget DATABASE_OVERVIEW =
            new FixTarget("database_overview", Value.DATABASE_OVERVIEW);

    /** The value {@code "database_metrics"}. */
    public static final FixTarget DATABASE_METRICS =
            new FixTarget("database_metrics", Value.DATABASE_METRICS);

    private static final Map<String, FixTarget> constants =
            Map.ofEntries(
                    Map.entry("app_environment", APP_ENVIRONMENT),
                    Map.entry("app_workload", APP_WORKLOAD),
                    Map.entry("app_deploys", APP_DEPLOYS),
                    Map.entry("database_overview", DATABASE_OVERVIEW),
                    Map.entry("database_metrics", DATABASE_METRICS));

    private final String value;
    private final Value variant;

    private FixTarget(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown FixTarget holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FixTarget of(String value) {
        FixTarget constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new FixTarget(value, Value._UNKNOWN);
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
                    "unknown FixTarget: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FixTarget && Objects.equals(value, ((FixTarget) o).value);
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
        /** The {@code APP_ENVIRONMENT} constant. */
        APP_ENVIRONMENT,
        /** The {@code APP_WORKLOAD} constant. */
        APP_WORKLOAD,
        /** The {@code APP_DEPLOYS} constant. */
        APP_DEPLOYS,
        /** The {@code DATABASE_OVERVIEW} constant. */
        DATABASE_OVERVIEW,
        /** The {@code DATABASE_METRICS} constant. */
        DATABASE_METRICS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code APP_ENVIRONMENT} constant. */
        APP_ENVIRONMENT,
        /** The {@code APP_WORKLOAD} constant. */
        APP_WORKLOAD,
        /** The {@code APP_DEPLOYS} constant. */
        APP_DEPLOYS,
        /** The {@code DATABASE_OVERVIEW} constant. */
        DATABASE_OVERVIEW,
        /** The {@code DATABASE_METRICS} constant. */
        DATABASE_METRICS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
