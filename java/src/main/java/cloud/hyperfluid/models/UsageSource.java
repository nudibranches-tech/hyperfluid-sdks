// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which store backs a consumption read. <code>Realtime</code> computes the window live from
 * VictoriaMetrics (fresh to the last scrape, bounded by its retention). <code>History</code> reads
 * the durable Postgres rollup (≤1h latency, survives TSDB eviction), the accounting source the PDF
 * report is pinned to. Unless the caller names one, a read takes the live store when it still holds
 * the whole window.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class UsageSource implements ToQueryParam {
    /** The value {@code "realtime"}. */
    public static final UsageSource REALTIME = new UsageSource("realtime", Value.REALTIME);

    /** The value {@code "history"}. */
    public static final UsageSource HISTORY = new UsageSource("history", Value.HISTORY);

    private static final Map<String, UsageSource> constants =
            Map.ofEntries(Map.entry("realtime", REALTIME), Map.entry("history", HISTORY));

    private final String value;
    private final Value variant;

    private UsageSource(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown UsageSource holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static UsageSource of(String value) {
        UsageSource constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new UsageSource(value, Value._UNKNOWN);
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
                    "unknown UsageSource: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof UsageSource && Objects.equals(value, ((UsageSource) o).value);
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
        /** The {@code REALTIME} constant. */
        REALTIME,
        /** The {@code HISTORY} constant. */
        HISTORY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code REALTIME} constant. */
        REALTIME,
        /** The {@code HISTORY} constant. */
        HISTORY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
