// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class NetworkProtocol implements ToQueryParam {
    /** The value {@code "TCP"}. */
    public static final NetworkProtocol TCP = new NetworkProtocol("TCP", Value.TCP);

    /** The value {@code "UDP"}. */
    public static final NetworkProtocol UDP = new NetworkProtocol("UDP", Value.UDP);

    /** The value {@code "SCTP"}. */
    public static final NetworkProtocol SCTP = new NetworkProtocol("SCTP", Value.SCTP);

    /** The value {@code "ICMP"}. */
    public static final NetworkProtocol ICMP = new NetworkProtocol("ICMP", Value.ICMP);

    /** The value {@code "OTHER"}. */
    public static final NetworkProtocol OTHER = new NetworkProtocol("OTHER", Value.OTHER);

    private static final Map<String, NetworkProtocol> constants =
            Map.ofEntries(
                    Map.entry("TCP", TCP),
                    Map.entry("UDP", UDP),
                    Map.entry("SCTP", SCTP),
                    Map.entry("ICMP", ICMP),
                    Map.entry("OTHER", OTHER));

    private final String value;
    private final Value variant;

    private NetworkProtocol(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown NetworkProtocol holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static NetworkProtocol of(String value) {
        NetworkProtocol constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new NetworkProtocol(value, Value._UNKNOWN);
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
                    "unknown NetworkProtocol: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof NetworkProtocol && Objects.equals(value, ((NetworkProtocol) o).value);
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
        /** The {@code TCP} constant. */
        TCP,
        /** The {@code UDP} constant. */
        UDP,
        /** The {@code SCTP} constant. */
        SCTP,
        /** The {@code ICMP} constant. */
        ICMP,
        /** The {@code OTHER} constant. */
        OTHER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TCP} constant. */
        TCP,
        /** The {@code UDP} constant. */
        UDP,
        /** The {@code SCTP} constant. */
        SCTP,
        /** The {@code ICMP} constant. */
        ICMP,
        /** The {@code OTHER} constant. */
        OTHER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
