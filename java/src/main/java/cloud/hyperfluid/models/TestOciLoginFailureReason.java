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
public final class TestOciLoginFailureReason implements ToQueryParam {
    /** The value {@code "AUTH"}. */
    public static final TestOciLoginFailureReason AUTH =
            new TestOciLoginFailureReason("AUTH", Value.AUTH);

    /** The value {@code "NETWORK"}. */
    public static final TestOciLoginFailureReason NETWORK =
            new TestOciLoginFailureReason("NETWORK", Value.NETWORK);

    /** The value {@code "PROTOCOL"}. */
    public static final TestOciLoginFailureReason PROTOCOL =
            new TestOciLoginFailureReason("PROTOCOL", Value.PROTOCOL);

    private static final Map<String, TestOciLoginFailureReason> constants =
            Map.ofEntries(
                    Map.entry("AUTH", AUTH),
                    Map.entry("NETWORK", NETWORK),
                    Map.entry("PROTOCOL", PROTOCOL));

    private final String value;
    private final Value variant;

    private TestOciLoginFailureReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TestOciLoginFailureReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TestOciLoginFailureReason of(String value) {
        TestOciLoginFailureReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TestOciLoginFailureReason(value, Value._UNKNOWN);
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
                    "unknown TestOciLoginFailureReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TestOciLoginFailureReason
                && Objects.equals(value, ((TestOciLoginFailureReason) o).value);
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
        /** The {@code AUTH} constant. */
        AUTH,
        /** The {@code NETWORK} constant. */
        NETWORK,
        /** The {@code PROTOCOL} constant. */
        PROTOCOL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AUTH} constant. */
        AUTH,
        /** The {@code NETWORK} constant. */
        NETWORK,
        /** The {@code PROTOCOL} constant. */
        PROTOCOL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
