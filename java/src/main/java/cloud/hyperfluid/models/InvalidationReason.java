// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why an approval stopped counting. The approval moves to the record of invalidated approvals; it
 * is never deleted.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InvalidationReason implements ToQueryParam {
    /** The value {@code "eligibility_lost"}. */
    public static final InvalidationReason ELIGIBILITY_LOST =
            new InvalidationReason("eligibility_lost", Value.ELIGIBILITY_LOST);

    /** The value {@code "narrowed"}. */
    public static final InvalidationReason NARROWED =
            new InvalidationReason("narrowed", Value.NARROWED);

    /** The value {@code "member_left"}. */
    public static final InvalidationReason MEMBER_LEFT =
            new InvalidationReason("member_left", Value.MEMBER_LEFT);

    private static final Map<String, InvalidationReason> constants =
            Map.ofEntries(
                    Map.entry("eligibility_lost", ELIGIBILITY_LOST),
                    Map.entry("narrowed", NARROWED),
                    Map.entry("member_left", MEMBER_LEFT));

    private final String value;
    private final Value variant;

    private InvalidationReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InvalidationReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InvalidationReason of(String value) {
        InvalidationReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InvalidationReason(value, Value._UNKNOWN);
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
                    "unknown InvalidationReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InvalidationReason
                && Objects.equals(value, ((InvalidationReason) o).value);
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
        /** The {@code ELIGIBILITY_LOST} constant. */
        ELIGIBILITY_LOST,
        /** The {@code NARROWED} constant. */
        NARROWED,
        /** The {@code MEMBER_LEFT} constant. */
        MEMBER_LEFT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ELIGIBILITY_LOST} constant. */
        ELIGIBILITY_LOST,
        /** The {@code NARROWED} constant. */
        NARROWED,
        /** The {@code MEMBER_LEFT} constant. */
        MEMBER_LEFT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
