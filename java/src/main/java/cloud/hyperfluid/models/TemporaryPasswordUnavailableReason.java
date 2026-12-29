// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why the caller cannot ask for a temporary password now.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TemporaryPasswordUnavailableReason implements ToQueryParam {
    /** The value {@code "identity_login_unavailable"}. */
    public static final TemporaryPasswordUnavailableReason IDENTITY_LOGIN_UNAVAILABLE =
            new TemporaryPasswordUnavailableReason(
                    "identity_login_unavailable", Value.IDENTITY_LOGIN_UNAVAILABLE);

    /** The value {@code "rule_forbids"}. */
    public static final TemporaryPasswordUnavailableReason RULE_FORBIDS =
            new TemporaryPasswordUnavailableReason("rule_forbids", Value.RULE_FORBIDS);

    /** The value {@code "pooler"}. */
    public static final TemporaryPasswordUnavailableReason POOLER =
            new TemporaryPasswordUnavailableReason("pooler", Value.POOLER);

    /** The value {@code "role_conflict"}. */
    public static final TemporaryPasswordUnavailableReason ROLE_CONFLICT =
            new TemporaryPasswordUnavailableReason("role_conflict", Value.ROLE_CONFLICT);

    /** The value {@code "frozen"}. */
    public static final TemporaryPasswordUnavailableReason FROZEN =
            new TemporaryPasswordUnavailableReason("frozen", Value.FROZEN);

    /** The value {@code "not_ready"}. */
    public static final TemporaryPasswordUnavailableReason NOT_READY =
            new TemporaryPasswordUnavailableReason("not_ready", Value.NOT_READY);

    private static final Map<String, TemporaryPasswordUnavailableReason> constants =
            Map.ofEntries(
                    Map.entry("identity_login_unavailable", IDENTITY_LOGIN_UNAVAILABLE),
                    Map.entry("rule_forbids", RULE_FORBIDS),
                    Map.entry("pooler", POOLER),
                    Map.entry("role_conflict", ROLE_CONFLICT),
                    Map.entry("frozen", FROZEN),
                    Map.entry("not_ready", NOT_READY));

    private final String value;
    private final Value variant;

    private TemporaryPasswordUnavailableReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TemporaryPasswordUnavailableReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TemporaryPasswordUnavailableReason of(String value) {
        TemporaryPasswordUnavailableReason constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new TemporaryPasswordUnavailableReason(value, Value._UNKNOWN);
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
                    "unknown TemporaryPasswordUnavailableReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TemporaryPasswordUnavailableReason
                && Objects.equals(value, ((TemporaryPasswordUnavailableReason) o).value);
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
        /** The {@code IDENTITY_LOGIN_UNAVAILABLE} constant. */
        IDENTITY_LOGIN_UNAVAILABLE,
        /** The {@code RULE_FORBIDS} constant. */
        RULE_FORBIDS,
        /** The {@code POOLER} constant. */
        POOLER,
        /** The {@code ROLE_CONFLICT} constant. */
        ROLE_CONFLICT,
        /** The {@code FROZEN} constant. */
        FROZEN,
        /** The {@code NOT_READY} constant. */
        NOT_READY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code IDENTITY_LOGIN_UNAVAILABLE} constant. */
        IDENTITY_LOGIN_UNAVAILABLE,
        /** The {@code RULE_FORBIDS} constant. */
        RULE_FORBIDS,
        /** The {@code POOLER} constant. */
        POOLER,
        /** The {@code ROLE_CONFLICT} constant. */
        ROLE_CONFLICT,
        /** The {@code FROZEN} constant. */
        FROZEN,
        /** The {@code NOT_READY} constant. */
        NOT_READY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
