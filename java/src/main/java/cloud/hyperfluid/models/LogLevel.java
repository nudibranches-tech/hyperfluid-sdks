// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Log severity filter (ADR-0020, Decision 3).
 *
 * <p>Maps to a STATIC LogsQL clause (see <code>logsql::level_clause</code>) — it never interpolates
 * user text, so it adds zero injection surface. The mapping is a case-insensitive prefix-token
 * heuristic over the unstructured message text (platform binaries do not emit structured levels —
 * see the ADR non-goals), so false positives (a line merely containing the word "error") are
 * accepted.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LogLevel implements ToQueryParam {
    /** The value {@code "error"}. */
    public static final LogLevel ERROR = new LogLevel("error", Value.ERROR);

    /** The value {@code "warn"}. */
    public static final LogLevel WARN = new LogLevel("warn", Value.WARN);

    /** The value {@code "info"}. */
    public static final LogLevel INFO = new LogLevel("info", Value.INFO);

    /** The value {@code "debug"}. */
    public static final LogLevel DEBUG = new LogLevel("debug", Value.DEBUG);

    private static final Map<String, LogLevel> constants =
            Map.ofEntries(
                    Map.entry("error", ERROR),
                    Map.entry("warn", WARN),
                    Map.entry("info", INFO),
                    Map.entry("debug", DEBUG));

    private final String value;
    private final Value variant;

    private LogLevel(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LogLevel holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LogLevel of(String value) {
        LogLevel constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LogLevel(value, Value._UNKNOWN);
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
                    "unknown LogLevel: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LogLevel && Objects.equals(value, ((LogLevel) o).value);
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
        /** The {@code ERROR} constant. */
        ERROR,
        /** The {@code WARN} constant. */
        WARN,
        /** The {@code INFO} constant. */
        INFO,
        /** The {@code DEBUG} constant. */
        DEBUG
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ERROR} constant. */
        ERROR,
        /** The {@code WARN} constant. */
        WARN,
        /** The {@code INFO} constant. */
        INFO,
        /** The {@code DEBUG} constant. */
        DEBUG,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
