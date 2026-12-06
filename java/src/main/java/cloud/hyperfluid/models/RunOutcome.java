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
public final class RunOutcome implements ToQueryParam {
    /** The value {@code "found"}. */
    public static final RunOutcome FOUND = new RunOutcome("found", Value.FOUND);

    /** The value {@code "inconclusive"}. */
    public static final RunOutcome INCONCLUSIVE =
            new RunOutcome("inconclusive", Value.INCONCLUSIVE);

    /** The value {@code "stopped"}. */
    public static final RunOutcome STOPPED = new RunOutcome("stopped", Value.STOPPED);

    /** The value {@code "out_of_credits"}. */
    public static final RunOutcome OUT_OF_CREDITS =
            new RunOutcome("out_of_credits", Value.OUT_OF_CREDITS);

    /** The value {@code "spend_ceiling"}. */
    public static final RunOutcome SPEND_CEILING =
            new RunOutcome("spend_ceiling", Value.SPEND_CEILING);

    /** The value {@code "model_not_allowed"}. */
    public static final RunOutcome MODEL_NOT_ALLOWED =
            new RunOutcome("model_not_allowed", Value.MODEL_NOT_ALLOWED);

    /** The value {@code "policy_disabled"}. */
    public static final RunOutcome POLICY_DISABLED =
            new RunOutcome("policy_disabled", Value.POLICY_DISABLED);

    /** The value {@code "permission_revoked"}. */
    public static final RunOutcome PERMISSION_REVOKED =
            new RunOutcome("permission_revoked", Value.PERMISSION_REVOKED);

    /** The value {@code "interrupted"}. */
    public static final RunOutcome INTERRUPTED = new RunOutcome("interrupted", Value.INTERRUPTED);

    /** The value {@code "failed"}. */
    public static final RunOutcome FAILED = new RunOutcome("failed", Value.FAILED);

    private static final Map<String, RunOutcome> constants =
            Map.ofEntries(
                    Map.entry("found", FOUND),
                    Map.entry("inconclusive", INCONCLUSIVE),
                    Map.entry("stopped", STOPPED),
                    Map.entry("out_of_credits", OUT_OF_CREDITS),
                    Map.entry("spend_ceiling", SPEND_CEILING),
                    Map.entry("model_not_allowed", MODEL_NOT_ALLOWED),
                    Map.entry("policy_disabled", POLICY_DISABLED),
                    Map.entry("permission_revoked", PERMISSION_REVOKED),
                    Map.entry("interrupted", INTERRUPTED),
                    Map.entry("failed", FAILED));

    private final String value;
    private final Value variant;

    private RunOutcome(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RunOutcome holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RunOutcome of(String value) {
        RunOutcome constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RunOutcome(value, Value._UNKNOWN);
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
                    "unknown RunOutcome: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RunOutcome && Objects.equals(value, ((RunOutcome) o).value);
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
        /** The {@code FOUND} constant. */
        FOUND,
        /** The {@code INCONCLUSIVE} constant. */
        INCONCLUSIVE,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code OUT_OF_CREDITS} constant. */
        OUT_OF_CREDITS,
        /** The {@code SPEND_CEILING} constant. */
        SPEND_CEILING,
        /** The {@code MODEL_NOT_ALLOWED} constant. */
        MODEL_NOT_ALLOWED,
        /** The {@code POLICY_DISABLED} constant. */
        POLICY_DISABLED,
        /** The {@code PERMISSION_REVOKED} constant. */
        PERMISSION_REVOKED,
        /** The {@code INTERRUPTED} constant. */
        INTERRUPTED,
        /** The {@code FAILED} constant. */
        FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FOUND} constant. */
        FOUND,
        /** The {@code INCONCLUSIVE} constant. */
        INCONCLUSIVE,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code OUT_OF_CREDITS} constant. */
        OUT_OF_CREDITS,
        /** The {@code SPEND_CEILING} constant. */
        SPEND_CEILING,
        /** The {@code MODEL_NOT_ALLOWED} constant. */
        MODEL_NOT_ALLOWED,
        /** The {@code POLICY_DISABLED} constant. */
        POLICY_DISABLED,
        /** The {@code PERMISSION_REVOKED} constant. */
        PERMISSION_REVOKED,
        /** The {@code INTERRUPTED} constant. */
        INTERRUPTED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
