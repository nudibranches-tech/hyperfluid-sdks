// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a run failed, as a code the console translates and a plain sentence.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RunErrorCode implements ToQueryParam {
    /** The value {@code "workstation_unavailable"}. */
    public static final RunErrorCode WORKSTATION_UNAVAILABLE =
            new RunErrorCode("workstation_unavailable", Value.WORKSTATION_UNAVAILABLE);

    /** The value {@code "no_room"}. */
    public static final RunErrorCode NO_ROOM = new RunErrorCode("no_room", Value.NO_ROOM);

    /** The value {@code "owner_lost_access"}. */
    public static final RunErrorCode OWNER_LOST_ACCESS =
            new RunErrorCode("owner_lost_access", Value.OWNER_LOST_ACCESS);

    /** The value {@code "turn_failed"}. */
    public static final RunErrorCode TURN_FAILED =
            new RunErrorCode("turn_failed", Value.TURN_FAILED);

    /** The value {@code "timeout"}. */
    public static final RunErrorCode TIMEOUT = new RunErrorCode("timeout", Value.TIMEOUT);

    /** The value {@code "no_push"}. */
    public static final RunErrorCode NO_PUSH = new RunErrorCode("no_push", Value.NO_PUSH);

    /** The value {@code "model_auth_failed"}. */
    public static final RunErrorCode MODEL_AUTH_FAILED =
            new RunErrorCode("model_auth_failed", Value.MODEL_AUTH_FAILED);

    /** The value {@code "builder_replaced"}. */
    public static final RunErrorCode BUILDER_REPLACED =
            new RunErrorCode("builder_replaced", Value.BUILDER_REPLACED);

    /** The value {@code "model_provider_unsupported"}. */
    public static final RunErrorCode MODEL_PROVIDER_UNSUPPORTED =
            new RunErrorCode("model_provider_unsupported", Value.MODEL_PROVIDER_UNSUPPORTED);

    private static final Map<String, RunErrorCode> constants =
            Map.ofEntries(
                    Map.entry("workstation_unavailable", WORKSTATION_UNAVAILABLE),
                    Map.entry("no_room", NO_ROOM),
                    Map.entry("owner_lost_access", OWNER_LOST_ACCESS),
                    Map.entry("turn_failed", TURN_FAILED),
                    Map.entry("timeout", TIMEOUT),
                    Map.entry("no_push", NO_PUSH),
                    Map.entry("model_auth_failed", MODEL_AUTH_FAILED),
                    Map.entry("builder_replaced", BUILDER_REPLACED),
                    Map.entry("model_provider_unsupported", MODEL_PROVIDER_UNSUPPORTED));

    private final String value;
    private final Value variant;

    private RunErrorCode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RunErrorCode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RunErrorCode of(String value) {
        RunErrorCode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RunErrorCode(value, Value._UNKNOWN);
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
                    "unknown RunErrorCode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RunErrorCode && Objects.equals(value, ((RunErrorCode) o).value);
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
        /** The {@code WORKSTATION_UNAVAILABLE} constant. */
        WORKSTATION_UNAVAILABLE,
        /** The {@code NO_ROOM} constant. */
        NO_ROOM,
        /** The {@code OWNER_LOST_ACCESS} constant. */
        OWNER_LOST_ACCESS,
        /** The {@code TURN_FAILED} constant. */
        TURN_FAILED,
        /** The {@code TIMEOUT} constant. */
        TIMEOUT,
        /** The {@code NO_PUSH} constant. */
        NO_PUSH,
        /** The {@code MODEL_AUTH_FAILED} constant. */
        MODEL_AUTH_FAILED,
        /** The {@code BUILDER_REPLACED} constant. */
        BUILDER_REPLACED,
        /** The {@code MODEL_PROVIDER_UNSUPPORTED} constant. */
        MODEL_PROVIDER_UNSUPPORTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code WORKSTATION_UNAVAILABLE} constant. */
        WORKSTATION_UNAVAILABLE,
        /** The {@code NO_ROOM} constant. */
        NO_ROOM,
        /** The {@code OWNER_LOST_ACCESS} constant. */
        OWNER_LOST_ACCESS,
        /** The {@code TURN_FAILED} constant. */
        TURN_FAILED,
        /** The {@code TIMEOUT} constant. */
        TIMEOUT,
        /** The {@code NO_PUSH} constant. */
        NO_PUSH,
        /** The {@code MODEL_AUTH_FAILED} constant. */
        MODEL_AUTH_FAILED,
        /** The {@code BUILDER_REPLACED} constant. */
        BUILDER_REPLACED,
        /** The {@code MODEL_PROVIDER_UNSUPPORTED} constant. */
        MODEL_PROVIDER_UNSUPPORTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
