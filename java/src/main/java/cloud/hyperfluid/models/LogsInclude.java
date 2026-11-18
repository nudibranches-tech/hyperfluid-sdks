// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which parts of a logs answer the caller wants computed (ADR-0064 §4.1). <code>all</code>
 * (default) is the historical behaviour: entries, sources and histogram in one answer. <code>
 * entries</code> sends one query, <code>facets</code> sends the two facet queries and never the
 * entries query.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LogsInclude implements ToQueryParam {
    /** The value {@code "all"}. */
    public static final LogsInclude ALL = new LogsInclude("all", Value.ALL);

    /** The value {@code "entries"}. */
    public static final LogsInclude ENTRIES = new LogsInclude("entries", Value.ENTRIES);

    /** The value {@code "facets"}. */
    public static final LogsInclude FACETS = new LogsInclude("facets", Value.FACETS);

    private static final Map<String, LogsInclude> constants =
            Map.ofEntries(
                    Map.entry("all", ALL),
                    Map.entry("entries", ENTRIES),
                    Map.entry("facets", FACETS));

    private final String value;
    private final Value variant;

    private LogsInclude(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LogsInclude holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LogsInclude of(String value) {
        LogsInclude constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LogsInclude(value, Value._UNKNOWN);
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
                    "unknown LogsInclude: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LogsInclude && Objects.equals(value, ((LogsInclude) o).value);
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
        /** The {@code ALL} constant. */
        ALL,
        /** The {@code ENTRIES} constant. */
        ENTRIES,
        /** The {@code FACETS} constant. */
        FACETS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ALL} constant. */
        ALL,
        /** The {@code ENTRIES} constant. */
        ENTRIES,
        /** The {@code FACETS} constant. */
        FACETS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
