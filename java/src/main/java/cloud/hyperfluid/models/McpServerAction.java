// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a member did to a tool server of their organization.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class McpServerAction implements ToQueryParam {
    /** The value {@code "enabled"}. */
    public static final McpServerAction ENABLED = new McpServerAction("enabled", Value.ENABLED);

    /** The value {@code "updated"}. */
    public static final McpServerAction UPDATED = new McpServerAction("updated", Value.UPDATED);

    /** The value {@code "suspended"}. */
    public static final McpServerAction SUSPENDED =
            new McpServerAction("suspended", Value.SUSPENDED);

    /** The value {@code "resumed"}. */
    public static final McpServerAction RESUMED = new McpServerAction("resumed", Value.RESUMED);

    /** The value {@code "removed"}. */
    public static final McpServerAction REMOVED = new McpServerAction("removed", Value.REMOVED);

    /** The value {@code "credential_set"}. */
    public static final McpServerAction CREDENTIAL_SET =
            new McpServerAction("credential_set", Value.CREDENTIAL_SET);

    /** The value {@code "credential_removed"}. */
    public static final McpServerAction CREDENTIAL_REMOVED =
            new McpServerAction("credential_removed", Value.CREDENTIAL_REMOVED);

    private static final Map<String, McpServerAction> constants =
            Map.ofEntries(
                    Map.entry("enabled", ENABLED),
                    Map.entry("updated", UPDATED),
                    Map.entry("suspended", SUSPENDED),
                    Map.entry("resumed", RESUMED),
                    Map.entry("removed", REMOVED),
                    Map.entry("credential_set", CREDENTIAL_SET),
                    Map.entry("credential_removed", CREDENTIAL_REMOVED));

    private final String value;
    private final Value variant;

    private McpServerAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown McpServerAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static McpServerAction of(String value) {
        McpServerAction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new McpServerAction(value, Value._UNKNOWN);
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
                    "unknown McpServerAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof McpServerAction && Objects.equals(value, ((McpServerAction) o).value);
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
        /** The {@code ENABLED} constant. */
        ENABLED,
        /** The {@code UPDATED} constant. */
        UPDATED,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code RESUMED} constant. */
        RESUMED,
        /** The {@code REMOVED} constant. */
        REMOVED,
        /** The {@code CREDENTIAL_SET} constant. */
        CREDENTIAL_SET,
        /** The {@code CREDENTIAL_REMOVED} constant. */
        CREDENTIAL_REMOVED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ENABLED} constant. */
        ENABLED,
        /** The {@code UPDATED} constant. */
        UPDATED,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** The {@code RESUMED} constant. */
        RESUMED,
        /** The {@code REMOVED} constant. */
        REMOVED,
        /** The {@code CREDENTIAL_SET} constant. */
        CREDENTIAL_SET,
        /** The {@code CREDENTIAL_REMOVED} constant. */
        CREDENTIAL_REMOVED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
