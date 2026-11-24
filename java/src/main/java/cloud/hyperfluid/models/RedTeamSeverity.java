// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The five-step scale of <code>report-schema.json</code>, ordered.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RedTeamSeverity implements ToQueryParam {
    /** The value {@code "informational"}. */
    public static final RedTeamSeverity INFORMATIONAL =
            new RedTeamSeverity("informational", Value.INFORMATIONAL);

    /** The value {@code "low"}. */
    public static final RedTeamSeverity LOW = new RedTeamSeverity("low", Value.LOW);

    /** The value {@code "medium"}. */
    public static final RedTeamSeverity MEDIUM = new RedTeamSeverity("medium", Value.MEDIUM);

    /** The value {@code "high"}. */
    public static final RedTeamSeverity HIGH = new RedTeamSeverity("high", Value.HIGH);

    /** The value {@code "critical"}. */
    public static final RedTeamSeverity CRITICAL = new RedTeamSeverity("critical", Value.CRITICAL);

    private static final Map<String, RedTeamSeverity> constants =
            Map.ofEntries(
                    Map.entry("informational", INFORMATIONAL),
                    Map.entry("low", LOW),
                    Map.entry("medium", MEDIUM),
                    Map.entry("high", HIGH),
                    Map.entry("critical", CRITICAL));

    private final String value;
    private final Value variant;

    private RedTeamSeverity(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RedTeamSeverity holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RedTeamSeverity of(String value) {
        RedTeamSeverity constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RedTeamSeverity(value, Value._UNKNOWN);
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
                    "unknown RedTeamSeverity: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RedTeamSeverity && Objects.equals(value, ((RedTeamSeverity) o).value);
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
        /** The {@code INFORMATIONAL} constant. */
        INFORMATIONAL,
        /** The {@code LOW} constant. */
        LOW,
        /** The {@code MEDIUM} constant. */
        MEDIUM,
        /** The {@code HIGH} constant. */
        HIGH,
        /** The {@code CRITICAL} constant. */
        CRITICAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INFORMATIONAL} constant. */
        INFORMATIONAL,
        /** The {@code LOW} constant. */
        LOW,
        /** The {@code MEDIUM} constant. */
        MEDIUM,
        /** The {@code HIGH} constant. */
        HIGH,
        /** The {@code CRITICAL} constant. */
        CRITICAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
