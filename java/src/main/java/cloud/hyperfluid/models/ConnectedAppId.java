// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * An app users sign in to from their own tools, named by its client id.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ConnectedAppId implements ToQueryParam {
    /** The value {@code "hfctl"}. */
    public static final ConnectedAppId HFCTL = new ConnectedAppId("hfctl", Value.HFCTL);

    /** The value {@code "hf-mcp"}. */
    public static final ConnectedAppId HF_MCP = new ConnectedAppId("hf-mcp", Value.HF_MCP);

    /** The value {@code "hf-mcp-hosted"}. */
    public static final ConnectedAppId HF_MCP_HOSTED =
            new ConnectedAppId("hf-mcp-hosted", Value.HF_MCP_HOSTED);

    private static final Map<String, ConnectedAppId> constants =
            Map.ofEntries(
                    Map.entry("hfctl", HFCTL),
                    Map.entry("hf-mcp", HF_MCP),
                    Map.entry("hf-mcp-hosted", HF_MCP_HOSTED));

    private final String value;
    private final Value variant;

    private ConnectedAppId(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ConnectedAppId holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ConnectedAppId of(String value) {
        ConnectedAppId constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ConnectedAppId(value, Value._UNKNOWN);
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
                    "unknown ConnectedAppId: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ConnectedAppId && Objects.equals(value, ((ConnectedAppId) o).value);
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
        /** The {@code HFCTL} constant. */
        HFCTL,
        /** The {@code HF_MCP} constant. */
        HF_MCP,
        /** The {@code HF_MCP_HOSTED} constant. */
        HF_MCP_HOSTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code HFCTL} constant. */
        HFCTL,
        /** The {@code HF_MCP} constant. */
        HF_MCP,
        /** The {@code HF_MCP_HOSTED} constant. */
        HF_MCP_HOSTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
