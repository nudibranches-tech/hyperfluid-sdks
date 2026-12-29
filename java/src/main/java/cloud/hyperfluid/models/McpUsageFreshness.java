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
public final class McpUsageFreshness implements ToQueryParam {
    /** The value {@code "current"}. */
    public static final McpUsageFreshness CURRENT = new McpUsageFreshness("current", Value.CURRENT);

    /** The value {@code "late"}. */
    public static final McpUsageFreshness LATE = new McpUsageFreshness("late", Value.LATE);

    private static final Map<String, McpUsageFreshness> constants =
            Map.ofEntries(Map.entry("current", CURRENT), Map.entry("late", LATE));

    private final String value;
    private final Value variant;

    private McpUsageFreshness(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown McpUsageFreshness holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static McpUsageFreshness of(String value) {
        McpUsageFreshness constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new McpUsageFreshness(value, Value._UNKNOWN);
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
                    "unknown McpUsageFreshness: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof McpUsageFreshness
                && Objects.equals(value, ((McpUsageFreshness) o).value);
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
        /** The {@code CURRENT} constant. */
        CURRENT,
        /** The {@code LATE} constant. */
        LATE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CURRENT} constant. */
        CURRENT,
        /** The {@code LATE} constant. */
        LATE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
