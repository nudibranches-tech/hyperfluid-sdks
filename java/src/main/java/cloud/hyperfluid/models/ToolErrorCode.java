// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a step failed, as far as the model and the UI may know.
 *
 * <p>There is no <code>not_found</code>, <code>out_of_scope</code> or <code>forbidden</code>: they
 * are one code, <code>unavailable</code>, so the agent cannot tell a missing id from a denied one
 * (ADR-0080 H5). The detail stays in the server logs and the audit trail.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ToolErrorCode implements ToQueryParam {
    /** The value {@code "unavailable"}. */
    public static final ToolErrorCode UNAVAILABLE =
            new ToolErrorCode("unavailable", Value.UNAVAILABLE);

    /** The value {@code "invalid_args"}. */
    public static final ToolErrorCode INVALID_ARGS =
            new ToolErrorCode("invalid_args", Value.INVALID_ARGS);

    /** The value {@code "backend_busy"}. */
    public static final ToolErrorCode BACKEND_BUSY =
            new ToolErrorCode("backend_busy", Value.BACKEND_BUSY);

    /** The value {@code "timeout"}. */
    public static final ToolErrorCode TIMEOUT = new ToolErrorCode("timeout", Value.TIMEOUT);

    private static final Map<String, ToolErrorCode> constants =
            Map.ofEntries(
                    Map.entry("unavailable", UNAVAILABLE),
                    Map.entry("invalid_args", INVALID_ARGS),
                    Map.entry("backend_busy", BACKEND_BUSY),
                    Map.entry("timeout", TIMEOUT));

    private final String value;
    private final Value variant;

    private ToolErrorCode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ToolErrorCode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ToolErrorCode of(String value) {
        ToolErrorCode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ToolErrorCode(value, Value._UNKNOWN);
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
                    "unknown ToolErrorCode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ToolErrorCode && Objects.equals(value, ((ToolErrorCode) o).value);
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
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE,
        /** The {@code INVALID_ARGS} constant. */
        INVALID_ARGS,
        /** The {@code BACKEND_BUSY} constant. */
        BACKEND_BUSY,
        /** The {@code TIMEOUT} constant. */
        TIMEOUT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE,
        /** The {@code INVALID_ARGS} constant. */
        INVALID_ARGS,
        /** The {@code BACKEND_BUSY} constant. */
        BACKEND_BUSY,
        /** The {@code TIMEOUT} constant. */
        TIMEOUT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
