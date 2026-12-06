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
public final class RequestKind implements ToQueryParam {
    /** The value {@code "permission"}. */
    public static final RequestKind PERMISSION = new RequestKind("permission", Value.PERMISSION);

    /** The value {@code "feature"}. */
    public static final RequestKind FEATURE = new RequestKind("feature", Value.FEATURE);

    /** The value {@code "quota"}. */
    public static final RequestKind QUOTA = new RequestKind("quota", Value.QUOTA);

    /** The value {@code "llm_key_limit"}. */
    public static final RequestKind LLM_KEY_LIMIT =
            new RequestKind("llm_key_limit", Value.LLM_KEY_LIMIT);

    /** The value {@code "approval_rule_change"}. */
    public static final RequestKind APPROVAL_RULE_CHANGE =
            new RequestKind("approval_rule_change", Value.APPROVAL_RULE_CHANGE);

    /** The value {@code "role_change"}. */
    public static final RequestKind ROLE_CHANGE = new RequestKind("role_change", Value.ROLE_CHANGE);

    /** The value {@code "service_account_access"}. */
    public static final RequestKind SERVICE_ACCOUNT_ACCESS =
            new RequestKind("service_account_access", Value.SERVICE_ACCOUNT_ACCESS);

    private static final Map<String, RequestKind> constants =
            Map.ofEntries(
                    Map.entry("permission", PERMISSION),
                    Map.entry("feature", FEATURE),
                    Map.entry("quota", QUOTA),
                    Map.entry("llm_key_limit", LLM_KEY_LIMIT),
                    Map.entry("approval_rule_change", APPROVAL_RULE_CHANGE),
                    Map.entry("role_change", ROLE_CHANGE),
                    Map.entry("service_account_access", SERVICE_ACCOUNT_ACCESS));

    private final String value;
    private final Value variant;

    private RequestKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RequestKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RequestKind of(String value) {
        RequestKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RequestKind(value, Value._UNKNOWN);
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
                    "unknown RequestKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RequestKind && Objects.equals(value, ((RequestKind) o).value);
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
        /** The {@code PERMISSION} constant. */
        PERMISSION,
        /** The {@code FEATURE} constant. */
        FEATURE,
        /** The {@code QUOTA} constant. */
        QUOTA,
        /** The {@code LLM_KEY_LIMIT} constant. */
        LLM_KEY_LIMIT,
        /** The {@code APPROVAL_RULE_CHANGE} constant. */
        APPROVAL_RULE_CHANGE,
        /** The {@code ROLE_CHANGE} constant. */
        ROLE_CHANGE,
        /** The {@code SERVICE_ACCOUNT_ACCESS} constant. */
        SERVICE_ACCOUNT_ACCESS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PERMISSION} constant. */
        PERMISSION,
        /** The {@code FEATURE} constant. */
        FEATURE,
        /** The {@code QUOTA} constant. */
        QUOTA,
        /** The {@code LLM_KEY_LIMIT} constant. */
        LLM_KEY_LIMIT,
        /** The {@code APPROVAL_RULE_CHANGE} constant. */
        APPROVAL_RULE_CHANGE,
        /** The {@code ROLE_CHANGE} constant. */
        ROLE_CHANGE,
        /** The {@code SERVICE_ACCOUNT_ACCESS} constant. */
        SERVICE_ACCOUNT_ACCESS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
