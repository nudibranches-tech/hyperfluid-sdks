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
public final class RequestClosure implements ToQueryParam {
    /** The value {@code "rejected"}. */
    public static final RequestClosure REJECTED = new RequestClosure("rejected", Value.REJECTED);

    /** The value {@code "cancelled"}. */
    public static final RequestClosure CANCELLED = new RequestClosure("cancelled", Value.CANCELLED);

    /** The value {@code "expired"}. */
    public static final RequestClosure EXPIRED = new RequestClosure("expired", Value.EXPIRED);

    private static final Map<String, RequestClosure> constants =
            Map.ofEntries(
                    Map.entry("rejected", REJECTED),
                    Map.entry("cancelled", CANCELLED),
                    Map.entry("expired", EXPIRED));

    private final String value;
    private final Value variant;

    private RequestClosure(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RequestClosure holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RequestClosure of(String value) {
        RequestClosure constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RequestClosure(value, Value._UNKNOWN);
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
                    "unknown RequestClosure: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RequestClosure && Objects.equals(value, ((RequestClosure) o).value);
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
        /** The {@code REJECTED} constant. */
        REJECTED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code EXPIRED} constant. */
        EXPIRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code REJECTED} constant. */
        REJECTED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
