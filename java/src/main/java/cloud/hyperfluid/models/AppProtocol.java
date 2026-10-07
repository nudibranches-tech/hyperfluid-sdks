// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * L7 protocol of a <code>ContainerApp</code> port, mapping to <code>ServicePort.appProtocol</code>
 * using the values gateways recognise.
 *
 * <p>Only HTTP for now: the platform ingress terminates HTTP(S) and there is no listener for
 * anything else. <code>TCPRoute</code>/<code>UDPRoute</code> exposure arrives with the Cilium 1.20
 * upgrade (#3769), which is when this enum grows.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AppProtocol implements ToQueryParam {
    /** The value {@code "http"}. */
    public static final AppProtocol HTTP = new AppProtocol("http", Value.HTTP);

    private static final Map<String, AppProtocol> constants =
            Map.ofEntries(Map.entry("http", HTTP));

    private final String value;
    private final Value variant;

    private AppProtocol(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AppProtocol holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AppProtocol of(String value) {
        AppProtocol constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AppProtocol(value, Value._UNKNOWN);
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
                    "unknown AppProtocol: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AppProtocol && Objects.equals(value, ((AppProtocol) o).value);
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
        /** The {@code HTTP} constant. */
        HTTP
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code HTTP} constant. */
        HTTP,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
