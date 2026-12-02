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
public final class ArgocdUnresolvedReason implements ToQueryParam {
    /** The value {@code "not_connected"}. */
    public static final ArgocdUnresolvedReason NOT_CONNECTED =
            new ArgocdUnresolvedReason("not_connected", Value.NOT_CONNECTED);

    /** The value {@code "not_found"}. */
    public static final ArgocdUnresolvedReason NOT_FOUND =
            new ArgocdUnresolvedReason("not_found", Value.NOT_FOUND);

    /** The value {@code "outside_environment"}. */
    public static final ArgocdUnresolvedReason OUTSIDE_ENVIRONMENT =
            new ArgocdUnresolvedReason("outside_environment", Value.OUTSIDE_ENVIRONMENT);

    /** The value {@code "unreachable"}. */
    public static final ArgocdUnresolvedReason UNREACHABLE =
            new ArgocdUnresolvedReason("unreachable", Value.UNREACHABLE);

    /** The value {@code "token_rejected"}. */
    public static final ArgocdUnresolvedReason TOKEN_REJECTED =
            new ArgocdUnresolvedReason("token_rejected", Value.TOKEN_REJECTED);

    /** The value {@code "busy"}. */
    public static final ArgocdUnresolvedReason BUSY =
            new ArgocdUnresolvedReason("busy", Value.BUSY);

    /** The value {@code "timeout"}. */
    public static final ArgocdUnresolvedReason TIMEOUT =
            new ArgocdUnresolvedReason("timeout", Value.TIMEOUT);

    private static final Map<String, ArgocdUnresolvedReason> constants =
            Map.ofEntries(
                    Map.entry("not_connected", NOT_CONNECTED),
                    Map.entry("not_found", NOT_FOUND),
                    Map.entry("outside_environment", OUTSIDE_ENVIRONMENT),
                    Map.entry("unreachable", UNREACHABLE),
                    Map.entry("token_rejected", TOKEN_REJECTED),
                    Map.entry("busy", BUSY),
                    Map.entry("timeout", TIMEOUT));

    private final String value;
    private final Value variant;

    private ArgocdUnresolvedReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ArgocdUnresolvedReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ArgocdUnresolvedReason of(String value) {
        ArgocdUnresolvedReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ArgocdUnresolvedReason(value, Value._UNKNOWN);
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
                    "unknown ArgocdUnresolvedReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ArgocdUnresolvedReason
                && Objects.equals(value, ((ArgocdUnresolvedReason) o).value);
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
        /** The {@code NOT_CONNECTED} constant. */
        NOT_CONNECTED,
        /** The {@code NOT_FOUND} constant. */
        NOT_FOUND,
        /** The {@code OUTSIDE_ENVIRONMENT} constant. */
        OUTSIDE_ENVIRONMENT,
        /** The {@code UNREACHABLE} constant. */
        UNREACHABLE,
        /** The {@code TOKEN_REJECTED} constant. */
        TOKEN_REJECTED,
        /** The {@code BUSY} constant. */
        BUSY,
        /** The {@code TIMEOUT} constant. */
        TIMEOUT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_CONNECTED} constant. */
        NOT_CONNECTED,
        /** The {@code NOT_FOUND} constant. */
        NOT_FOUND,
        /** The {@code OUTSIDE_ENVIRONMENT} constant. */
        OUTSIDE_ENVIRONMENT,
        /** The {@code UNREACHABLE} constant. */
        UNREACHABLE,
        /** The {@code TOKEN_REJECTED} constant. */
        TOKEN_REJECTED,
        /** The {@code BUSY} constant. */
        BUSY,
        /** The {@code TIMEOUT} constant. */
        TIMEOUT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
