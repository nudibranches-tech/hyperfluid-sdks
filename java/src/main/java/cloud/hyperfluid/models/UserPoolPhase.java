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
public final class UserPoolPhase implements ToQueryParam {
    /** The value {@code "Provisioning"}. */
    public static final UserPoolPhase PROVISIONING =
            new UserPoolPhase("Provisioning", Value.PROVISIONING);

    /** The value {@code "Ready"}. */
    public static final UserPoolPhase READY = new UserPoolPhase("Ready", Value.READY);

    /** The value {@code "PolicyDenied"}. */
    public static final UserPoolPhase POLICY_DENIED =
            new UserPoolPhase("PolicyDenied", Value.POLICY_DENIED);

    /** The value {@code "Error"}. */
    public static final UserPoolPhase ERROR = new UserPoolPhase("Error", Value.ERROR);

    private static final Map<String, UserPoolPhase> constants =
            Map.ofEntries(
                    Map.entry("Provisioning", PROVISIONING),
                    Map.entry("Ready", READY),
                    Map.entry("PolicyDenied", POLICY_DENIED),
                    Map.entry("Error", ERROR));

    private final String value;
    private final Value variant;

    private UserPoolPhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown UserPoolPhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static UserPoolPhase of(String value) {
        UserPoolPhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new UserPoolPhase(value, Value._UNKNOWN);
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
                    "unknown UserPoolPhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof UserPoolPhase && Objects.equals(value, ((UserPoolPhase) o).value);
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
        /** The {@code PROVISIONING} constant. */
        PROVISIONING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code POLICY_DENIED} constant. */
        POLICY_DENIED,
        /** The {@code ERROR} constant. */
        ERROR
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PROVISIONING} constant. */
        PROVISIONING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code POLICY_DENIED} constant. */
        POLICY_DENIED,
        /** The {@code ERROR} constant. */
        ERROR,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
