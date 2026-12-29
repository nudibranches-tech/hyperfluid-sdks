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
public final class McpCallState implements ToQueryParam {
    /** The value {@code "succeeded"}. */
    public static final McpCallState SUCCEEDED = new McpCallState("succeeded", Value.SUCCEEDED);

    /** The value {@code "failed"}. */
    public static final McpCallState FAILED = new McpCallState("failed", Value.FAILED);

    /** The value {@code "refused"}. */
    public static final McpCallState REFUSED = new McpCallState("refused", Value.REFUSED);

    /** The value {@code "unknown"}. */
    public static final McpCallState UNKNOWN = new McpCallState("unknown", Value.UNKNOWN);

    /** The value {@code "pending"}. */
    public static final McpCallState PENDING = new McpCallState("pending", Value.PENDING);

    private static final Map<String, McpCallState> constants =
            Map.ofEntries(
                    Map.entry("succeeded", SUCCEEDED),
                    Map.entry("failed", FAILED),
                    Map.entry("refused", REFUSED),
                    Map.entry("unknown", UNKNOWN),
                    Map.entry("pending", PENDING));

    private final String value;
    private final Value variant;

    private McpCallState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown McpCallState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static McpCallState of(String value) {
        McpCallState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new McpCallState(value, Value._UNKNOWN);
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
                    "unknown McpCallState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof McpCallState && Objects.equals(value, ((McpCallState) o).value);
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
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** The {@code PENDING} constant. */
        PENDING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** The {@code PENDING} constant. */
        PENDING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
