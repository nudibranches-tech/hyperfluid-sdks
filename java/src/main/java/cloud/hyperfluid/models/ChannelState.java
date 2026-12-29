// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a direction is or is not open in a session (the mint answer's <code>channels</code> summary):
 * the first layer that says no.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ChannelState implements ToQueryParam {
    /** The value {@code "allowed"}. */
    public static final ChannelState ALLOWED = new ChannelState("allowed", Value.ALLOWED);

    /** The value {@code "off_by_organization"}. */
    public static final ChannelState OFF_BY_ORGANIZATION =
            new ChannelState("off_by_organization", Value.OFF_BY_ORGANIZATION);

    /** The value {@code "off_by_platform"}. */
    public static final ChannelState OFF_BY_PLATFORM =
            new ChannelState("off_by_platform", Value.OFF_BY_PLATFORM);

    /** The value {@code "off_on_this_desktop"}. */
    public static final ChannelState OFF_ON_THIS_DESKTOP =
            new ChannelState("off_on_this_desktop", Value.OFF_ON_THIS_DESKTOP);

    /** The value {@code "not_on_this_desktop"}. */
    public static final ChannelState NOT_ON_THIS_DESKTOP =
            new ChannelState("not_on_this_desktop", Value.NOT_ON_THIS_DESKTOP);

    /** The value {@code "off_while_recording"}. */
    public static final ChannelState OFF_WHILE_RECORDING =
            new ChannelState("off_while_recording", Value.OFF_WHILE_RECORDING);

    /** The value {@code "next_session"}. */
    public static final ChannelState NEXT_SESSION =
            new ChannelState("next_session", Value.NEXT_SESSION);

    private static final Map<String, ChannelState> constants =
            Map.ofEntries(
                    Map.entry("allowed", ALLOWED),
                    Map.entry("off_by_organization", OFF_BY_ORGANIZATION),
                    Map.entry("off_by_platform", OFF_BY_PLATFORM),
                    Map.entry("off_on_this_desktop", OFF_ON_THIS_DESKTOP),
                    Map.entry("not_on_this_desktop", NOT_ON_THIS_DESKTOP),
                    Map.entry("off_while_recording", OFF_WHILE_RECORDING),
                    Map.entry("next_session", NEXT_SESSION));

    private final String value;
    private final Value variant;

    private ChannelState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ChannelState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ChannelState of(String value) {
        ChannelState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ChannelState(value, Value._UNKNOWN);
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
                    "unknown ChannelState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ChannelState && Objects.equals(value, ((ChannelState) o).value);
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
        /** The {@code ALLOWED} constant. */
        ALLOWED,
        /** The {@code OFF_BY_ORGANIZATION} constant. */
        OFF_BY_ORGANIZATION,
        /** The {@code OFF_BY_PLATFORM} constant. */
        OFF_BY_PLATFORM,
        /** The {@code OFF_ON_THIS_DESKTOP} constant. */
        OFF_ON_THIS_DESKTOP,
        /** The {@code NOT_ON_THIS_DESKTOP} constant. */
        NOT_ON_THIS_DESKTOP,
        /** The {@code OFF_WHILE_RECORDING} constant. */
        OFF_WHILE_RECORDING,
        /** The {@code NEXT_SESSION} constant. */
        NEXT_SESSION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ALLOWED} constant. */
        ALLOWED,
        /** The {@code OFF_BY_ORGANIZATION} constant. */
        OFF_BY_ORGANIZATION,
        /** The {@code OFF_BY_PLATFORM} constant. */
        OFF_BY_PLATFORM,
        /** The {@code OFF_ON_THIS_DESKTOP} constant. */
        OFF_ON_THIS_DESKTOP,
        /** The {@code NOT_ON_THIS_DESKTOP} constant. */
        NOT_ON_THIS_DESKTOP,
        /** The {@code OFF_WHILE_RECORDING} constant. */
        OFF_WHILE_RECORDING,
        /** The {@code NEXT_SESSION} constant. */
        NEXT_SESSION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
