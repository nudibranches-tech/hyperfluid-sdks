// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The next step of a Change, in the order they are tried.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class NextStep implements ToQueryParam {
    /** The value {@code "describe"}. */
    public static final NextStep DESCRIBE = new NextStep("describe", Value.DESCRIBE);

    /** The value {@code "fix_spec"}. */
    public static final NextStep FIX_SPEC = new NextStep("fix_spec", Value.FIX_SPEC);

    /** The value {@code "resolve_conflict"}. */
    public static final NextStep RESOLVE_CONFLICT =
            new NextStep("resolve_conflict", Value.RESOLVE_CONFLICT);

    /** The value {@code "plan"}. */
    public static final NextStep PLAN = new NextStep("plan", Value.PLAN);

    /** The value {@code "update_plan"}. */
    public static final NextStep UPDATE_PLAN = new NextStep("update_plan", Value.UPDATE_PLAN);

    /** The value {@code "build"}. */
    public static final NextStep BUILD = new NextStep("build", Value.BUILD);

    /** The value {@code "wait_run"}. */
    public static final NextStep WAIT_RUN = new NextStep("wait_run", Value.WAIT_RUN);

    /** The value {@code "wait_build"}. */
    public static final NextStep WAIT_BUILD = new NextStep("wait_build", Value.WAIT_BUILD);

    /** The value {@code "fix_build"}. */
    public static final NextStep FIX_BUILD = new NextStep("fix_build", Value.FIX_BUILD);

    /** The value {@code "wait_preview"}. */
    public static final NextStep WAIT_PREVIEW = new NextStep("wait_preview", Value.WAIT_PREVIEW);

    /** The value {@code "fix_preview"}. */
    public static final NextStep FIX_PREVIEW = new NextStep("fix_preview", Value.FIX_PREVIEW);

    /** The value {@code "fix_checks"}. */
    public static final NextStep FIX_CHECKS = new NextStep("fix_checks", Value.FIX_CHECKS);

    /** The value {@code "submit"}. */
    public static final NextStep SUBMIT = new NextStep("submit", Value.SUBMIT);

    /** The value {@code "review"}. */
    public static final NextStep REVIEW = new NextStep("review", Value.REVIEW);

    /** The value {@code "apply"}. */
    public static final NextStep APPLY = new NextStep("apply", Value.APPLY);

    /** The value {@code "wait_apply"}. */
    public static final NextStep WAIT_APPLY = new NextStep("wait_apply", Value.WAIT_APPLY);

    /** The value {@code "release"}. */
    public static final NextStep RELEASE = new NextStep("release", Value.RELEASE);

    /** The value {@code "stage"}. */
    public static final NextStep STAGE = new NextStep("stage", Value.STAGE);

    /** The value {@code "sign_off"}. */
    public static final NextStep SIGN_OFF = new NextStep("sign_off", Value.SIGN_OFF);

    /** The value {@code "promote"}. */
    public static final NextStep PROMOTE = new NextStep("promote", Value.PROMOTE);

    /** The value {@code "done"}. */
    public static final NextStep DONE = new NextStep("done", Value.DONE);

    /** The value {@code "review_proposals"}. */
    public static final NextStep REVIEW_PROPOSALS =
            new NextStep("review_proposals", Value.REVIEW_PROPOSALS);

    /** The value {@code "write_needs"}. */
    public static final NextStep WRITE_NEEDS = new NextStep("write_needs", Value.WRITE_NEEDS);

    private static final Map<String, NextStep> constants =
            Map.ofEntries(
                    Map.entry("describe", DESCRIBE),
                    Map.entry("fix_spec", FIX_SPEC),
                    Map.entry("resolve_conflict", RESOLVE_CONFLICT),
                    Map.entry("plan", PLAN),
                    Map.entry("update_plan", UPDATE_PLAN),
                    Map.entry("build", BUILD),
                    Map.entry("wait_run", WAIT_RUN),
                    Map.entry("wait_build", WAIT_BUILD),
                    Map.entry("fix_build", FIX_BUILD),
                    Map.entry("wait_preview", WAIT_PREVIEW),
                    Map.entry("fix_preview", FIX_PREVIEW),
                    Map.entry("fix_checks", FIX_CHECKS),
                    Map.entry("submit", SUBMIT),
                    Map.entry("review", REVIEW),
                    Map.entry("apply", APPLY),
                    Map.entry("wait_apply", WAIT_APPLY),
                    Map.entry("release", RELEASE),
                    Map.entry("stage", STAGE),
                    Map.entry("sign_off", SIGN_OFF),
                    Map.entry("promote", PROMOTE),
                    Map.entry("done", DONE),
                    Map.entry("review_proposals", REVIEW_PROPOSALS),
                    Map.entry("write_needs", WRITE_NEEDS));

    private final String value;
    private final Value variant;

    private NextStep(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown NextStep holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static NextStep of(String value) {
        NextStep constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new NextStep(value, Value._UNKNOWN);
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
                    "unknown NextStep: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof NextStep && Objects.equals(value, ((NextStep) o).value);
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
        /** The {@code DESCRIBE} constant. */
        DESCRIBE,
        /** The {@code FIX_SPEC} constant. */
        FIX_SPEC,
        /** The {@code RESOLVE_CONFLICT} constant. */
        RESOLVE_CONFLICT,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code UPDATE_PLAN} constant. */
        UPDATE_PLAN,
        /** The {@code BUILD} constant. */
        BUILD,
        /** The {@code WAIT_RUN} constant. */
        WAIT_RUN,
        /** The {@code WAIT_BUILD} constant. */
        WAIT_BUILD,
        /** The {@code FIX_BUILD} constant. */
        FIX_BUILD,
        /** The {@code WAIT_PREVIEW} constant. */
        WAIT_PREVIEW,
        /** The {@code FIX_PREVIEW} constant. */
        FIX_PREVIEW,
        /** The {@code FIX_CHECKS} constant. */
        FIX_CHECKS,
        /** The {@code SUBMIT} constant. */
        SUBMIT,
        /** The {@code REVIEW} constant. */
        REVIEW,
        /** The {@code APPLY} constant. */
        APPLY,
        /** The {@code WAIT_APPLY} constant. */
        WAIT_APPLY,
        /** The {@code RELEASE} constant. */
        RELEASE,
        /** The {@code STAGE} constant. */
        STAGE,
        /** The {@code SIGN_OFF} constant. */
        SIGN_OFF,
        /** The {@code PROMOTE} constant. */
        PROMOTE,
        /** The {@code DONE} constant. */
        DONE,
        /** The {@code REVIEW_PROPOSALS} constant. */
        REVIEW_PROPOSALS,
        /** The {@code WRITE_NEEDS} constant. */
        WRITE_NEEDS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DESCRIBE} constant. */
        DESCRIBE,
        /** The {@code FIX_SPEC} constant. */
        FIX_SPEC,
        /** The {@code RESOLVE_CONFLICT} constant. */
        RESOLVE_CONFLICT,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code UPDATE_PLAN} constant. */
        UPDATE_PLAN,
        /** The {@code BUILD} constant. */
        BUILD,
        /** The {@code WAIT_RUN} constant. */
        WAIT_RUN,
        /** The {@code WAIT_BUILD} constant. */
        WAIT_BUILD,
        /** The {@code FIX_BUILD} constant. */
        FIX_BUILD,
        /** The {@code WAIT_PREVIEW} constant. */
        WAIT_PREVIEW,
        /** The {@code FIX_PREVIEW} constant. */
        FIX_PREVIEW,
        /** The {@code FIX_CHECKS} constant. */
        FIX_CHECKS,
        /** The {@code SUBMIT} constant. */
        SUBMIT,
        /** The {@code REVIEW} constant. */
        REVIEW,
        /** The {@code APPLY} constant. */
        APPLY,
        /** The {@code WAIT_APPLY} constant. */
        WAIT_APPLY,
        /** The {@code RELEASE} constant. */
        RELEASE,
        /** The {@code STAGE} constant. */
        STAGE,
        /** The {@code SIGN_OFF} constant. */
        SIGN_OFF,
        /** The {@code PROMOTE} constant. */
        PROMOTE,
        /** The {@code DONE} constant. */
        DONE,
        /** The {@code REVIEW_PROPOSALS} constant. */
        REVIEW_PROPOSALS,
        /** The {@code WRITE_NEEDS} constant. */
        WRITE_NEEDS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
