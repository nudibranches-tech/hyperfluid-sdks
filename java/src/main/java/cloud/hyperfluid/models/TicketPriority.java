// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How urgent the reporter (or the triaging admin) says it is. Advisory: it orders the queue, it
 * does not gate anything.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TicketPriority implements ToQueryParam {
    /** The value {@code "low"}. */
    public static final TicketPriority LOW = new TicketPriority("low", Value.LOW);

    /** The value {@code "normal"}. */
    public static final TicketPriority NORMAL = new TicketPriority("normal", Value.NORMAL);

    /** The value {@code "high"}. */
    public static final TicketPriority HIGH = new TicketPriority("high", Value.HIGH);

    /** The value {@code "urgent"}. */
    public static final TicketPriority URGENT = new TicketPriority("urgent", Value.URGENT);

    private static final Map<String, TicketPriority> constants =
            Map.ofEntries(
                    Map.entry("low", LOW),
                    Map.entry("normal", NORMAL),
                    Map.entry("high", HIGH),
                    Map.entry("urgent", URGENT));

    private final String value;
    private final Value variant;

    private TicketPriority(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TicketPriority holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TicketPriority of(String value) {
        TicketPriority constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TicketPriority(value, Value._UNKNOWN);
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
                    "unknown TicketPriority: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TicketPriority && Objects.equals(value, ((TicketPriority) o).value);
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
        /** The {@code LOW} constant. */
        LOW,
        /** The {@code NORMAL} constant. */
        NORMAL,
        /** The {@code HIGH} constant. */
        HIGH,
        /** The {@code URGENT} constant. */
        URGENT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code LOW} constant. */
        LOW,
        /** The {@code NORMAL} constant. */
        NORMAL,
        /** The {@code HIGH} constant. */
        HIGH,
        /** The {@code URGENT} constant. */
        URGENT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
