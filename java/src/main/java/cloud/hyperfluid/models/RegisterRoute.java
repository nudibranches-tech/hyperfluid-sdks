// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which side of the evidence an entry comes from.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RegisterRoute implements ToQueryParam {
    /** The value {@code "request"}. */
    public static final RegisterRoute REQUEST = new RegisterRoute("request", Value.REQUEST);

    /** The value {@code "direct"}. */
    public static final RegisterRoute DIRECT = new RegisterRoute("direct", Value.DIRECT);

    private static final Map<String, RegisterRoute> constants =
            Map.ofEntries(Map.entry("request", REQUEST), Map.entry("direct", DIRECT));

    private final String value;
    private final Value variant;

    private RegisterRoute(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RegisterRoute holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RegisterRoute of(String value) {
        RegisterRoute constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RegisterRoute(value, Value._UNKNOWN);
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
                    "unknown RegisterRoute: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RegisterRoute && Objects.equals(value, ((RegisterRoute) o).value);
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
        /** The {@code REQUEST} constant. */
        REQUEST,
        /** The {@code DIRECT} constant. */
        DIRECT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code REQUEST} constant. */
        REQUEST,
        /** The {@code DIRECT} constant. */
        DIRECT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
