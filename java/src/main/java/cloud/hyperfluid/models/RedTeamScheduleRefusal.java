// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a fire did not start a run: a closed code, stored as is and served.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RedTeamScheduleRefusal implements ToQueryParam {
    /** The value {@code "owner_lost_permission"}. */
    public static final RedTeamScheduleRefusal OWNER_LOST_PERMISSION =
            new RedTeamScheduleRefusal("owner_lost_permission", Value.OWNER_LOST_PERMISSION);

    /** The value {@code "feature_disabled"}. */
    public static final RedTeamScheduleRefusal FEATURE_DISABLED =
            new RedTeamScheduleRefusal("feature_disabled", Value.FEATURE_DISABLED);

    /** The value {@code "rule_refused"}. */
    public static final RedTeamScheduleRefusal RULE_REFUSED =
            new RedTeamScheduleRefusal("rule_refused", Value.RULE_REFUSED);

    /** The value {@code "quota_exceeded"}. */
    public static final RedTeamScheduleRefusal QUOTA_EXCEEDED =
            new RedTeamScheduleRefusal("quota_exceeded", Value.QUOTA_EXCEEDED);

    /** The value {@code "concurrency_limit"}. */
    public static final RedTeamScheduleRefusal CONCURRENCY_LIMIT =
            new RedTeamScheduleRefusal("concurrency_limit", Value.CONCURRENCY_LIMIT);

    /** The value {@code "run_in_flight"}. */
    public static final RedTeamScheduleRefusal RUN_IN_FLIGHT =
            new RedTeamScheduleRefusal("run_in_flight", Value.RUN_IN_FLIGHT);

    /** The value {@code "invalid_request"}. */
    public static final RedTeamScheduleRefusal INVALID_REQUEST =
            new RedTeamScheduleRefusal("invalid_request", Value.INVALID_REQUEST);

    /** The value {@code "repository_missing"}. */
    public static final RedTeamScheduleRefusal REPOSITORY_MISSING =
            new RedTeamScheduleRefusal("repository_missing", Value.REPOSITORY_MISSING);

    /** The value {@code "internal_error"}. */
    public static final RedTeamScheduleRefusal INTERNAL_ERROR =
            new RedTeamScheduleRefusal("internal_error", Value.INTERNAL_ERROR);

    /** The value {@code "organization_suspended"}. */
    public static final RedTeamScheduleRefusal ORGANIZATION_SUSPENDED =
            new RedTeamScheduleRefusal("organization_suspended", Value.ORGANIZATION_SUSPENDED);

    private static final Map<String, RedTeamScheduleRefusal> constants =
            Map.ofEntries(
                    Map.entry("owner_lost_permission", OWNER_LOST_PERMISSION),
                    Map.entry("feature_disabled", FEATURE_DISABLED),
                    Map.entry("rule_refused", RULE_REFUSED),
                    Map.entry("quota_exceeded", QUOTA_EXCEEDED),
                    Map.entry("concurrency_limit", CONCURRENCY_LIMIT),
                    Map.entry("run_in_flight", RUN_IN_FLIGHT),
                    Map.entry("invalid_request", INVALID_REQUEST),
                    Map.entry("repository_missing", REPOSITORY_MISSING),
                    Map.entry("internal_error", INTERNAL_ERROR),
                    Map.entry("organization_suspended", ORGANIZATION_SUSPENDED));

    private final String value;
    private final Value variant;

    private RedTeamScheduleRefusal(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RedTeamScheduleRefusal holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RedTeamScheduleRefusal of(String value) {
        RedTeamScheduleRefusal constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RedTeamScheduleRefusal(value, Value._UNKNOWN);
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
                    "unknown RedTeamScheduleRefusal: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RedTeamScheduleRefusal
                && Objects.equals(value, ((RedTeamScheduleRefusal) o).value);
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
        /** The {@code OWNER_LOST_PERMISSION} constant. */
        OWNER_LOST_PERMISSION,
        /** The {@code FEATURE_DISABLED} constant. */
        FEATURE_DISABLED,
        /** The {@code RULE_REFUSED} constant. */
        RULE_REFUSED,
        /** The {@code QUOTA_EXCEEDED} constant. */
        QUOTA_EXCEEDED,
        /** The {@code CONCURRENCY_LIMIT} constant. */
        CONCURRENCY_LIMIT,
        /** The {@code RUN_IN_FLIGHT} constant. */
        RUN_IN_FLIGHT,
        /** The {@code INVALID_REQUEST} constant. */
        INVALID_REQUEST,
        /** The {@code REPOSITORY_MISSING} constant. */
        REPOSITORY_MISSING,
        /** The {@code INTERNAL_ERROR} constant. */
        INTERNAL_ERROR,
        /** The {@code ORGANIZATION_SUSPENDED} constant. */
        ORGANIZATION_SUSPENDED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OWNER_LOST_PERMISSION} constant. */
        OWNER_LOST_PERMISSION,
        /** The {@code FEATURE_DISABLED} constant. */
        FEATURE_DISABLED,
        /** The {@code RULE_REFUSED} constant. */
        RULE_REFUSED,
        /** The {@code QUOTA_EXCEEDED} constant. */
        QUOTA_EXCEEDED,
        /** The {@code CONCURRENCY_LIMIT} constant. */
        CONCURRENCY_LIMIT,
        /** The {@code RUN_IN_FLIGHT} constant. */
        RUN_IN_FLIGHT,
        /** The {@code INVALID_REQUEST} constant. */
        INVALID_REQUEST,
        /** The {@code REPOSITORY_MISSING} constant. */
        REPOSITORY_MISSING,
        /** The {@code INTERNAL_ERROR} constant. */
        INTERNAL_ERROR,
        /** The {@code ORGANIZATION_SUSPENDED} constant. */
        ORGANIZATION_SUSPENDED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
