// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why an app is not awake yet.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class WakeWait implements ToQueryParam {
    /** The value {@code "server_error"}. */
    public static final WakeWait SERVER_ERROR = new WakeWait("server_error", Value.SERVER_ERROR);

    /** The value {@code "no_answer"}. */
    public static final WakeWait NO_ANSWER = new WakeWait("no_answer", Value.NO_ANSWER);

    /** The value {@code "unreachable"}. */
    public static final WakeWait UNREACHABLE = new WakeWait("unreachable", Value.UNREACHABLE);

    /** The value {@code "no_address"}. */
    public static final WakeWait NO_ADDRESS = new WakeWait("no_address", Value.NO_ADDRESS);

    /** The value {@code "unreadable"}. */
    public static final WakeWait UNREADABLE = new WakeWait("unreadable", Value.UNREADABLE);

    private static final Map<String, WakeWait> constants =
            Map.ofEntries(
                    Map.entry("server_error", SERVER_ERROR),
                    Map.entry("no_answer", NO_ANSWER),
                    Map.entry("unreachable", UNREACHABLE),
                    Map.entry("no_address", NO_ADDRESS),
                    Map.entry("unreadable", UNREADABLE));

    private final String value;
    private final Value variant;

    private WakeWait(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown WakeWait holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static WakeWait of(String value) {
        WakeWait constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new WakeWait(value, Value._UNKNOWN);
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
                    "unknown WakeWait: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof WakeWait && Objects.equals(value, ((WakeWait) o).value);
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
        /** The {@code SERVER_ERROR} constant. */
        SERVER_ERROR,
        /** The {@code NO_ANSWER} constant. */
        NO_ANSWER,
        /** The {@code UNREACHABLE} constant. */
        UNREACHABLE,
        /** The {@code NO_ADDRESS} constant. */
        NO_ADDRESS,
        /** The {@code UNREADABLE} constant. */
        UNREADABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SERVER_ERROR} constant. */
        SERVER_ERROR,
        /** The {@code NO_ANSWER} constant. */
        NO_ANSWER,
        /** The {@code UNREACHABLE} constant. */
        UNREACHABLE,
        /** The {@code NO_ADDRESS} constant. */
        NO_ADDRESS,
        /** The {@code UNREADABLE} constant. */
        UNREADABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
