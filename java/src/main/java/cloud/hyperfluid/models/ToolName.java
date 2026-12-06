// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The closed tool set. The two terminal tools end a turn.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ToolName implements ToQueryParam {
    /** The value {@code "search_logs"}. */
    public static final ToolName SEARCH_LOGS = new ToolName("search_logs", Value.SEARCH_LOGS);

    /** The value {@code "get_metrics"}. */
    public static final ToolName GET_METRICS = new ToolName("get_metrics", Value.GET_METRICS);

    /** The value {@code "get_app_status"}. */
    public static final ToolName GET_APP_STATUS =
            new ToolName("get_app_status", Value.GET_APP_STATUS);

    /** The value {@code "list_deploys"}. */
    public static final ToolName LIST_DEPLOYS = new ToolName("list_deploys", Value.LIST_DEPLOYS);

    /** The value {@code "get_database_status"}. */
    public static final ToolName GET_DATABASE_STATUS =
            new ToolName("get_database_status", Value.GET_DATABASE_STATUS);

    /** The value {@code "map_environment"}. */
    public static final ToolName MAP_ENVIRONMENT =
            new ToolName("map_environment", Value.MAP_ENVIRONMENT);

    /** The value {@code "submit_findings"}. */
    public static final ToolName SUBMIT_FINDINGS =
            new ToolName("submit_findings", Value.SUBMIT_FINDINGS);

    /** The value {@code "submit_inconclusive"}. */
    public static final ToolName SUBMIT_INCONCLUSIVE =
            new ToolName("submit_inconclusive", Value.SUBMIT_INCONCLUSIVE);

    private static final Map<String, ToolName> constants =
            Map.ofEntries(
                    Map.entry("search_logs", SEARCH_LOGS),
                    Map.entry("get_metrics", GET_METRICS),
                    Map.entry("get_app_status", GET_APP_STATUS),
                    Map.entry("list_deploys", LIST_DEPLOYS),
                    Map.entry("get_database_status", GET_DATABASE_STATUS),
                    Map.entry("map_environment", MAP_ENVIRONMENT),
                    Map.entry("submit_findings", SUBMIT_FINDINGS),
                    Map.entry("submit_inconclusive", SUBMIT_INCONCLUSIVE));

    private final String value;
    private final Value variant;

    private ToolName(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ToolName holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ToolName of(String value) {
        ToolName constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ToolName(value, Value._UNKNOWN);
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
                    "unknown ToolName: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ToolName && Objects.equals(value, ((ToolName) o).value);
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
        /** The {@code SEARCH_LOGS} constant. */
        SEARCH_LOGS,
        /** The {@code GET_METRICS} constant. */
        GET_METRICS,
        /** The {@code GET_APP_STATUS} constant. */
        GET_APP_STATUS,
        /** The {@code LIST_DEPLOYS} constant. */
        LIST_DEPLOYS,
        /** The {@code GET_DATABASE_STATUS} constant. */
        GET_DATABASE_STATUS,
        /** The {@code MAP_ENVIRONMENT} constant. */
        MAP_ENVIRONMENT,
        /** The {@code SUBMIT_FINDINGS} constant. */
        SUBMIT_FINDINGS,
        /** The {@code SUBMIT_INCONCLUSIVE} constant. */
        SUBMIT_INCONCLUSIVE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SEARCH_LOGS} constant. */
        SEARCH_LOGS,
        /** The {@code GET_METRICS} constant. */
        GET_METRICS,
        /** The {@code GET_APP_STATUS} constant. */
        GET_APP_STATUS,
        /** The {@code LIST_DEPLOYS} constant. */
        LIST_DEPLOYS,
        /** The {@code GET_DATABASE_STATUS} constant. */
        GET_DATABASE_STATUS,
        /** The {@code MAP_ENVIRONMENT} constant. */
        MAP_ENVIRONMENT,
        /** The {@code SUBMIT_FINDINGS} constant. */
        SUBMIT_FINDINGS,
        /** The {@code SUBMIT_INCONCLUSIVE} constant. */
        SUBMIT_INCONCLUSIVE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
