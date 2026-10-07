// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The trial tier requested on the public form; maps to the <code>trial-s</code> / <code>trial-m
 * </code> quota profiles (<code>quota_profile_slug</code>), prefilled as the default in the admin
 * approve dialog.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RequestedSize implements ToQueryParam {
    /** The value {@code "s"}. */
    public static final RequestedSize S = new RequestedSize("s", Value.S);

    /** The value {@code "m"}. */
    public static final RequestedSize M = new RequestedSize("m", Value.M);

    private static final Map<String, RequestedSize> constants =
            Map.ofEntries(Map.entry("s", S), Map.entry("m", M));

    private final String value;
    private final Value variant;

    private RequestedSize(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RequestedSize holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RequestedSize of(String value) {
        RequestedSize constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RequestedSize(value, Value._UNKNOWN);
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
                    "unknown RequestedSize: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RequestedSize && Objects.equals(value, ((RequestedSize) o).value);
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
        /** The {@code S} constant. */
        S,
        /** The {@code M} constant. */
        M
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code S} constant. */
        S,
        /** The {@code M} constant. */
        M,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
