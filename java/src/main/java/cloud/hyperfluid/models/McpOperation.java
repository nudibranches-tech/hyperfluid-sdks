// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The MCP operation.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class McpOperation implements ToQueryParam {
    /** The value {@code "mcp.call"}. */
    public static final McpOperation MCP_CALL = new McpOperation("mcp.call", Value.MCP_CALL);

    /** The value {@code "mcp.list"}. */
    public static final McpOperation MCP_LIST = new McpOperation("mcp.list", Value.MCP_LIST);

    private static final Map<String, McpOperation> constants =
            Map.ofEntries(Map.entry("mcp.call", MCP_CALL), Map.entry("mcp.list", MCP_LIST));

    private final String value;
    private final Value variant;

    private McpOperation(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown McpOperation holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static McpOperation of(String value) {
        McpOperation constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new McpOperation(value, Value._UNKNOWN);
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
                    "unknown McpOperation: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof McpOperation && Objects.equals(value, ((McpOperation) o).value);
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
        /** The {@code MCP_CALL} constant. */
        MCP_CALL,
        /** The {@code MCP_LIST} constant. */
        MCP_LIST
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MCP_CALL} constant. */
        MCP_CALL,
        /** The {@code MCP_LIST} constant. */
        MCP_LIST,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
