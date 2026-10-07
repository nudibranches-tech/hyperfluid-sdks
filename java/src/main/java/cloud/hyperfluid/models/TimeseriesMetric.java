// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which counter <code>GET .../bifrost/timeseries</code> buckets over time.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TimeseriesMetric implements ToQueryParam {
    /** The value {@code "queries"}. */
    public static final TimeseriesMetric QUERIES = new TimeseriesMetric("queries", Value.QUERIES);

    /** The value {@code "rows"}. */
    public static final TimeseriesMetric ROWS = new TimeseriesMetric("rows", Value.ROWS);

    /** The value {@code "bytes"}. */
    public static final TimeseriesMetric BYTES = new TimeseriesMetric("bytes", Value.BYTES);

    private static final Map<String, TimeseriesMetric> constants =
            Map.ofEntries(
                    Map.entry("queries", QUERIES),
                    Map.entry("rows", ROWS),
                    Map.entry("bytes", BYTES));

    private final String value;
    private final Value variant;

    private TimeseriesMetric(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TimeseriesMetric holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TimeseriesMetric of(String value) {
        TimeseriesMetric constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TimeseriesMetric(value, Value._UNKNOWN);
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
                    "unknown TimeseriesMetric: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TimeseriesMetric && Objects.equals(value, ((TimeseriesMetric) o).value);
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
        /** The {@code QUERIES} constant. */
        QUERIES,
        /** The {@code ROWS} constant. */
        ROWS,
        /** The {@code BYTES} constant. */
        BYTES
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code QUERIES} constant. */
        QUERIES,
        /** The {@code ROWS} constant. */
        ROWS,
        /** The {@code BYTES} constant. */
        BYTES,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
