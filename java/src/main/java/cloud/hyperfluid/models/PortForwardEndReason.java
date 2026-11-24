// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a port-forward session ended.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PortForwardEndReason implements ToQueryParam {
    /** The value {@code "client"}. */
    public static final PortForwardEndReason CLIENT =
            new PortForwardEndReason("client", Value.CLIENT);

    /** The value {@code "upstream"}. */
    public static final PortForwardEndReason UPSTREAM =
            new PortForwardEndReason("upstream", Value.UPSTREAM);

    /** The value {@code "token_expired"}. */
    public static final PortForwardEndReason TOKEN_EXPIRED =
            new PortForwardEndReason("token_expired", Value.TOKEN_EXPIRED);

    /** The value {@code "access_revoked"}. */
    public static final PortForwardEndReason ACCESS_REVOKED =
            new PortForwardEndReason("access_revoked", Value.ACCESS_REVOKED);

    /** The value {@code "quarantined"}. */
    public static final PortForwardEndReason QUARANTINED =
            new PortForwardEndReason("quarantined", Value.QUARANTINED);

    /** The value {@code "target_gone"}. */
    public static final PortForwardEndReason TARGET_GONE =
            new PortForwardEndReason("target_gone", Value.TARGET_GONE);

    /** The value {@code "idle"}. */
    public static final PortForwardEndReason IDLE = new PortForwardEndReason("idle", Value.IDLE);

    /** The value {@code "max_duration"}. */
    public static final PortForwardEndReason MAX_DURATION =
            new PortForwardEndReason("max_duration", Value.MAX_DURATION);

    /** The value {@code "shutdown"}. */
    public static final PortForwardEndReason SHUTDOWN =
            new PortForwardEndReason("shutdown", Value.SHUTDOWN);

    /** The value {@code "dial_failed"}. */
    public static final PortForwardEndReason DIAL_FAILED =
            new PortForwardEndReason("dial_failed", Value.DIAL_FAILED);

    /** The value {@code "lost"}. */
    public static final PortForwardEndReason LOST = new PortForwardEndReason("lost", Value.LOST);

    /** The value {@code "error"}. */
    public static final PortForwardEndReason ERROR = new PortForwardEndReason("error", Value.ERROR);

    private static final Map<String, PortForwardEndReason> constants =
            Map.ofEntries(
                    Map.entry("client", CLIENT),
                    Map.entry("upstream", UPSTREAM),
                    Map.entry("token_expired", TOKEN_EXPIRED),
                    Map.entry("access_revoked", ACCESS_REVOKED),
                    Map.entry("quarantined", QUARANTINED),
                    Map.entry("target_gone", TARGET_GONE),
                    Map.entry("idle", IDLE),
                    Map.entry("max_duration", MAX_DURATION),
                    Map.entry("shutdown", SHUTDOWN),
                    Map.entry("dial_failed", DIAL_FAILED),
                    Map.entry("lost", LOST),
                    Map.entry("error", ERROR));

    private final String value;
    private final Value variant;

    private PortForwardEndReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PortForwardEndReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PortForwardEndReason of(String value) {
        PortForwardEndReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PortForwardEndReason(value, Value._UNKNOWN);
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
                    "unknown PortForwardEndReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PortForwardEndReason
                && Objects.equals(value, ((PortForwardEndReason) o).value);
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
        /** The {@code CLIENT} constant. */
        CLIENT,
        /** The {@code UPSTREAM} constant. */
        UPSTREAM,
        /** The {@code TOKEN_EXPIRED} constant. */
        TOKEN_EXPIRED,
        /** The {@code ACCESS_REVOKED} constant. */
        ACCESS_REVOKED,
        /** The {@code QUARANTINED} constant. */
        QUARANTINED,
        /** The {@code TARGET_GONE} constant. */
        TARGET_GONE,
        /** The {@code IDLE} constant. */
        IDLE,
        /** The {@code MAX_DURATION} constant. */
        MAX_DURATION,
        /** The {@code SHUTDOWN} constant. */
        SHUTDOWN,
        /** The {@code DIAL_FAILED} constant. */
        DIAL_FAILED,
        /** The {@code LOST} constant. */
        LOST,
        /** The {@code ERROR} constant. */
        ERROR
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CLIENT} constant. */
        CLIENT,
        /** The {@code UPSTREAM} constant. */
        UPSTREAM,
        /** The {@code TOKEN_EXPIRED} constant. */
        TOKEN_EXPIRED,
        /** The {@code ACCESS_REVOKED} constant. */
        ACCESS_REVOKED,
        /** The {@code QUARANTINED} constant. */
        QUARANTINED,
        /** The {@code TARGET_GONE} constant. */
        TARGET_GONE,
        /** The {@code IDLE} constant. */
        IDLE,
        /** The {@code MAX_DURATION} constant. */
        MAX_DURATION,
        /** The {@code SHUTDOWN} constant. */
        SHUTDOWN,
        /** The {@code DIAL_FAILED} constant. */
        DIAL_FAILED,
        /** The {@code LOST} constant. */
        LOST,
        /** The {@code ERROR} constant. */
        ERROR,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
