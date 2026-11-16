// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A channel's phase, as its gateway reports it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AiAgentChannelPhaseDto implements ToQueryParam {
    /** The value {@code "Connecting"}. */
    public static final AiAgentChannelPhaseDto CONNECTING =
            new AiAgentChannelPhaseDto("Connecting", Value.CONNECTING);

    /** The value {@code "Connected"}. */
    public static final AiAgentChannelPhaseDto CONNECTED =
            new AiAgentChannelPhaseDto("Connected", Value.CONNECTED);

    /** The value {@code "NeedsLogin"}. */
    public static final AiAgentChannelPhaseDto NEEDS_LOGIN =
            new AiAgentChannelPhaseDto("NeedsLogin", Value.NEEDS_LOGIN);

    /** The value {@code "Degraded"}. */
    public static final AiAgentChannelPhaseDto DEGRADED =
            new AiAgentChannelPhaseDto("Degraded", Value.DEGRADED);

    /** The value {@code "Disabled"}. */
    public static final AiAgentChannelPhaseDto DISABLED =
            new AiAgentChannelPhaseDto("Disabled", Value.DISABLED);

    private static final Map<String, AiAgentChannelPhaseDto> constants =
            Map.ofEntries(
                    Map.entry("Connecting", CONNECTING),
                    Map.entry("Connected", CONNECTED),
                    Map.entry("NeedsLogin", NEEDS_LOGIN),
                    Map.entry("Degraded", DEGRADED),
                    Map.entry("Disabled", DISABLED));

    private final String value;
    private final Value variant;

    private AiAgentChannelPhaseDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AiAgentChannelPhaseDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AiAgentChannelPhaseDto of(String value) {
        AiAgentChannelPhaseDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AiAgentChannelPhaseDto(value, Value._UNKNOWN);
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
                    "unknown AiAgentChannelPhaseDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AiAgentChannelPhaseDto
                && Objects.equals(value, ((AiAgentChannelPhaseDto) o).value);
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
        /** The {@code CONNECTING} constant. */
        CONNECTING,
        /** The {@code CONNECTED} constant. */
        CONNECTED,
        /** The {@code NEEDS_LOGIN} constant. */
        NEEDS_LOGIN,
        /** The {@code DEGRADED} constant. */
        DEGRADED,
        /** The {@code DISABLED} constant. */
        DISABLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONNECTING} constant. */
        CONNECTING,
        /** The {@code CONNECTED} constant. */
        CONNECTED,
        /** The {@code NEEDS_LOGIN} constant. */
        NEEDS_LOGIN,
        /** The {@code DEGRADED} constant. */
        DEGRADED,
        /** The {@code DISABLED} constant. */
        DISABLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
