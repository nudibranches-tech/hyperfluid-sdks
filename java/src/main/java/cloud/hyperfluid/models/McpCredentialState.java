// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a credential stands.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class McpCredentialState implements ToQueryParam {
    /** The value {@code "not_needed"}. */
    public static final McpCredentialState NOT_NEEDED =
            new McpCredentialState("not_needed", Value.NOT_NEEDED);

    /** The value {@code "missing"}. */
    public static final McpCredentialState MISSING =
            new McpCredentialState("missing", Value.MISSING);

    /** The value {@code "pending"}. */
    public static final McpCredentialState PENDING =
            new McpCredentialState("pending", Value.PENDING);

    /** The value {@code "ready"}. */
    public static final McpCredentialState READY = new McpCredentialState("ready", Value.READY);

    /** The value {@code "address_changed"}. */
    public static final McpCredentialState ADDRESS_CHANGED =
            new McpCredentialState("address_changed", Value.ADDRESS_CHANGED);

    /** The value {@code "invalid"}. */
    public static final McpCredentialState INVALID =
            new McpCredentialState("invalid", Value.INVALID);

    /** The value {@code "store_unavailable"}. */
    public static final McpCredentialState STORE_UNAVAILABLE =
            new McpCredentialState("store_unavailable", Value.STORE_UNAVAILABLE);

    private static final Map<String, McpCredentialState> constants =
            Map.ofEntries(
                    Map.entry("not_needed", NOT_NEEDED),
                    Map.entry("missing", MISSING),
                    Map.entry("pending", PENDING),
                    Map.entry("ready", READY),
                    Map.entry("address_changed", ADDRESS_CHANGED),
                    Map.entry("invalid", INVALID),
                    Map.entry("store_unavailable", STORE_UNAVAILABLE));

    private final String value;
    private final Value variant;

    private McpCredentialState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown McpCredentialState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static McpCredentialState of(String value) {
        McpCredentialState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new McpCredentialState(value, Value._UNKNOWN);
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
                    "unknown McpCredentialState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof McpCredentialState
                && Objects.equals(value, ((McpCredentialState) o).value);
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
        /** The {@code NOT_NEEDED} constant. */
        NOT_NEEDED,
        /** The {@code MISSING} constant. */
        MISSING,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code ADDRESS_CHANGED} constant. */
        ADDRESS_CHANGED,
        /** The {@code INVALID} constant. */
        INVALID,
        /** The {@code STORE_UNAVAILABLE} constant. */
        STORE_UNAVAILABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_NEEDED} constant. */
        NOT_NEEDED,
        /** The {@code MISSING} constant. */
        MISSING,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code ADDRESS_CHANGED} constant. */
        ADDRESS_CHANGED,
        /** The {@code INVALID} constant. */
        INVALID,
        /** The {@code STORE_UNAVAILABLE} constant. */
        STORE_UNAVAILABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
