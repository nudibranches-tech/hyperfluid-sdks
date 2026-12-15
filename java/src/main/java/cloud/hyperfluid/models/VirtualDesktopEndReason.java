// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a virtual desktop session ended.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VirtualDesktopEndReason implements ToQueryParam {
    /** The value {@code "gateway_ended"}. */
    public static final VirtualDesktopEndReason GATEWAY_ENDED =
            new VirtualDesktopEndReason("gateway_ended", Value.GATEWAY_ENDED);

    /** The value {@code "gateway_lost"}. */
    public static final VirtualDesktopEndReason GATEWAY_LOST =
            new VirtualDesktopEndReason("gateway_lost", Value.GATEWAY_LOST);

    /** The value {@code "never_started"}. */
    public static final VirtualDesktopEndReason NEVER_STARTED =
            new VirtualDesktopEndReason("never_started", Value.NEVER_STARTED);

    /** The value {@code "concurrent_start"}. */
    public static final VirtualDesktopEndReason CONCURRENT_START =
            new VirtualDesktopEndReason("concurrent_start", Value.CONCURRENT_START);

    /** The value {@code "revoked"}. */
    public static final VirtualDesktopEndReason REVOKED =
            new VirtualDesktopEndReason("revoked", Value.REVOKED);

    /** The value {@code "host_ended"}. */
    public static final VirtualDesktopEndReason HOST_ENDED =
            new VirtualDesktopEndReason("host_ended", Value.HOST_ENDED);

    /** The value {@code "host_lost"}. */
    public static final VirtualDesktopEndReason HOST_LOST =
            new VirtualDesktopEndReason("host_lost", Value.HOST_LOST);

    /** The value {@code "taken_over"}. */
    public static final VirtualDesktopEndReason TAKEN_OVER =
            new VirtualDesktopEndReason("taken_over", Value.TAKEN_OVER);

    private static final Map<String, VirtualDesktopEndReason> constants =
            Map.ofEntries(
                    Map.entry("gateway_ended", GATEWAY_ENDED),
                    Map.entry("gateway_lost", GATEWAY_LOST),
                    Map.entry("never_started", NEVER_STARTED),
                    Map.entry("concurrent_start", CONCURRENT_START),
                    Map.entry("revoked", REVOKED),
                    Map.entry("host_ended", HOST_ENDED),
                    Map.entry("host_lost", HOST_LOST),
                    Map.entry("taken_over", TAKEN_OVER));

    private final String value;
    private final Value variant;

    private VirtualDesktopEndReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VirtualDesktopEndReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VirtualDesktopEndReason of(String value) {
        VirtualDesktopEndReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VirtualDesktopEndReason(value, Value._UNKNOWN);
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
                    "unknown VirtualDesktopEndReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VirtualDesktopEndReason
                && Objects.equals(value, ((VirtualDesktopEndReason) o).value);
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
        /** The {@code GATEWAY_ENDED} constant. */
        GATEWAY_ENDED,
        /** The {@code GATEWAY_LOST} constant. */
        GATEWAY_LOST,
        /** The {@code NEVER_STARTED} constant. */
        NEVER_STARTED,
        /** The {@code CONCURRENT_START} constant. */
        CONCURRENT_START,
        /** The {@code REVOKED} constant. */
        REVOKED,
        /** The {@code HOST_ENDED} constant. */
        HOST_ENDED,
        /** The {@code HOST_LOST} constant. */
        HOST_LOST,
        /** The {@code TAKEN_OVER} constant. */
        TAKEN_OVER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code GATEWAY_ENDED} constant. */
        GATEWAY_ENDED,
        /** The {@code GATEWAY_LOST} constant. */
        GATEWAY_LOST,
        /** The {@code NEVER_STARTED} constant. */
        NEVER_STARTED,
        /** The {@code CONCURRENT_START} constant. */
        CONCURRENT_START,
        /** The {@code REVOKED} constant. */
        REVOKED,
        /** The {@code HOST_ENDED} constant. */
        HOST_ENDED,
        /** The {@code HOST_LOST} constant. */
        HOST_LOST,
        /** The {@code TAKEN_OVER} constant. */
        TAKEN_OVER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
