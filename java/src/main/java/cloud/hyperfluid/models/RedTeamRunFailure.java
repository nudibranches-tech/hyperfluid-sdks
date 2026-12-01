// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a run failed: the operator's reason, or the console's own.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RedTeamRunFailure implements ToQueryParam {
    /** The value {@code "invalid_ref"}. */
    public static final RedTeamRunFailure INVALID_REF =
            new RedTeamRunFailure("invalid_ref", Value.INVALID_REF);

    /** The value {@code "repository_refused"}. */
    public static final RedTeamRunFailure REPOSITORY_REFUSED =
            new RedTeamRunFailure("repository_refused", Value.REPOSITORY_REFUSED);

    /** The value {@code "credential_refused"}. */
    public static final RedTeamRunFailure CREDENTIAL_REFUSED =
            new RedTeamRunFailure("credential_refused", Value.CREDENTIAL_REFUSED);

    /** The value {@code "clone_failed"}. */
    public static final RedTeamRunFailure CLONE_FAILED =
            new RedTeamRunFailure("clone_failed", Value.CLONE_FAILED);

    /** The value {@code "repository_too_large"}. */
    public static final RedTeamRunFailure REPOSITORY_TOO_LARGE =
            new RedTeamRunFailure("repository_too_large", Value.REPOSITORY_TOO_LARGE);

    /** The value {@code "policy_apply_failed"}. */
    public static final RedTeamRunFailure POLICY_APPLY_FAILED =
            new RedTeamRunFailure("policy_apply_failed", Value.POLICY_APPLY_FAILED);

    /** The value {@code "model_unresolved"}. */
    public static final RedTeamRunFailure MODEL_UNRESOLVED =
            new RedTeamRunFailure("model_unresolved", Value.MODEL_UNRESOLVED);

    /** The value {@code "key_mint_failed"}. */
    public static final RedTeamRunFailure KEY_MINT_FAILED =
            new RedTeamRunFailure("key_mint_failed", Value.KEY_MINT_FAILED);

    /** The value {@code "model_refused"}. */
    public static final RedTeamRunFailure MODEL_REFUSED =
            new RedTeamRunFailure("model_refused", Value.MODEL_REFUSED);

    /** The value {@code "prior_context_undelivered"}. */
    public static final RedTeamRunFailure PRIOR_CONTEXT_UNDELIVERED =
            new RedTeamRunFailure("prior_context_undelivered", Value.PRIOR_CONTEXT_UNDELIVERED);

    /** The value {@code "deadline_exceeded"}. */
    public static final RedTeamRunFailure DEADLINE_EXCEEDED =
            new RedTeamRunFailure("deadline_exceeded", Value.DEADLINE_EXCEEDED);

    /** The value {@code "pod_failed"}. */
    public static final RedTeamRunFailure POD_FAILED =
            new RedTeamRunFailure("pod_failed", Value.POD_FAILED);

    /** The value {@code "runner_missing"}. */
    public static final RedTeamRunFailure RUNNER_MISSING =
            new RedTeamRunFailure("runner_missing", Value.RUNNER_MISSING);

    /** The value {@code "budget_exceeded"}. */
    public static final RedTeamRunFailure BUDGET_EXCEEDED =
            new RedTeamRunFailure("budget_exceeded", Value.BUDGET_EXCEEDED);

    /** The value {@code "bundle_missing"}. */
    public static final RedTeamRunFailure BUNDLE_MISSING =
            new RedTeamRunFailure("bundle_missing", Value.BUNDLE_MISSING);

    /** The value {@code "bundle_too_large"}. */
    public static final RedTeamRunFailure BUNDLE_TOO_LARGE =
            new RedTeamRunFailure("bundle_too_large", Value.BUNDLE_TOO_LARGE);

    /** The value {@code "bundle_rejected"}. */
    public static final RedTeamRunFailure BUNDLE_REJECTED =
            new RedTeamRunFailure("bundle_rejected", Value.BUNDLE_REJECTED);

    /** The value {@code "organization_suspended"}. */
    public static final RedTeamRunFailure ORGANIZATION_SUSPENDED =
            new RedTeamRunFailure("organization_suspended", Value.ORGANIZATION_SUSPENDED);

    /** The value {@code "cr_create_failed"}. */
    public static final RedTeamRunFailure CR_CREATE_FAILED =
            new RedTeamRunFailure("cr_create_failed", Value.CR_CREATE_FAILED);

    /** The value {@code "run_lost"}. */
    public static final RedTeamRunFailure RUN_LOST =
            new RedTeamRunFailure("run_lost", Value.RUN_LOST);

    private static final Map<String, RedTeamRunFailure> constants =
            Map.ofEntries(
                    Map.entry("invalid_ref", INVALID_REF),
                    Map.entry("repository_refused", REPOSITORY_REFUSED),
                    Map.entry("credential_refused", CREDENTIAL_REFUSED),
                    Map.entry("clone_failed", CLONE_FAILED),
                    Map.entry("repository_too_large", REPOSITORY_TOO_LARGE),
                    Map.entry("policy_apply_failed", POLICY_APPLY_FAILED),
                    Map.entry("model_unresolved", MODEL_UNRESOLVED),
                    Map.entry("key_mint_failed", KEY_MINT_FAILED),
                    Map.entry("model_refused", MODEL_REFUSED),
                    Map.entry("prior_context_undelivered", PRIOR_CONTEXT_UNDELIVERED),
                    Map.entry("deadline_exceeded", DEADLINE_EXCEEDED),
                    Map.entry("pod_failed", POD_FAILED),
                    Map.entry("runner_missing", RUNNER_MISSING),
                    Map.entry("budget_exceeded", BUDGET_EXCEEDED),
                    Map.entry("bundle_missing", BUNDLE_MISSING),
                    Map.entry("bundle_too_large", BUNDLE_TOO_LARGE),
                    Map.entry("bundle_rejected", BUNDLE_REJECTED),
                    Map.entry("organization_suspended", ORGANIZATION_SUSPENDED),
                    Map.entry("cr_create_failed", CR_CREATE_FAILED),
                    Map.entry("run_lost", RUN_LOST));

    private final String value;
    private final Value variant;

    private RedTeamRunFailure(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RedTeamRunFailure holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RedTeamRunFailure of(String value) {
        RedTeamRunFailure constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RedTeamRunFailure(value, Value._UNKNOWN);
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
                    "unknown RedTeamRunFailure: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RedTeamRunFailure
                && Objects.equals(value, ((RedTeamRunFailure) o).value);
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
        /** The {@code REPOSITORY_REFUSED} constant. */
        REPOSITORY_REFUSED,
        /** The {@code CREDENTIAL_REFUSED} constant. */
        CREDENTIAL_REFUSED,
        /** The {@code CLONE_FAILED} constant. */
        CLONE_FAILED,
        /** The {@code REPOSITORY_TOO_LARGE} constant. */
        REPOSITORY_TOO_LARGE,
        /** The {@code POLICY_APPLY_FAILED} constant. */
        POLICY_APPLY_FAILED,
        /** The {@code MODEL_UNRESOLVED} constant. */
        MODEL_UNRESOLVED,
        /** The {@code KEY_MINT_FAILED} constant. */
        KEY_MINT_FAILED,
        /** The {@code MODEL_REFUSED} constant. */
        MODEL_REFUSED,
        /** The {@code PRIOR_CONTEXT_UNDELIVERED} constant. */
        PRIOR_CONTEXT_UNDELIVERED,
        /** The {@code DEADLINE_EXCEEDED} constant. */
        DEADLINE_EXCEEDED,
        /** The {@code POD_FAILED} constant. */
        POD_FAILED,
        /** The {@code RUNNER_MISSING} constant. */
        RUNNER_MISSING,
        /** The {@code BUDGET_EXCEEDED} constant. */
        BUDGET_EXCEEDED,
        /** The {@code BUNDLE_MISSING} constant. */
        BUNDLE_MISSING,
        /** The {@code BUNDLE_TOO_LARGE} constant. */
        BUNDLE_TOO_LARGE,
        /** The {@code BUNDLE_REJECTED} constant. */
        BUNDLE_REJECTED,
        /** The {@code ORGANIZATION_SUSPENDED} constant. */
        ORGANIZATION_SUSPENDED,
        /** The {@code CR_CREATE_FAILED} constant. */
        CR_CREATE_FAILED,
        /** The {@code RUN_LOST} constant. */
        RUN_LOST
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INVALID_REF} constant. */
        INVALID_REF,
        /** The {@code REPOSITORY_REFUSED} constant. */
        REPOSITORY_REFUSED,
        /** The {@code CREDENTIAL_REFUSED} constant. */
        CREDENTIAL_REFUSED,
        /** The {@code CLONE_FAILED} constant. */
        CLONE_FAILED,
        /** The {@code REPOSITORY_TOO_LARGE} constant. */
        REPOSITORY_TOO_LARGE,
        /** The {@code POLICY_APPLY_FAILED} constant. */
        POLICY_APPLY_FAILED,
        /** The {@code MODEL_UNRESOLVED} constant. */
        MODEL_UNRESOLVED,
        /** The {@code KEY_MINT_FAILED} constant. */
        KEY_MINT_FAILED,
        /** The {@code MODEL_REFUSED} constant. */
        MODEL_REFUSED,
        /** The {@code PRIOR_CONTEXT_UNDELIVERED} constant. */
        PRIOR_CONTEXT_UNDELIVERED,
        /** The {@code DEADLINE_EXCEEDED} constant. */
        DEADLINE_EXCEEDED,
        /** The {@code POD_FAILED} constant. */
        POD_FAILED,
        /** The {@code RUNNER_MISSING} constant. */
        RUNNER_MISSING,
        /** The {@code BUDGET_EXCEEDED} constant. */
        BUDGET_EXCEEDED,
        /** The {@code BUNDLE_MISSING} constant. */
        BUNDLE_MISSING,
        /** The {@code BUNDLE_TOO_LARGE} constant. */
        BUNDLE_TOO_LARGE,
        /** The {@code BUNDLE_REJECTED} constant. */
        BUNDLE_REJECTED,
        /** The {@code ORGANIZATION_SUSPENDED} constant. */
        ORGANIZATION_SUSPENDED,
        /** The {@code CR_CREATE_FAILED} constant. */
        CR_CREATE_FAILED,
        /** The {@code RUN_LOST} constant. */
        RUN_LOST,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
