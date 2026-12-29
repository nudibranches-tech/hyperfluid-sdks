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
public final class McpCertificationState implements ToQueryParam {
    /** The value {@code "valid"}. */
    public static final McpCertificationState VALID =
            new McpCertificationState("valid", Value.VALID);

    /** The value {@code "ends_soon"}. */
    public static final McpCertificationState ENDS_SOON =
            new McpCertificationState("ends_soon", Value.ENDS_SOON);

    /** The value {@code "expired"}. */
    public static final McpCertificationState EXPIRED =
            new McpCertificationState("expired", Value.EXPIRED);

    private static final Map<String, McpCertificationState> constants =
            Map.ofEntries(
                    Map.entry("valid", VALID),
                    Map.entry("ends_soon", ENDS_SOON),
                    Map.entry("expired", EXPIRED));

    private final String value;
    private final Value variant;

    private McpCertificationState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown McpCertificationState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static McpCertificationState of(String value) {
        McpCertificationState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new McpCertificationState(value, Value._UNKNOWN);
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
                    "unknown McpCertificationState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof McpCertificationState
                && Objects.equals(value, ((McpCertificationState) o).value);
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
        /** The {@code VALID} constant. */
        VALID,
        /** The {@code ENDS_SOON} constant. */
        ENDS_SOON,
        /** The {@code EXPIRED} constant. */
        EXPIRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code VALID} constant. */
        VALID,
        /** The {@code ENDS_SOON} constant. */
        ENDS_SOON,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
