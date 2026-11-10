// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Finding severity, ordered so <code>&gt;=</code> means "at least as severe".
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class Severity implements ToQueryParam {
    /** The value {@code "unknown"}. */
    public static final Severity UNKNOWN = new Severity("unknown", Value.UNKNOWN);

    /** The value {@code "low"}. */
    public static final Severity LOW = new Severity("low", Value.LOW);

    /** The value {@code "medium"}. */
    public static final Severity MEDIUM = new Severity("medium", Value.MEDIUM);

    /** The value {@code "high"}. */
    public static final Severity HIGH = new Severity("high", Value.HIGH);

    /** The value {@code "critical"}. */
    public static final Severity CRITICAL = new Severity("critical", Value.CRITICAL);

    private static final Map<String, Severity> constants =
            Map.ofEntries(
                    Map.entry("unknown", UNKNOWN),
                    Map.entry("low", LOW),
                    Map.entry("medium", MEDIUM),
                    Map.entry("high", HIGH),
                    Map.entry("critical", CRITICAL));

    private final String value;
    private final Value variant;

    private Severity(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Severity holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Severity of(String value) {
        Severity constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Severity(value, Value._UNKNOWN);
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
                    "unknown Severity: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Severity && Objects.equals(value, ((Severity) o).value);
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
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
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
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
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
