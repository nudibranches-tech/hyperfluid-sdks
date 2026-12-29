// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a database cannot offer the feature now.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class IdentityLoginUnavailableReason implements ToQueryParam {
    /** The value {@code "unsupported_version"}. */
    public static final IdentityLoginUnavailableReason UNSUPPORTED_VERSION =
            new IdentityLoginUnavailableReason("unsupported_version", Value.UNSUPPORTED_VERSION);

    /** The value {@code "unsupported_engine"}. */
    public static final IdentityLoginUnavailableReason UNSUPPORTED_ENGINE =
            new IdentityLoginUnavailableReason("unsupported_engine", Value.UNSUPPORTED_ENGINE);

    /** The value {@code "kill_switch_off"}. */
    public static final IdentityLoginUnavailableReason KILL_SWITCH_OFF =
            new IdentityLoginUnavailableReason("kill_switch_off", Value.KILL_SWITCH_OFF);

    /** The value {@code "rule_forbids"}. */
    public static final IdentityLoginUnavailableReason RULE_FORBIDS =
            new IdentityLoginUnavailableReason("rule_forbids", Value.RULE_FORBIDS);

    /** The value {@code "role_conflict"}. */
    public static final IdentityLoginUnavailableReason ROLE_CONFLICT =
            new IdentityLoginUnavailableReason("role_conflict", Value.ROLE_CONFLICT);

    /** The value {@code "preflight_failed"}. */
    public static final IdentityLoginUnavailableReason PREFLIGHT_FAILED =
            new IdentityLoginUnavailableReason("preflight_failed", Value.PREFLIGHT_FAILED);

    /** The value {@code "client_id_taken"}. */
    public static final IdentityLoginUnavailableReason CLIENT_ID_TAKEN =
            new IdentityLoginUnavailableReason("client_id_taken", Value.CLIENT_ID_TAKEN);

    /** The value {@code "unsupported_database_name"}. */
    public static final IdentityLoginUnavailableReason UNSUPPORTED_DATABASE_NAME =
            new IdentityLoginUnavailableReason(
                    "unsupported_database_name", Value.UNSUPPORTED_DATABASE_NAME);

    /** The value {@code "scope_not_ready"}. */
    public static final IdentityLoginUnavailableReason SCOPE_NOT_READY =
            new IdentityLoginUnavailableReason("scope_not_ready", Value.SCOPE_NOT_READY);

    /** The value {@code "setting_not_applied"}. */
    public static final IdentityLoginUnavailableReason SETTING_NOT_APPLIED =
            new IdentityLoginUnavailableReason("setting_not_applied", Value.SETTING_NOT_APPLIED);

    private static final Map<String, IdentityLoginUnavailableReason> constants =
            Map.ofEntries(
                    Map.entry("unsupported_version", UNSUPPORTED_VERSION),
                    Map.entry("unsupported_engine", UNSUPPORTED_ENGINE),
                    Map.entry("kill_switch_off", KILL_SWITCH_OFF),
                    Map.entry("rule_forbids", RULE_FORBIDS),
                    Map.entry("role_conflict", ROLE_CONFLICT),
                    Map.entry("preflight_failed", PREFLIGHT_FAILED),
                    Map.entry("client_id_taken", CLIENT_ID_TAKEN),
                    Map.entry("unsupported_database_name", UNSUPPORTED_DATABASE_NAME),
                    Map.entry("scope_not_ready", SCOPE_NOT_READY),
                    Map.entry("setting_not_applied", SETTING_NOT_APPLIED));

    private final String value;
    private final Value variant;

    private IdentityLoginUnavailableReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown IdentityLoginUnavailableReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static IdentityLoginUnavailableReason of(String value) {
        IdentityLoginUnavailableReason constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new IdentityLoginUnavailableReason(value, Value._UNKNOWN);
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
                    "unknown IdentityLoginUnavailableReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof IdentityLoginUnavailableReason
                && Objects.equals(value, ((IdentityLoginUnavailableReason) o).value);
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
        /** The {@code UNSUPPORTED_VERSION} constant. */
        UNSUPPORTED_VERSION,
        /** The {@code UNSUPPORTED_ENGINE} constant. */
        UNSUPPORTED_ENGINE,
        /** The {@code KILL_SWITCH_OFF} constant. */
        KILL_SWITCH_OFF,
        /** The {@code RULE_FORBIDS} constant. */
        RULE_FORBIDS,
        /** The {@code ROLE_CONFLICT} constant. */
        ROLE_CONFLICT,
        /** The {@code PREFLIGHT_FAILED} constant. */
        PREFLIGHT_FAILED,
        /** The {@code CLIENT_ID_TAKEN} constant. */
        CLIENT_ID_TAKEN,
        /** The {@code UNSUPPORTED_DATABASE_NAME} constant. */
        UNSUPPORTED_DATABASE_NAME,
        /** The {@code SCOPE_NOT_READY} constant. */
        SCOPE_NOT_READY,
        /** The {@code SETTING_NOT_APPLIED} constant. */
        SETTING_NOT_APPLIED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code UNSUPPORTED_VERSION} constant. */
        UNSUPPORTED_VERSION,
        /** The {@code UNSUPPORTED_ENGINE} constant. */
        UNSUPPORTED_ENGINE,
        /** The {@code KILL_SWITCH_OFF} constant. */
        KILL_SWITCH_OFF,
        /** The {@code RULE_FORBIDS} constant. */
        RULE_FORBIDS,
        /** The {@code ROLE_CONFLICT} constant. */
        ROLE_CONFLICT,
        /** The {@code PREFLIGHT_FAILED} constant. */
        PREFLIGHT_FAILED,
        /** The {@code CLIENT_ID_TAKEN} constant. */
        CLIENT_ID_TAKEN,
        /** The {@code UNSUPPORTED_DATABASE_NAME} constant. */
        UNSUPPORTED_DATABASE_NAME,
        /** The {@code SCOPE_NOT_READY} constant. */
        SCOPE_NOT_READY,
        /** The {@code SETTING_NOT_APPLIED} constant. */
        SETTING_NOT_APPLIED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
