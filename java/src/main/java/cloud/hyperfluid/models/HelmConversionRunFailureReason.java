// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a run ended <code>Failed</code> (§1.9). Stored on the console row as <code>failure_reason
 * </code>, and the key of the console's <code>failure.&lt;reason&gt;</code> copy.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class HelmConversionRunFailureReason implements ToQueryParam {
    /** The value {@code "invalid_ref"}. */
    public static final HelmConversionRunFailureReason INVALID_REF =
            new HelmConversionRunFailureReason("invalid_ref", Value.INVALID_REF);

    /** The value {@code "invalid_chart_path"}. */
    public static final HelmConversionRunFailureReason INVALID_CHART_PATH =
            new HelmConversionRunFailureReason("invalid_chart_path", Value.INVALID_CHART_PATH);

    /** The value {@code "clone_failed"}. */
    public static final HelmConversionRunFailureReason CLONE_FAILED =
            new HelmConversionRunFailureReason("clone_failed", Value.CLONE_FAILED);

    /** The value {@code "clone_auth_failed"}. */
    public static final HelmConversionRunFailureReason CLONE_AUTH_FAILED =
            new HelmConversionRunFailureReason("clone_auth_failed", Value.CLONE_AUTH_FAILED);

    /** The value {@code "repository_too_large"}. */
    public static final HelmConversionRunFailureReason REPOSITORY_TOO_LARGE =
            new HelmConversionRunFailureReason("repository_too_large", Value.REPOSITORY_TOO_LARGE);

    /** The value {@code "chart_not_found"}. */
    public static final HelmConversionRunFailureReason CHART_NOT_FOUND =
            new HelmConversionRunFailureReason("chart_not_found", Value.CHART_NOT_FOUND);

    /** The value {@code "chart_dependencies_missing"}. */
    public static final HelmConversionRunFailureReason CHART_DEPENDENCIES_MISSING =
            new HelmConversionRunFailureReason(
                    "chart_dependencies_missing", Value.CHART_DEPENDENCIES_MISSING);

    /** The value {@code "render_failed"}. */
    public static final HelmConversionRunFailureReason RENDER_FAILED =
            new HelmConversionRunFailureReason("render_failed", Value.RENDER_FAILED);

    /** The value {@code "model_unresolved"}. */
    public static final HelmConversionRunFailureReason MODEL_UNRESOLVED =
            new HelmConversionRunFailureReason("model_unresolved", Value.MODEL_UNRESOLVED);

    /** The value {@code "model_refused"}. */
    public static final HelmConversionRunFailureReason MODEL_REFUSED =
            new HelmConversionRunFailureReason("model_refused", Value.MODEL_REFUSED);

    /** The value {@code "inference_key_unreadable"}. */
    public static final HelmConversionRunFailureReason INFERENCE_KEY_UNREADABLE =
            new HelmConversionRunFailureReason(
                    "inference_key_unreadable", Value.INFERENCE_KEY_UNREADABLE);

    /** The value {@code "key_mint_failed"}. */
    public static final HelmConversionRunFailureReason KEY_MINT_FAILED =
            new HelmConversionRunFailureReason("key_mint_failed", Value.KEY_MINT_FAILED);

    /** The value {@code "policy_apply_failed"}. */
    public static final HelmConversionRunFailureReason POLICY_APPLY_FAILED =
            new HelmConversionRunFailureReason("policy_apply_failed", Value.POLICY_APPLY_FAILED);

    /** The value {@code "engine_failed"}. */
    public static final HelmConversionRunFailureReason ENGINE_FAILED =
            new HelmConversionRunFailureReason("engine_failed", Value.ENGINE_FAILED);

    /** The value {@code "token_budget_exhausted"}. */
    public static final HelmConversionRunFailureReason TOKEN_BUDGET_EXHAUSTED =
            new HelmConversionRunFailureReason(
                    "token_budget_exhausted", Value.TOKEN_BUDGET_EXHAUSTED);

    /** The value {@code "deadline_exceeded"}. */
    public static final HelmConversionRunFailureReason DEADLINE_EXCEEDED =
            new HelmConversionRunFailureReason("deadline_exceeded", Value.DEADLINE_EXCEEDED);

    /** The value {@code "bundle_missing"}. */
    public static final HelmConversionRunFailureReason BUNDLE_MISSING =
            new HelmConversionRunFailureReason("bundle_missing", Value.BUNDLE_MISSING);

    /** The value {@code "bundle_invalid"}. */
    public static final HelmConversionRunFailureReason BUNDLE_INVALID =
            new HelmConversionRunFailureReason("bundle_invalid", Value.BUNDLE_INVALID);

    /** The value {@code "validation_failed"}. */
    public static final HelmConversionRunFailureReason VALIDATION_FAILED =
            new HelmConversionRunFailureReason("validation_failed", Value.VALIDATION_FAILED);

    /** The value {@code "consent_withdrawn"}. */
    public static final HelmConversionRunFailureReason CONSENT_WITHDRAWN =
            new HelmConversionRunFailureReason("consent_withdrawn", Value.CONSENT_WITHDRAWN);

    /** The value {@code "swept"}. */
    public static final HelmConversionRunFailureReason SWEPT =
            new HelmConversionRunFailureReason("swept", Value.SWEPT);

    /** The value {@code "organization_suspended"}. */
    public static final HelmConversionRunFailureReason ORGANIZATION_SUSPENDED =
            new HelmConversionRunFailureReason(
                    "organization_suspended", Value.ORGANIZATION_SUSPENDED);

    private static final Map<String, HelmConversionRunFailureReason> constants =
            Map.ofEntries(
                    Map.entry("invalid_ref", INVALID_REF),
                    Map.entry("invalid_chart_path", INVALID_CHART_PATH),
                    Map.entry("clone_failed", CLONE_FAILED),
                    Map.entry("clone_auth_failed", CLONE_AUTH_FAILED),
                    Map.entry("repository_too_large", REPOSITORY_TOO_LARGE),
                    Map.entry("chart_not_found", CHART_NOT_FOUND),
                    Map.entry("chart_dependencies_missing", CHART_DEPENDENCIES_MISSING),
                    Map.entry("render_failed", RENDER_FAILED),
                    Map.entry("model_unresolved", MODEL_UNRESOLVED),
                    Map.entry("model_refused", MODEL_REFUSED),
                    Map.entry("inference_key_unreadable", INFERENCE_KEY_UNREADABLE),
                    Map.entry("key_mint_failed", KEY_MINT_FAILED),
                    Map.entry("policy_apply_failed", POLICY_APPLY_FAILED),
                    Map.entry("engine_failed", ENGINE_FAILED),
                    Map.entry("token_budget_exhausted", TOKEN_BUDGET_EXHAUSTED),
                    Map.entry("deadline_exceeded", DEADLINE_EXCEEDED),
                    Map.entry("bundle_missing", BUNDLE_MISSING),
                    Map.entry("bundle_invalid", BUNDLE_INVALID),
                    Map.entry("validation_failed", VALIDATION_FAILED),
                    Map.entry("consent_withdrawn", CONSENT_WITHDRAWN),
                    Map.entry("swept", SWEPT),
                    Map.entry("organization_suspended", ORGANIZATION_SUSPENDED));

    private final String value;
    private final Value variant;

    private HelmConversionRunFailureReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown HelmConversionRunFailureReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static HelmConversionRunFailureReason of(String value) {
        HelmConversionRunFailureReason constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new HelmConversionRunFailureReason(value, Value._UNKNOWN);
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
                    "unknown HelmConversionRunFailureReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof HelmConversionRunFailureReason
                && Objects.equals(value, ((HelmConversionRunFailureReason) o).value);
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
        /** The {@code INVALID_REF} constant. */
        INVALID_REF,
        /** The {@code INVALID_CHART_PATH} constant. */
        INVALID_CHART_PATH,
        /** The {@code CLONE_FAILED} constant. */
        CLONE_FAILED,
        /** The {@code CLONE_AUTH_FAILED} constant. */
        CLONE_AUTH_FAILED,
        /** The {@code REPOSITORY_TOO_LARGE} constant. */
        REPOSITORY_TOO_LARGE,
        /** The {@code CHART_NOT_FOUND} constant. */
        CHART_NOT_FOUND,
        /** The {@code CHART_DEPENDENCIES_MISSING} constant. */
        CHART_DEPENDENCIES_MISSING,
        /** The {@code RENDER_FAILED} constant. */
        RENDER_FAILED,
        /** The {@code MODEL_UNRESOLVED} constant. */
        MODEL_UNRESOLVED,
        /** The {@code MODEL_REFUSED} constant. */
        MODEL_REFUSED,
        /** The {@code INFERENCE_KEY_UNREADABLE} constant. */
        INFERENCE_KEY_UNREADABLE,
        /** The {@code KEY_MINT_FAILED} constant. */
        KEY_MINT_FAILED,
        /** The {@code POLICY_APPLY_FAILED} constant. */
        POLICY_APPLY_FAILED,
        /** The {@code ENGINE_FAILED} constant. */
        ENGINE_FAILED,
        /** The {@code TOKEN_BUDGET_EXHAUSTED} constant. */
        TOKEN_BUDGET_EXHAUSTED,
        /** The {@code DEADLINE_EXCEEDED} constant. */
        DEADLINE_EXCEEDED,
        /** The {@code BUNDLE_MISSING} constant. */
        BUNDLE_MISSING,
        /** The {@code BUNDLE_INVALID} constant. */
        BUNDLE_INVALID,
        /** The {@code VALIDATION_FAILED} constant. */
        VALIDATION_FAILED,
        /** The {@code CONSENT_WITHDRAWN} constant. */
        CONSENT_WITHDRAWN,
        /** The {@code SWEPT} constant. */
        SWEPT,
        /** The {@code ORGANIZATION_SUSPENDED} constant. */
        ORGANIZATION_SUSPENDED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INVALID_REF} constant. */
        INVALID_REF,
        /** The {@code INVALID_CHART_PATH} constant. */
        INVALID_CHART_PATH,
        /** The {@code CLONE_FAILED} constant. */
        CLONE_FAILED,
        /** The {@code CLONE_AUTH_FAILED} constant. */
        CLONE_AUTH_FAILED,
        /** The {@code REPOSITORY_TOO_LARGE} constant. */
        REPOSITORY_TOO_LARGE,
        /** The {@code CHART_NOT_FOUND} constant. */
        CHART_NOT_FOUND,
        /** The {@code CHART_DEPENDENCIES_MISSING} constant. */
        CHART_DEPENDENCIES_MISSING,
        /** The {@code RENDER_FAILED} constant. */
        RENDER_FAILED,
        /** The {@code MODEL_UNRESOLVED} constant. */
        MODEL_UNRESOLVED,
        /** The {@code MODEL_REFUSED} constant. */
        MODEL_REFUSED,
        /** The {@code INFERENCE_KEY_UNREADABLE} constant. */
        INFERENCE_KEY_UNREADABLE,
        /** The {@code KEY_MINT_FAILED} constant. */
        KEY_MINT_FAILED,
        /** The {@code POLICY_APPLY_FAILED} constant. */
        POLICY_APPLY_FAILED,
        /** The {@code ENGINE_FAILED} constant. */
        ENGINE_FAILED,
        /** The {@code TOKEN_BUDGET_EXHAUSTED} constant. */
        TOKEN_BUDGET_EXHAUSTED,
        /** The {@code DEADLINE_EXCEEDED} constant. */
        DEADLINE_EXCEEDED,
        /** The {@code BUNDLE_MISSING} constant. */
        BUNDLE_MISSING,
        /** The {@code BUNDLE_INVALID} constant. */
        BUNDLE_INVALID,
        /** The {@code VALIDATION_FAILED} constant. */
        VALIDATION_FAILED,
        /** The {@code CONSENT_WITHDRAWN} constant. */
        CONSENT_WITHDRAWN,
        /** The {@code SWEPT} constant. */
        SWEPT,
        /** The {@code ORGANIZATION_SUSPENDED} constant. */
        ORGANIZATION_SUSPENDED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
