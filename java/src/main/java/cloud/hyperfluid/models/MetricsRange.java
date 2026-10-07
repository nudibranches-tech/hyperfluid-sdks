// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Time range selector for metrics and logs queries.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class MetricsRange implements ToQueryParam {
    /** The value {@code "5m"}. */
    public static final MetricsRange VALUE_5M = new MetricsRange("5m", Value.VALUE_5M);

    /** The value {@code "15m"}. */
    public static final MetricsRange VALUE_15M = new MetricsRange("15m", Value.VALUE_15M);

    /** The value {@code "30m"}. */
    public static final MetricsRange VALUE_30M = new MetricsRange("30m", Value.VALUE_30M);

    /** The value {@code "1h"}. */
    public static final MetricsRange VALUE_1H = new MetricsRange("1h", Value.VALUE_1H);

    /** The value {@code "6h"}. */
    public static final MetricsRange VALUE_6H = new MetricsRange("6h", Value.VALUE_6H);

    /** The value {@code "24h"}. */
    public static final MetricsRange VALUE_24H = new MetricsRange("24h", Value.VALUE_24H);

    /** The value {@code "7d"}. */
    public static final MetricsRange VALUE_7D = new MetricsRange("7d", Value.VALUE_7D);

    /** The value {@code "30d"}. */
    public static final MetricsRange VALUE_30D = new MetricsRange("30d", Value.VALUE_30D);

    private static final Map<String, MetricsRange> constants =
            Map.ofEntries(
                    Map.entry("5m", VALUE_5M),
                    Map.entry("15m", VALUE_15M),
                    Map.entry("30m", VALUE_30M),
                    Map.entry("1h", VALUE_1H),
                    Map.entry("6h", VALUE_6H),
                    Map.entry("24h", VALUE_24H),
                    Map.entry("7d", VALUE_7D),
                    Map.entry("30d", VALUE_30D));

    private final String value;
    private final Value variant;

    private MetricsRange(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown MetricsRange holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static MetricsRange of(String value) {
        MetricsRange constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new MetricsRange(value, Value._UNKNOWN);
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
                    "unknown MetricsRange: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof MetricsRange && Objects.equals(value, ((MetricsRange) o).value);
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
        /** The {@code VALUE_5M} constant. */
        VALUE_5M,
        /** The {@code VALUE_15M} constant. */
        VALUE_15M,
        /** The {@code VALUE_30M} constant. */
        VALUE_30M,
        /** The {@code VALUE_1H} constant. */
        VALUE_1H,
        /** The {@code VALUE_6H} constant. */
        VALUE_6H,
        /** The {@code VALUE_24H} constant. */
        VALUE_24H,
        /** The {@code VALUE_7D} constant. */
        VALUE_7D,
        /** The {@code VALUE_30D} constant. */
        VALUE_30D
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code VALUE_5M} constant. */
        VALUE_5M,
        /** The {@code VALUE_15M} constant. */
        VALUE_15M,
        /** The {@code VALUE_30M} constant. */
        VALUE_30M,
        /** The {@code VALUE_1H} constant. */
        VALUE_1H,
        /** The {@code VALUE_6H} constant. */
        VALUE_6H,
        /** The {@code VALUE_24H} constant. */
        VALUE_24H,
        /** The {@code VALUE_7D} constant. */
        VALUE_7D,
        /** The {@code VALUE_30D} constant. */
        VALUE_30D,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
