// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Table verbs every authenticated principal holds on a data dock without a grant. Only <code>all
 * </code> is accepted on update; unset means <code>all</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DataAccessBaseline implements ToQueryParam {
    /** The value {@code "none"}. */
    public static final DataAccessBaseline NONE = new DataAccessBaseline("none", Value.NONE);

    /** The value {@code "describe"}. */
    public static final DataAccessBaseline DESCRIBE =
            new DataAccessBaseline("describe", Value.DESCRIBE);

    /** The value {@code "select"}. */
    public static final DataAccessBaseline SELECT = new DataAccessBaseline("select", Value.SELECT);

    /** The value {@code "all"}. */
    public static final DataAccessBaseline ALL = new DataAccessBaseline("all", Value.ALL);

    private static final Map<String, DataAccessBaseline> constants =
            Map.ofEntries(
                    Map.entry("none", NONE),
                    Map.entry("describe", DESCRIBE),
                    Map.entry("select", SELECT),
                    Map.entry("all", ALL));

    private final String value;
    private final Value variant;

    private DataAccessBaseline(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DataAccessBaseline holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DataAccessBaseline of(String value) {
        DataAccessBaseline constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DataAccessBaseline(value, Value._UNKNOWN);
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
                    "unknown DataAccessBaseline: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DataAccessBaseline
                && Objects.equals(value, ((DataAccessBaseline) o).value);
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
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code DESCRIBE} constant. */
        DESCRIBE,
        /** The {@code SELECT} constant. */
        SELECT,
        /** The {@code ALL} constant. */
        ALL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code DESCRIBE} constant. */
        DESCRIBE,
        /** The {@code SELECT} constant. */
        SELECT,
        /** The {@code ALL} constant. */
        ALL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
