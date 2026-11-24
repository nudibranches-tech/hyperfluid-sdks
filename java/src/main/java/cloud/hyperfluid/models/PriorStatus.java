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
public final class PriorStatus implements ToQueryParam {
    /** The value {@code "new"}. */
    public static final PriorStatus NEW = new PriorStatus("new", Value.NEW);

    /** The value {@code "prior_confirmed_same_source"}. */
    public static final PriorStatus PRIOR_CONFIRMED_SAME_SOURCE =
            new PriorStatus("prior_confirmed_same_source", Value.PRIOR_CONFIRMED_SAME_SOURCE);

    /** The value {@code "prior_confirmed_changed_source"}. */
    public static final PriorStatus PRIOR_CONFIRMED_CHANGED_SOURCE =
            new PriorStatus("prior_confirmed_changed_source", Value.PRIOR_CONFIRMED_CHANGED_SOURCE);

    /** The value {@code "prior_needs_validation"}. */
    public static final PriorStatus PRIOR_NEEDS_VALIDATION =
            new PriorStatus("prior_needs_validation", Value.PRIOR_NEEDS_VALIDATION);

    /** The value {@code "prior_deferred"}. */
    public static final PriorStatus PRIOR_DEFERRED =
            new PriorStatus("prior_deferred", Value.PRIOR_DEFERRED);

    /** The value {@code "prior_blocked"}. */
    public static final PriorStatus PRIOR_BLOCKED =
            new PriorStatus("prior_blocked", Value.PRIOR_BLOCKED);

    /** The value {@code "prior_out_of_scope"}. */
    public static final PriorStatus PRIOR_OUT_OF_SCOPE =
            new PriorStatus("prior_out_of_scope", Value.PRIOR_OUT_OF_SCOPE);

    /** The value {@code "prior_covered_same_source"}. */
    public static final PriorStatus PRIOR_COVERED_SAME_SOURCE =
            new PriorStatus("prior_covered_same_source", Value.PRIOR_COVERED_SAME_SOURCE);

    /** The value {@code "prior_covered_changed_source"}. */
    public static final PriorStatus PRIOR_COVERED_CHANGED_SOURCE =
            new PriorStatus("prior_covered_changed_source", Value.PRIOR_COVERED_CHANGED_SOURCE);

    /** The value {@code "prior_rejected_claim_changed"}. */
    public static final PriorStatus PRIOR_REJECTED_CLAIM_CHANGED =
            new PriorStatus("prior_rejected_claim_changed", Value.PRIOR_REJECTED_CLAIM_CHANGED);

    /** The value {@code "none"}. */
    public static final PriorStatus NONE = new PriorStatus("none", Value.NONE);

    private static final Map<String, PriorStatus> constants =
            Map.ofEntries(
                    Map.entry("new", NEW),
                    Map.entry("prior_confirmed_same_source", PRIOR_CONFIRMED_SAME_SOURCE),
                    Map.entry("prior_confirmed_changed_source", PRIOR_CONFIRMED_CHANGED_SOURCE),
                    Map.entry("prior_needs_validation", PRIOR_NEEDS_VALIDATION),
                    Map.entry("prior_deferred", PRIOR_DEFERRED),
                    Map.entry("prior_blocked", PRIOR_BLOCKED),
                    Map.entry("prior_out_of_scope", PRIOR_OUT_OF_SCOPE),
                    Map.entry("prior_covered_same_source", PRIOR_COVERED_SAME_SOURCE),
                    Map.entry("prior_covered_changed_source", PRIOR_COVERED_CHANGED_SOURCE),
                    Map.entry("prior_rejected_claim_changed", PRIOR_REJECTED_CLAIM_CHANGED),
                    Map.entry("none", NONE));

    private final String value;
    private final Value variant;

    private PriorStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PriorStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PriorStatus of(String value) {
        PriorStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PriorStatus(value, Value._UNKNOWN);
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
                    "unknown PriorStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PriorStatus && Objects.equals(value, ((PriorStatus) o).value);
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
        /** The {@code NEW} constant. */
        NEW,
        /** The {@code PRIOR_CONFIRMED_SAME_SOURCE} constant. */
        PRIOR_CONFIRMED_SAME_SOURCE,
        /** The {@code PRIOR_CONFIRMED_CHANGED_SOURCE} constant. */
        PRIOR_CONFIRMED_CHANGED_SOURCE,
        /** The {@code PRIOR_NEEDS_VALIDATION} constant. */
        PRIOR_NEEDS_VALIDATION,
        /** The {@code PRIOR_DEFERRED} constant. */
        PRIOR_DEFERRED,
        /** The {@code PRIOR_BLOCKED} constant. */
        PRIOR_BLOCKED,
        /** The {@code PRIOR_OUT_OF_SCOPE} constant. */
        PRIOR_OUT_OF_SCOPE,
        /** The {@code PRIOR_COVERED_SAME_SOURCE} constant. */
        PRIOR_COVERED_SAME_SOURCE,
        /** The {@code PRIOR_COVERED_CHANGED_SOURCE} constant. */
        PRIOR_COVERED_CHANGED_SOURCE,
        /** The {@code PRIOR_REJECTED_CLAIM_CHANGED} constant. */
        PRIOR_REJECTED_CLAIM_CHANGED,
        /** The {@code NONE} constant. */
        NONE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NEW} constant. */
        NEW,
        /** The {@code PRIOR_CONFIRMED_SAME_SOURCE} constant. */
        PRIOR_CONFIRMED_SAME_SOURCE,
        /** The {@code PRIOR_CONFIRMED_CHANGED_SOURCE} constant. */
        PRIOR_CONFIRMED_CHANGED_SOURCE,
        /** The {@code PRIOR_NEEDS_VALIDATION} constant. */
        PRIOR_NEEDS_VALIDATION,
        /** The {@code PRIOR_DEFERRED} constant. */
        PRIOR_DEFERRED,
        /** The {@code PRIOR_BLOCKED} constant. */
        PRIOR_BLOCKED,
        /** The {@code PRIOR_OUT_OF_SCOPE} constant. */
        PRIOR_OUT_OF_SCOPE,
        /** The {@code PRIOR_COVERED_SAME_SOURCE} constant. */
        PRIOR_COVERED_SAME_SOURCE,
        /** The {@code PRIOR_COVERED_CHANGED_SOURCE} constant. */
        PRIOR_COVERED_CHANGED_SOURCE,
        /** The {@code PRIOR_REJECTED_CLAIM_CHANGED} constant. */
        PRIOR_REJECTED_CLAIM_CHANGED,
        /** The {@code NONE} constant. */
        NONE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
