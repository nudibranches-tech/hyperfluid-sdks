// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Sortable columns of the query history list (a scheduled query's runs, or a user's own history). A
 * closed vocabulary: the repository maps each variant to a fixed <code>ORDER BY</code> fragment, so
 * caller input never reaches the SQL.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class QueryHistorySort implements ToQueryParam {
    /** The value {@code "created_at"}. */
    public static final QueryHistorySort CREATED_AT =
            new QueryHistorySort("created_at", Value.CREATED_AT);

    /** The value {@code "status"}. */
    public static final QueryHistorySort STATUS = new QueryHistorySort("status", Value.STATUS);

    /** The value {@code "execution_time_ms"}. */
    public static final QueryHistorySort EXECUTION_TIME_MS =
            new QueryHistorySort("execution_time_ms", Value.EXECUTION_TIME_MS);

    /** The value {@code "rows_returned"}. */
    public static final QueryHistorySort ROWS_RETURNED =
            new QueryHistorySort("rows_returned", Value.ROWS_RETURNED);

    private static final Map<String, QueryHistorySort> constants =
            Map.ofEntries(
                    Map.entry("created_at", CREATED_AT),
                    Map.entry("status", STATUS),
                    Map.entry("execution_time_ms", EXECUTION_TIME_MS),
                    Map.entry("rows_returned", ROWS_RETURNED));

    private final String value;
    private final Value variant;

    private QueryHistorySort(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown QueryHistorySort holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static QueryHistorySort of(String value) {
        QueryHistorySort constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new QueryHistorySort(value, Value._UNKNOWN);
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
                    "unknown QueryHistorySort: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof QueryHistorySort && Objects.equals(value, ((QueryHistorySort) o).value);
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
        /** The {@code CREATED_AT} constant. */
        CREATED_AT,
        /** The {@code STATUS} constant. */
        STATUS,
        /** The {@code EXECUTION_TIME_MS} constant. */
        EXECUTION_TIME_MS,
        /** The {@code ROWS_RETURNED} constant. */
        ROWS_RETURNED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CREATED_AT} constant. */
        CREATED_AT,
        /** The {@code STATUS} constant. */
        STATUS,
        /** The {@code EXECUTION_TIME_MS} constant. */
        EXECUTION_TIME_MS,
        /** The {@code ROWS_RETURNED} constant. */
        ROWS_RETURNED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
