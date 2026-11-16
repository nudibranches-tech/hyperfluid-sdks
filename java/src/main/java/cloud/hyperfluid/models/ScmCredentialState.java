// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What the console, or the pod, found out about the credential.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ScmCredentialState implements ToQueryParam {
    /** The value {@code "valid"}. */
    public static final ScmCredentialState VALID = new ScmCredentialState("valid", Value.VALID);

    /** The value {@code "expiring_soon"}. */
    public static final ScmCredentialState EXPIRING_SOON =
            new ScmCredentialState("expiring_soon", Value.EXPIRING_SOON);

    /** The value {@code "expired"}. */
    public static final ScmCredentialState EXPIRED =
            new ScmCredentialState("expired", Value.EXPIRED);

    /** The value {@code "rejected"}. */
    public static final ScmCredentialState REJECTED =
            new ScmCredentialState("rejected", Value.REJECTED);

    /** The value {@code "insufficient_scope"}. */
    public static final ScmCredentialState INSUFFICIENT_SCOPE =
            new ScmCredentialState("insufficient_scope", Value.INSUFFICIENT_SCOPE);

    /** The value {@code "restricted"}. */
    public static final ScmCredentialState RESTRICTED =
            new ScmCredentialState("restricted", Value.RESTRICTED);

    /** The value {@code "unreachable"}. */
    public static final ScmCredentialState UNREACHABLE =
            new ScmCredentialState("unreachable", Value.UNREACHABLE);

    /** The value {@code "rate_limited"}. */
    public static final ScmCredentialState RATE_LIMITED =
            new ScmCredentialState("rate_limited", Value.RATE_LIMITED);

    /** The value {@code "missing"}. */
    public static final ScmCredentialState MISSING =
            new ScmCredentialState("missing", Value.MISSING);

    /** The value {@code "not_checkable"}. */
    public static final ScmCredentialState NOT_CHECKABLE =
            new ScmCredentialState("not_checkable", Value.NOT_CHECKABLE);

    private static final Map<String, ScmCredentialState> constants =
            Map.ofEntries(
                    Map.entry("valid", VALID),
                    Map.entry("expiring_soon", EXPIRING_SOON),
                    Map.entry("expired", EXPIRED),
                    Map.entry("rejected", REJECTED),
                    Map.entry("insufficient_scope", INSUFFICIENT_SCOPE),
                    Map.entry("restricted", RESTRICTED),
                    Map.entry("unreachable", UNREACHABLE),
                    Map.entry("rate_limited", RATE_LIMITED),
                    Map.entry("missing", MISSING),
                    Map.entry("not_checkable", NOT_CHECKABLE));

    private final String value;
    private final Value variant;

    private ScmCredentialState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ScmCredentialState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ScmCredentialState of(String value) {
        ScmCredentialState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ScmCredentialState(value, Value._UNKNOWN);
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
                    "unknown ScmCredentialState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ScmCredentialState
                && Objects.equals(value, ((ScmCredentialState) o).value);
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
        /** The {@code EXPIRING_SOON} constant. */
        EXPIRING_SOON,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code REJECTED} constant. */
        REJECTED,
        /** The {@code INSUFFICIENT_SCOPE} constant. */
        INSUFFICIENT_SCOPE,
        /** The {@code RESTRICTED} constant. */
        RESTRICTED,
        /** The {@code UNREACHABLE} constant. */
        UNREACHABLE,
        /** The {@code RATE_LIMITED} constant. */
        RATE_LIMITED,
        /** The {@code MISSING} constant. */
        MISSING,
        /** The {@code NOT_CHECKABLE} constant. */
        NOT_CHECKABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code VALID} constant. */
        VALID,
        /** The {@code EXPIRING_SOON} constant. */
        EXPIRING_SOON,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code REJECTED} constant. */
        REJECTED,
        /** The {@code INSUFFICIENT_SCOPE} constant. */
        INSUFFICIENT_SCOPE,
        /** The {@code RESTRICTED} constant. */
        RESTRICTED,
        /** The {@code UNREACHABLE} constant. */
        UNREACHABLE,
        /** The {@code RATE_LIMITED} constant. */
        RATE_LIMITED,
        /** The {@code MISSING} constant. */
        MISSING,
        /** The {@code NOT_CHECKABLE} constant. */
        NOT_CHECKABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
