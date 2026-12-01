// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How the client address reaches the zone's SFTP front, as the operator published it (<code>
 * OrgStorage.status.sftpClientAddress</code>). Source restrictions are checked under <code>
 * preserved</code> and <code>proxy_protocol</code>; under <code>untrusted</code> s0 refuses every
 * login of a source-restricted account.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SftpClientAddress implements ToQueryParam {
    /** The value {@code "preserved"}. */
    public static final SftpClientAddress PRESERVED =
            new SftpClientAddress("preserved", Value.PRESERVED);

    /** The value {@code "proxy_protocol"}. */
    public static final SftpClientAddress PROXY_PROTOCOL =
            new SftpClientAddress("proxy_protocol", Value.PROXY_PROTOCOL);

    /** The value {@code "untrusted"}. */
    public static final SftpClientAddress UNTRUSTED =
            new SftpClientAddress("untrusted", Value.UNTRUSTED);

    private static final Map<String, SftpClientAddress> constants =
            Map.ofEntries(
                    Map.entry("preserved", PRESERVED),
                    Map.entry("proxy_protocol", PROXY_PROTOCOL),
                    Map.entry("untrusted", UNTRUSTED));

    private final String value;
    private final Value variant;

    private SftpClientAddress(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SftpClientAddress holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SftpClientAddress of(String value) {
        SftpClientAddress constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SftpClientAddress(value, Value._UNKNOWN);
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
                    "unknown SftpClientAddress: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SftpClientAddress
                && Objects.equals(value, ((SftpClientAddress) o).value);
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
        /** The {@code PRESERVED} constant. */
        PRESERVED,
        /** The {@code PROXY_PROTOCOL} constant. */
        PROXY_PROTOCOL,
        /** The {@code UNTRUSTED} constant. */
        UNTRUSTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PRESERVED} constant. */
        PRESERVED,
        /** The {@code PROXY_PROTOCOL} constant. */
        PROXY_PROTOCOL,
        /** The {@code UNTRUSTED} constant. */
        UNTRUSTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
