// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Who called whom.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PeerCallDirection implements ToQueryParam {
    /** The value {@code "inbound"}. */
    public static final PeerCallDirection INBOUND = new PeerCallDirection("inbound", Value.INBOUND);

    /** The value {@code "outbound"}. */
    public static final PeerCallDirection OUTBOUND =
            new PeerCallDirection("outbound", Value.OUTBOUND);

    private static final Map<String, PeerCallDirection> constants =
            Map.ofEntries(Map.entry("inbound", INBOUND), Map.entry("outbound", OUTBOUND));

    private final String value;
    private final Value variant;

    private PeerCallDirection(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PeerCallDirection holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PeerCallDirection of(String value) {
        PeerCallDirection constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PeerCallDirection(value, Value._UNKNOWN);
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
                    "unknown PeerCallDirection: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PeerCallDirection
                && Objects.equals(value, ((PeerCallDirection) o).value);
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
        /** The {@code INBOUND} constant. */
        INBOUND,
        /** The {@code OUTBOUND} constant. */
        OUTBOUND
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INBOUND} constant. */
        INBOUND,
        /** The {@code OUTBOUND} constant. */
        OUTBOUND,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
