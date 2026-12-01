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
public final class RequestState implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final RequestState PENDING = new RequestState("pending", Value.PENDING);

    /** The value {@code "partially_approved"}. */
    public static final RequestState PARTIALLY_APPROVED =
            new RequestState("partially_approved", Value.PARTIALLY_APPROVED);

    /** The value {@code "escalated"}. */
    public static final RequestState ESCALATED = new RequestState("escalated", Value.ESCALATED);

    /** The value {@code "approved"}. */
    public static final RequestState APPROVED = new RequestState("approved", Value.APPROVED);

    /** The value {@code "applied"}. */
    public static final RequestState APPLIED = new RequestState("applied", Value.APPLIED);

    /** The value {@code "apply_failed"}. */
    public static final RequestState APPLY_FAILED =
            new RequestState("apply_failed", Value.APPLY_FAILED);

    /** The value {@code "closed"}. */
    public static final RequestState CLOSED = new RequestState("closed", Value.CLOSED);

    private static final Map<String, RequestState> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("partially_approved", PARTIALLY_APPROVED),
                    Map.entry("escalated", ESCALATED),
                    Map.entry("approved", APPROVED),
                    Map.entry("applied", APPLIED),
                    Map.entry("apply_failed", APPLY_FAILED),
                    Map.entry("closed", CLOSED));

    private final String value;
    private final Value variant;

    private RequestState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RequestState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RequestState of(String value) {
        RequestState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RequestState(value, Value._UNKNOWN);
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
                    "unknown RequestState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RequestState && Objects.equals(value, ((RequestState) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code PARTIALLY_APPROVED} constant. */
        PARTIALLY_APPROVED,
        /** The {@code ESCALATED} constant. */
        ESCALATED,
        /** The {@code APPROVED} constant. */
        APPROVED,
        /** The {@code APPLIED} constant. */
        APPLIED,
        /** The {@code APPLY_FAILED} constant. */
        APPLY_FAILED,
        /** The {@code CLOSED} constant. */
        CLOSED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code PARTIALLY_APPROVED} constant. */
        PARTIALLY_APPROVED,
        /** The {@code ESCALATED} constant. */
        ESCALATED,
        /** The {@code APPROVED} constant. */
        APPROVED,
        /** The {@code APPLIED} constant. */
        APPLIED,
        /** The {@code APPLY_FAILED} constant. */
        APPLY_FAILED,
        /** The {@code CLOSED} constant. */
        CLOSED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
