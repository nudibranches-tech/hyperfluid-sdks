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
public final class McpServerState implements ToQueryParam {
    /** The value {@code "ready"}. */
    public static final McpServerState READY = new McpServerState("ready", Value.READY);

    /** The value {@code "suspended"}. */
    public static final McpServerState SUSPENDED = new McpServerState("suspended", Value.SUSPENDED);

    /** The value {@code "credential_missing"}. */
    public static final McpServerState CREDENTIAL_MISSING =
            new McpServerState("credential_missing", Value.CREDENTIAL_MISSING);

    /** The value {@code "address_changed"}. */
    public static final McpServerState ADDRESS_CHANGED =
            new McpServerState("address_changed", Value.ADDRESS_CHANGED);

    /** The value {@code "no_tool_enabled"}. */
    public static final McpServerState NO_TOOL_ENABLED =
            new McpServerState("no_tool_enabled", Value.NO_TOOL_ENABLED);

    /** The value {@code "platform_not_ready"}. */
    public static final McpServerState PLATFORM_NOT_READY =
            new McpServerState("platform_not_ready", Value.PLATFORM_NOT_READY);

    /** The value {@code "no_longer_offered"}. */
    public static final McpServerState NO_LONGER_OFFERED =
            new McpServerState("no_longer_offered", Value.NO_LONGER_OFFERED);

    /** The value {@code "pending"}. */
    public static final McpServerState PENDING = new McpServerState("pending", Value.PENDING);

    /** The value {@code "deleting"}. */
    public static final McpServerState DELETING = new McpServerState("deleting", Value.DELETING);

    /** The value {@code "invalid"}. */
    public static final McpServerState INVALID = new McpServerState("invalid", Value.INVALID);

    private static final Map<String, McpServerState> constants =
            Map.ofEntries(
                    Map.entry("ready", READY),
                    Map.entry("suspended", SUSPENDED),
                    Map.entry("credential_missing", CREDENTIAL_MISSING),
                    Map.entry("address_changed", ADDRESS_CHANGED),
                    Map.entry("no_tool_enabled", NO_TOOL_ENABLED),
                    Map.entry("platform_not_ready", PLATFORM_NOT_READY),
                    Map.entry("no_longer_offered", NO_LONGER_OFFERED),
                    Map.entry("pending", PENDING),
                    Map.entry("deleting", DELETING),
                    Map.entry("invalid", INVALID));

    private final String value;
    private final Value variant;

    private McpServerState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown McpServerState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static McpServerState of(String value) {
        McpServerState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new McpServerState(value, Value._UNKNOWN);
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
                    "unknown McpServerState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof McpServerState && Objects.equals(value, ((McpServerState) o).value);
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
        /** The {@code READY} constant. */
        READY,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code CREDENTIAL_MISSING} constant. */
        CREDENTIAL_MISSING,
        /** The {@code ADDRESS_CHANGED} constant. */
        ADDRESS_CHANGED,
        /** The {@code NO_TOOL_ENABLED} constant. */
        NO_TOOL_ENABLED,
        /** The {@code PLATFORM_NOT_READY} constant. */
        PLATFORM_NOT_READY,
        /** The {@code NO_LONGER_OFFERED} constant. */
        NO_LONGER_OFFERED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code DELETING} constant. */
        DELETING,
        /** The {@code INVALID} constant. */
        INVALID
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code READY} constant. */
        READY,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code CREDENTIAL_MISSING} constant. */
        CREDENTIAL_MISSING,
        /** The {@code ADDRESS_CHANGED} constant. */
        ADDRESS_CHANGED,
        /** The {@code NO_TOOL_ENABLED} constant. */
        NO_TOOL_ENABLED,
        /** The {@code PLATFORM_NOT_READY} constant. */
        PLATFORM_NOT_READY,
        /** The {@code NO_LONGER_OFFERED} constant. */
        NO_LONGER_OFFERED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code DELETING} constant. */
        DELETING,
        /** The {@code INVALID} constant. */
        INVALID,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
