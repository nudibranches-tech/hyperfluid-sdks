// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Managed-mode mailbox phase (PRD-006 FR7), mirroring the owned <code>MailAccount</code>'s status.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AiAgentMailboxPhaseDto implements ToQueryParam {
    /** The value {@code "provisioning"}. */
    public static final AiAgentMailboxPhaseDto PROVISIONING =
            new AiAgentMailboxPhaseDto("provisioning", Value.PROVISIONING);

    /** The value {@code "ready"}. */
    public static final AiAgentMailboxPhaseDto READY =
            new AiAgentMailboxPhaseDto("ready", Value.READY);

    /** The value {@code "error"}. */
    public static final AiAgentMailboxPhaseDto ERROR =
            new AiAgentMailboxPhaseDto("error", Value.ERROR);

    private static final Map<String, AiAgentMailboxPhaseDto> constants =
            Map.ofEntries(
                    Map.entry("provisioning", PROVISIONING),
                    Map.entry("ready", READY),
                    Map.entry("error", ERROR));

    private final String value;
    private final Value variant;

    private AiAgentMailboxPhaseDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AiAgentMailboxPhaseDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AiAgentMailboxPhaseDto of(String value) {
        AiAgentMailboxPhaseDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AiAgentMailboxPhaseDto(value, Value._UNKNOWN);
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
                    "unknown AiAgentMailboxPhaseDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AiAgentMailboxPhaseDto
                && Objects.equals(value, ((AiAgentMailboxPhaseDto) o).value);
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
        /** The {@code PROVISIONING} constant. */
        PROVISIONING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code ERROR} constant. */
        ERROR
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PROVISIONING} constant. */
        PROVISIONING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code ERROR} constant. */
        ERROR,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
