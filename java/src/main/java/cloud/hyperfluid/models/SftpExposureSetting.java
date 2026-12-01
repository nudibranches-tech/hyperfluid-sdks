// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * An SFTP exposure as the audit trail records it, spelled like the console's SFTP settings API (
 * <code>none</code>, <code>tcp_route</code>), not like the CRD (<code>tcpRoute</code>).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SftpExposureSetting implements ToQueryParam {
    /** The value {@code "none"}. */
    public static final SftpExposureSetting NONE = new SftpExposureSetting("none", Value.NONE);

    /** The value {@code "tcp_route"}. */
    public static final SftpExposureSetting TCP_ROUTE =
            new SftpExposureSetting("tcp_route", Value.TCP_ROUTE);

    private static final Map<String, SftpExposureSetting> constants =
            Map.ofEntries(Map.entry("none", NONE), Map.entry("tcp_route", TCP_ROUTE));

    private final String value;
    private final Value variant;

    private SftpExposureSetting(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SftpExposureSetting holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SftpExposureSetting of(String value) {
        SftpExposureSetting constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SftpExposureSetting(value, Value._UNKNOWN);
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
                    "unknown SftpExposureSetting: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SftpExposureSetting
                && Objects.equals(value, ((SftpExposureSetting) o).value);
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
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code TCP_ROUTE} constant. */
        TCP_ROUTE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code TCP_ROUTE} constant. */
        TCP_ROUTE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
