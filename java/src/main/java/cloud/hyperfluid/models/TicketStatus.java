// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a ticket stands, from the point of view of who owes the next move.
 *
 * <p>Not settable by a tenant and not settable by an admin except through the explicit transitions:
 * the value is otherwise derived from who wrote last (see [<code>super::service</code>]). A
 * hand-maintained status column stops describing anything within a month.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TicketStatus implements ToQueryParam {
    /** The value {@code "open"}. */
    public static final TicketStatus OPEN = new TicketStatus("open", Value.OPEN);

    /** The value {@code "pending_support"}. */
    public static final TicketStatus PENDING_SUPPORT =
            new TicketStatus("pending_support", Value.PENDING_SUPPORT);

    /** The value {@code "pending_customer"}. */
    public static final TicketStatus PENDING_CUSTOMER =
            new TicketStatus("pending_customer", Value.PENDING_CUSTOMER);

    /** The value {@code "resolved"}. */
    public static final TicketStatus RESOLVED = new TicketStatus("resolved", Value.RESOLVED);

    /** The value {@code "closed"}. */
    public static final TicketStatus CLOSED = new TicketStatus("closed", Value.CLOSED);

    private static final Map<String, TicketStatus> constants =
            Map.ofEntries(
                    Map.entry("open", OPEN),
                    Map.entry("pending_support", PENDING_SUPPORT),
                    Map.entry("pending_customer", PENDING_CUSTOMER),
                    Map.entry("resolved", RESOLVED),
                    Map.entry("closed", CLOSED));

    private final String value;
    private final Value variant;

    private TicketStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TicketStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TicketStatus of(String value) {
        TicketStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TicketStatus(value, Value._UNKNOWN);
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
                    "unknown TicketStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TicketStatus && Objects.equals(value, ((TicketStatus) o).value);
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
        /** The {@code OPEN} constant. */
        OPEN,
        /** The {@code PENDING_SUPPORT} constant. */
        PENDING_SUPPORT,
        /** The {@code PENDING_CUSTOMER} constant. */
        PENDING_CUSTOMER,
        /** The {@code RESOLVED} constant. */
        RESOLVED,
        /** The {@code CLOSED} constant. */
        CLOSED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OPEN} constant. */
        OPEN,
        /** The {@code PENDING_SUPPORT} constant. */
        PENDING_SUPPORT,
        /** The {@code PENDING_CUSTOMER} constant. */
        PENDING_CUSTOMER,
        /** The {@code RESOLVED} constant. */
        RESOLVED,
        /** The {@code CLOSED} constant. */
        CLOSED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
