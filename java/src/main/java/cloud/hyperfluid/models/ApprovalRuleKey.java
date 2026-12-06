// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The approval rule a request resolves to: how many distinct approvers it needs. One key per family
 * of request, so an organization can ask more of the sensitive ones.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ApprovalRuleKey implements ToQueryParam {
    /** The value {@code "permission"}. */
    public static final ApprovalRuleKey PERMISSION =
            new ApprovalRuleKey("permission", Value.PERMISSION);

    /** The value {@code "permission_sensitive"}. */
    public static final ApprovalRuleKey PERMISSION_SENSITIVE =
            new ApprovalRuleKey("permission_sensitive", Value.PERMISSION_SENSITIVE);

    /** The value {@code "feature"}. */
    public static final ApprovalRuleKey FEATURE = new ApprovalRuleKey("feature", Value.FEATURE);

    /** The value {@code "quota"}. */
    public static final ApprovalRuleKey QUOTA = new ApprovalRuleKey("quota", Value.QUOTA);

    /** The value {@code "llm_key_limit"}. */
    public static final ApprovalRuleKey LLM_KEY_LIMIT =
            new ApprovalRuleKey("llm_key_limit", Value.LLM_KEY_LIMIT);

    /** The value {@code "service_account"}. */
    public static final ApprovalRuleKey SERVICE_ACCOUNT =
            new ApprovalRuleKey("service_account", Value.SERVICE_ACCOUNT);

    private static final Map<String, ApprovalRuleKey> constants =
            Map.ofEntries(
                    Map.entry("permission", PERMISSION),
                    Map.entry("permission_sensitive", PERMISSION_SENSITIVE),
                    Map.entry("feature", FEATURE),
                    Map.entry("quota", QUOTA),
                    Map.entry("llm_key_limit", LLM_KEY_LIMIT),
                    Map.entry("service_account", SERVICE_ACCOUNT));

    private final String value;
    private final Value variant;

    private ApprovalRuleKey(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ApprovalRuleKey holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ApprovalRuleKey of(String value) {
        ApprovalRuleKey constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ApprovalRuleKey(value, Value._UNKNOWN);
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
                    "unknown ApprovalRuleKey: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ApprovalRuleKey && Objects.equals(value, ((ApprovalRuleKey) o).value);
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
        /** The {@code PERMISSION_SENSITIVE} constant. */
        PERMISSION_SENSITIVE,
        /** The {@code FEATURE} constant. */
        FEATURE,
        /** The {@code QUOTA} constant. */
        QUOTA,
        /** The {@code LLM_KEY_LIMIT} constant. */
        LLM_KEY_LIMIT,
        /** The {@code SERVICE_ACCOUNT} constant. */
        SERVICE_ACCOUNT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PERMISSION} constant. */
        PERMISSION,
        /** The {@code PERMISSION_SENSITIVE} constant. */
        PERMISSION_SENSITIVE,
        /** The {@code FEATURE} constant. */
        FEATURE,
        /** The {@code QUOTA} constant. */
        QUOTA,
        /** The {@code LLM_KEY_LIMIT} constant. */
        LLM_KEY_LIMIT,
        /** The {@code SERVICE_ACCOUNT} constant. */
        SERVICE_ACCOUNT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
