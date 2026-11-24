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
public final class CoverageStatus implements ToQueryParam {
    /** The value {@code "planned"}. */
    public static final CoverageStatus PLANNED = new CoverageStatus("planned", Value.PLANNED);

    /** The value {@code "not_applicable"}. */
    public static final CoverageStatus NOT_APPLICABLE =
            new CoverageStatus("not_applicable", Value.NOT_APPLICABLE);

    /** The value {@code "out_of_scope"}. */
    public static final CoverageStatus OUT_OF_SCOPE =
            new CoverageStatus("out_of_scope", Value.OUT_OF_SCOPE);

    /** The value {@code "in_progress"}. */
    public static final CoverageStatus IN_PROGRESS =
            new CoverageStatus("in_progress", Value.IN_PROGRESS);

    /** The value {@code "covered"}. */
    public static final CoverageStatus COVERED = new CoverageStatus("covered", Value.COVERED);

    /** The value {@code "candidate"}. */
    public static final CoverageStatus CANDIDATE = new CoverageStatus("candidate", Value.CANDIDATE);

    /** The value {@code "blocked"}. */
    public static final CoverageStatus BLOCKED = new CoverageStatus("blocked", Value.BLOCKED);

    /** The value {@code "deferred"}. */
    public static final CoverageStatus DEFERRED = new CoverageStatus("deferred", Value.DEFERRED);

    private static final Map<String, CoverageStatus> constants =
            Map.ofEntries(
                    Map.entry("planned", PLANNED),
                    Map.entry("not_applicable", NOT_APPLICABLE),
                    Map.entry("out_of_scope", OUT_OF_SCOPE),
                    Map.entry("in_progress", IN_PROGRESS),
                    Map.entry("covered", COVERED),
                    Map.entry("candidate", CANDIDATE),
                    Map.entry("blocked", BLOCKED),
                    Map.entry("deferred", DEFERRED));

    private final String value;
    private final Value variant;

    private CoverageStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CoverageStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CoverageStatus of(String value) {
        CoverageStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CoverageStatus(value, Value._UNKNOWN);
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
                    "unknown CoverageStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CoverageStatus && Objects.equals(value, ((CoverageStatus) o).value);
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
        /** The {@code PLANNED} constant. */
        PLANNED,
        /** The {@code NOT_APPLICABLE} constant. */
        NOT_APPLICABLE,
        /** The {@code OUT_OF_SCOPE} constant. */
        OUT_OF_SCOPE,
        /** The {@code IN_PROGRESS} constant. */
        IN_PROGRESS,
        /** The {@code COVERED} constant. */
        COVERED,
        /** The {@code CANDIDATE} constant. */
        CANDIDATE,
        /** The {@code BLOCKED} constant. */
        BLOCKED,
        /** The {@code DEFERRED} constant. */
        DEFERRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PLANNED} constant. */
        PLANNED,
        /** The {@code NOT_APPLICABLE} constant. */
        NOT_APPLICABLE,
        /** The {@code OUT_OF_SCOPE} constant. */
        OUT_OF_SCOPE,
        /** The {@code IN_PROGRESS} constant. */
        IN_PROGRESS,
        /** The {@code COVERED} constant. */
        COVERED,
        /** The {@code CANDIDATE} constant. */
        CANDIDATE,
        /** The {@code BLOCKED} constant. */
        BLOCKED,
        /** The {@code DEFERRED} constant. */
        DEFERRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
