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
public final class ConditionKind implements ToQueryParam {
    /** The value {@code "authentication_level"}. */
    public static final ConditionKind AUTHENTICATION_LEVEL =
            new ConditionKind("authentication_level", Value.AUTHENTICATION_LEVEL);

    /** The value {@code "authorization_role"}. */
    public static final ConditionKind AUTHORIZATION_ROLE =
            new ConditionKind("authorization_role", Value.AUTHORIZATION_ROLE);

    /** The value {@code "user_interaction"}. */
    public static final ConditionKind USER_INTERACTION =
            new ConditionKind("user_interaction", Value.USER_INTERACTION);

    /** The value {@code "system_configuration"}. */
    public static final ConditionKind SYSTEM_CONFIGURATION =
            new ConditionKind("system_configuration", Value.SYSTEM_CONFIGURATION);

    /** The value {@code "network_routing"}. */
    public static final ConditionKind NETWORK_ROUTING =
            new ConditionKind("network_routing", Value.NETWORK_ROUTING);

    /** The value {@code "environmental_dependency"}. */
    public static final ConditionKind ENVIRONMENTAL_DEPENDENCY =
            new ConditionKind("environmental_dependency", Value.ENVIRONMENTAL_DEPENDENCY);

    /** The value {@code "data_state"}. */
    public static final ConditionKind DATA_STATE =
            new ConditionKind("data_state", Value.DATA_STATE);

    /** The value {@code "timing_dependency"}. */
    public static final ConditionKind TIMING_DEPENDENCY =
            new ConditionKind("timing_dependency", Value.TIMING_DEPENDENCY);

    /** The value {@code "third_party_dependency"}. */
    public static final ConditionKind THIRD_PARTY_DEPENDENCY =
            new ConditionKind("third_party_dependency", Value.THIRD_PARTY_DEPENDENCY);

    private static final Map<String, ConditionKind> constants =
            Map.ofEntries(
                    Map.entry("authentication_level", AUTHENTICATION_LEVEL),
                    Map.entry("authorization_role", AUTHORIZATION_ROLE),
                    Map.entry("user_interaction", USER_INTERACTION),
                    Map.entry("system_configuration", SYSTEM_CONFIGURATION),
                    Map.entry("network_routing", NETWORK_ROUTING),
                    Map.entry("environmental_dependency", ENVIRONMENTAL_DEPENDENCY),
                    Map.entry("data_state", DATA_STATE),
                    Map.entry("timing_dependency", TIMING_DEPENDENCY),
                    Map.entry("third_party_dependency", THIRD_PARTY_DEPENDENCY));

    private final String value;
    private final Value variant;

    private ConditionKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ConditionKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ConditionKind of(String value) {
        ConditionKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ConditionKind(value, Value._UNKNOWN);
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
                    "unknown ConditionKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ConditionKind && Objects.equals(value, ((ConditionKind) o).value);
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
        /** The {@code AUTHENTICATION_LEVEL} constant. */
        AUTHENTICATION_LEVEL,
        /** The {@code AUTHORIZATION_ROLE} constant. */
        AUTHORIZATION_ROLE,
        /** The {@code USER_INTERACTION} constant. */
        USER_INTERACTION,
        /** The {@code SYSTEM_CONFIGURATION} constant. */
        SYSTEM_CONFIGURATION,
        /** The {@code NETWORK_ROUTING} constant. */
        NETWORK_ROUTING,
        /** The {@code ENVIRONMENTAL_DEPENDENCY} constant. */
        ENVIRONMENTAL_DEPENDENCY,
        /** The {@code DATA_STATE} constant. */
        DATA_STATE,
        /** The {@code TIMING_DEPENDENCY} constant. */
        TIMING_DEPENDENCY,
        /** The {@code THIRD_PARTY_DEPENDENCY} constant. */
        THIRD_PARTY_DEPENDENCY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AUTHENTICATION_LEVEL} constant. */
        AUTHENTICATION_LEVEL,
        /** The {@code AUTHORIZATION_ROLE} constant. */
        AUTHORIZATION_ROLE,
        /** The {@code USER_INTERACTION} constant. */
        USER_INTERACTION,
        /** The {@code SYSTEM_CONFIGURATION} constant. */
        SYSTEM_CONFIGURATION,
        /** The {@code NETWORK_ROUTING} constant. */
        NETWORK_ROUTING,
        /** The {@code ENVIRONMENTAL_DEPENDENCY} constant. */
        ENVIRONMENTAL_DEPENDENCY,
        /** The {@code DATA_STATE} constant. */
        DATA_STATE,
        /** The {@code TIMING_DEPENDENCY} constant. */
        TIMING_DEPENDENCY,
        /** The {@code THIRD_PARTY_DEPENDENCY} constant. */
        THIRD_PARTY_DEPENDENCY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
