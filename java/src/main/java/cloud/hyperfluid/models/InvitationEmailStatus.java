// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Outcome of the latest attempt to e-mail an invitation.
 *
 * <p>Records *our* attempt only: <code>sent</code> means the SMTP relay accepted the message, not
 * that it reached the mailbox (bounces are not tracked).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InvitationEmailStatus implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final InvitationEmailStatus PENDING =
            new InvitationEmailStatus("pending", Value.PENDING);

    /** The value {@code "sent"}. */
    public static final InvitationEmailStatus SENT = new InvitationEmailStatus("sent", Value.SENT);

    /** The value {@code "failed"}. */
    public static final InvitationEmailStatus FAILED =
            new InvitationEmailStatus("failed", Value.FAILED);

    /** The value {@code "not_configured"}. */
    public static final InvitationEmailStatus NOT_CONFIGURED =
            new InvitationEmailStatus("not_configured", Value.NOT_CONFIGURED);

    private static final Map<String, InvitationEmailStatus> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("sent", SENT),
                    Map.entry("failed", FAILED),
                    Map.entry("not_configured", NOT_CONFIGURED));

    private final String value;
    private final Value variant;

    private InvitationEmailStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InvitationEmailStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InvitationEmailStatus of(String value) {
        InvitationEmailStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InvitationEmailStatus(value, Value._UNKNOWN);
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
                    "unknown InvitationEmailStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InvitationEmailStatus
                && Objects.equals(value, ((InvitationEmailStatus) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SENT} constant. */
        SENT,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code NOT_CONFIGURED} constant. */
        NOT_CONFIGURED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SENT} constant. */
        SENT,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code NOT_CONFIGURED} constant. */
        NOT_CONFIGURED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
