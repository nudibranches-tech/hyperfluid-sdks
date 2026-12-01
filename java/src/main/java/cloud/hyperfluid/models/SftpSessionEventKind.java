// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The connection-level event kinds of the SFTP front (s0 ADR-014 D13).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SftpSessionEventKind implements ToQueryParam {
    /** The value {@code "preauth_rejected"}. */
    public static final SftpSessionEventKind PREAUTH_REJECTED =
            new SftpSessionEventKind("preauth_rejected", Value.PREAUTH_REJECTED);

    /** The value {@code "auth_failed"}. */
    public static final SftpSessionEventKind AUTH_FAILED =
            new SftpSessionEventKind("auth_failed", Value.AUTH_FAILED);

    /** The value {@code "banned"}. */
    public static final SftpSessionEventKind BANNED =
            new SftpSessionEventKind("banned", Value.BANNED);

    /** The value {@code "auth_succeeded"}. */
    public static final SftpSessionEventKind AUTH_SUCCEEDED =
            new SftpSessionEventKind("auth_succeeded", Value.AUTH_SUCCEEDED);

    /** The value {@code "disconnected"}. */
    public static final SftpSessionEventKind DISCONNECTED =
            new SftpSessionEventKind("disconnected", Value.DISCONNECTED);

    private static final Map<String, SftpSessionEventKind> constants =
            Map.ofEntries(
                    Map.entry("preauth_rejected", PREAUTH_REJECTED),
                    Map.entry("auth_failed", AUTH_FAILED),
                    Map.entry("banned", BANNED),
                    Map.entry("auth_succeeded", AUTH_SUCCEEDED),
                    Map.entry("disconnected", DISCONNECTED));

    private final String value;
    private final Value variant;

    private SftpSessionEventKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SftpSessionEventKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SftpSessionEventKind of(String value) {
        SftpSessionEventKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SftpSessionEventKind(value, Value._UNKNOWN);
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
                    "unknown SftpSessionEventKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SftpSessionEventKind
                && Objects.equals(value, ((SftpSessionEventKind) o).value);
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
        /** The {@code PREAUTH_REJECTED} constant. */
        PREAUTH_REJECTED,
        /** The {@code AUTH_FAILED} constant. */
        AUTH_FAILED,
        /** The {@code BANNED} constant. */
        BANNED,
        /** The {@code AUTH_SUCCEEDED} constant. */
        AUTH_SUCCEEDED,
        /** The {@code DISCONNECTED} constant. */
        DISCONNECTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PREAUTH_REJECTED} constant. */
        PREAUTH_REJECTED,
        /** The {@code AUTH_FAILED} constant. */
        AUTH_FAILED,
        /** The {@code BANNED} constant. */
        BANNED,
        /** The {@code AUTH_SUCCEEDED} constant. */
        AUTH_SUCCEEDED,
        /** The {@code DISCONNECTED} constant. */
        DISCONNECTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
