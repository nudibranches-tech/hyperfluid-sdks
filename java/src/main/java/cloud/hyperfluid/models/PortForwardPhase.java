// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which moment of a port-forward session a [<code>PortForwardLog</code>] records.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PortForwardPhase implements ToQueryParam {
    /** The value {@code "opened"}. */
    public static final PortForwardPhase OPENED = new PortForwardPhase("opened", Value.OPENED);

    /** The value {@code "active"}. */
    public static final PortForwardPhase ACTIVE = new PortForwardPhase("active", Value.ACTIVE);

    /** The value {@code "closed"}. */
    public static final PortForwardPhase CLOSED = new PortForwardPhase("closed", Value.CLOSED);

    private static final Map<String, PortForwardPhase> constants =
            Map.ofEntries(
                    Map.entry("opened", OPENED),
                    Map.entry("active", ACTIVE),
                    Map.entry("closed", CLOSED));

    private final String value;
    private final Value variant;

    private PortForwardPhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PortForwardPhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PortForwardPhase of(String value) {
        PortForwardPhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PortForwardPhase(value, Value._UNKNOWN);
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
                    "unknown PortForwardPhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PortForwardPhase && Objects.equals(value, ((PortForwardPhase) o).value);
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
        /** The {@code OPENED} constant. */
        OPENED,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code CLOSED} constant. */
        CLOSED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OPENED} constant. */
        OPENED,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code CLOSED} constant. */
        CLOSED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
