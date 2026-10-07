// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Falco's <code>priority</code> field, ordered most to least severe — the same order syslog/RFC
 * 5424 uses, which is what Falco itself follows.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RuntimeAlertPriority implements ToQueryParam {
    /** The value {@code "emergency"}. */
    public static final RuntimeAlertPriority EMERGENCY =
            new RuntimeAlertPriority("emergency", Value.EMERGENCY);

    /** The value {@code "alert"}. */
    public static final RuntimeAlertPriority ALERT = new RuntimeAlertPriority("alert", Value.ALERT);

    /** The value {@code "critical"}. */
    public static final RuntimeAlertPriority CRITICAL =
            new RuntimeAlertPriority("critical", Value.CRITICAL);

    /** The value {@code "error"}. */
    public static final RuntimeAlertPriority ERROR = new RuntimeAlertPriority("error", Value.ERROR);

    /** The value {@code "warning"}. */
    public static final RuntimeAlertPriority WARNING =
            new RuntimeAlertPriority("warning", Value.WARNING);

    /** The value {@code "notice"}. */
    public static final RuntimeAlertPriority NOTICE =
            new RuntimeAlertPriority("notice", Value.NOTICE);

    /** The value {@code "informational"}. */
    public static final RuntimeAlertPriority INFORMATIONAL =
            new RuntimeAlertPriority("informational", Value.INFORMATIONAL);

    /** The value {@code "debug"}. */
    public static final RuntimeAlertPriority DEBUG = new RuntimeAlertPriority("debug", Value.DEBUG);

    private static final Map<String, RuntimeAlertPriority> constants =
            Map.ofEntries(
                    Map.entry("emergency", EMERGENCY),
                    Map.entry("alert", ALERT),
                    Map.entry("critical", CRITICAL),
                    Map.entry("error", ERROR),
                    Map.entry("warning", WARNING),
                    Map.entry("notice", NOTICE),
                    Map.entry("informational", INFORMATIONAL),
                    Map.entry("debug", DEBUG));

    private final String value;
    private final Value variant;

    private RuntimeAlertPriority(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RuntimeAlertPriority holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RuntimeAlertPriority of(String value) {
        RuntimeAlertPriority constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RuntimeAlertPriority(value, Value._UNKNOWN);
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
                    "unknown RuntimeAlertPriority: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RuntimeAlertPriority
                && Objects.equals(value, ((RuntimeAlertPriority) o).value);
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
        /** The {@code EMERGENCY} constant. */
        EMERGENCY,
        /** The {@code ALERT} constant. */
        ALERT,
        /** The {@code CRITICAL} constant. */
        CRITICAL,
        /** The {@code ERROR} constant. */
        ERROR,
        /** The {@code WARNING} constant. */
        WARNING,
        /** The {@code NOTICE} constant. */
        NOTICE,
        /** The {@code INFORMATIONAL} constant. */
        INFORMATIONAL,
        /** The {@code DEBUG} constant. */
        DEBUG
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code EMERGENCY} constant. */
        EMERGENCY,
        /** The {@code ALERT} constant. */
        ALERT,
        /** The {@code CRITICAL} constant. */
        CRITICAL,
        /** The {@code ERROR} constant. */
        ERROR,
        /** The {@code WARNING} constant. */
        WARNING,
        /** The {@code NOTICE} constant. */
        NOTICE,
        /** The {@code INFORMATIONAL} constant. */
        INFORMATIONAL,
        /** The {@code DEBUG} constant. */
        DEBUG,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
