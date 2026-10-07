// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Bounded chart vocabulary, kept close to Vega-Lite mark semantics so the renderer can be swapped
 * without respecifying every dashboard.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ChartType implements ToQueryParam {
    /** The value {@code "bar"}. */
    public static final ChartType BAR = new ChartType("bar", Value.BAR);

    /** The value {@code "line"}. */
    public static final ChartType LINE = new ChartType("line", Value.LINE);

    /** The value {@code "area"}. */
    public static final ChartType AREA = new ChartType("area", Value.AREA);

    /** The value {@code "pie"}. */
    public static final ChartType PIE = new ChartType("pie", Value.PIE);

    /** The value {@code "scatter"}. */
    public static final ChartType SCATTER = new ChartType("scatter", Value.SCATTER);

    /** The value {@code "table"}. */
    public static final ChartType TABLE = new ChartType("table", Value.TABLE);

    /** The value {@code "stat"}. */
    public static final ChartType STAT = new ChartType("stat", Value.STAT);

    /** The value {@code "text"}. */
    public static final ChartType TEXT = new ChartType("text", Value.TEXT);

    /** The value {@code "combo"}. */
    public static final ChartType COMBO = new ChartType("combo", Value.COMBO);

    private static final Map<String, ChartType> constants =
            Map.ofEntries(
                    Map.entry("bar", BAR),
                    Map.entry("line", LINE),
                    Map.entry("area", AREA),
                    Map.entry("pie", PIE),
                    Map.entry("scatter", SCATTER),
                    Map.entry("table", TABLE),
                    Map.entry("stat", STAT),
                    Map.entry("text", TEXT),
                    Map.entry("combo", COMBO));

    private final String value;
    private final Value variant;

    private ChartType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ChartType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ChartType of(String value) {
        ChartType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ChartType(value, Value._UNKNOWN);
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
                    "unknown ChartType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ChartType && Objects.equals(value, ((ChartType) o).value);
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
        /** The {@code BAR} constant. */
        BAR,
        /** The {@code LINE} constant. */
        LINE,
        /** The {@code AREA} constant. */
        AREA,
        /** The {@code PIE} constant. */
        PIE,
        /** The {@code SCATTER} constant. */
        SCATTER,
        /** The {@code TABLE} constant. */
        TABLE,
        /** The {@code STAT} constant. */
        STAT,
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code COMBO} constant. */
        COMBO
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BAR} constant. */
        BAR,
        /** The {@code LINE} constant. */
        LINE,
        /** The {@code AREA} constant. */
        AREA,
        /** The {@code PIE} constant. */
        PIE,
        /** The {@code SCATTER} constant. */
        SCATTER,
        /** The {@code TABLE} constant. */
        TABLE,
        /** The {@code STAT} constant. */
        STAT,
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code COMBO} constant. */
        COMBO,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
