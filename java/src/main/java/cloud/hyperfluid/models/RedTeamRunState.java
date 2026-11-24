// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * <code>red_team_runs.status</code>. <code>complete</code> and <code>incomplete</code> are the
 * skill's two terminal states; <code>failed</code> and <code>cancelled</code> are the platform's.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RedTeamRunState implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final RedTeamRunState PENDING = new RedTeamRunState("pending", Value.PENDING);

    /** The value {@code "running"}. */
    public static final RedTeamRunState RUNNING = new RedTeamRunState("running", Value.RUNNING);

    /** The value {@code "cancelling"}. */
    public static final RedTeamRunState CANCELLING =
            new RedTeamRunState("cancelling", Value.CANCELLING);

    /** The value {@code "complete"}. */
    public static final RedTeamRunState COMPLETE = new RedTeamRunState("complete", Value.COMPLETE);

    /** The value {@code "incomplete"}. */
    public static final RedTeamRunState INCOMPLETE =
            new RedTeamRunState("incomplete", Value.INCOMPLETE);

    /** The value {@code "failed"}. */
    public static final RedTeamRunState FAILED = new RedTeamRunState("failed", Value.FAILED);

    /** The value {@code "cancelled"}. */
    public static final RedTeamRunState CANCELLED =
            new RedTeamRunState("cancelled", Value.CANCELLED);

    private static final Map<String, RedTeamRunState> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("running", RUNNING),
                    Map.entry("cancelling", CANCELLING),
                    Map.entry("complete", COMPLETE),
                    Map.entry("incomplete", INCOMPLETE),
                    Map.entry("failed", FAILED),
                    Map.entry("cancelled", CANCELLED));

    private final String value;
    private final Value variant;

    private RedTeamRunState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RedTeamRunState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RedTeamRunState of(String value) {
        RedTeamRunState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RedTeamRunState(value, Value._UNKNOWN);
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
                    "unknown RedTeamRunState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RedTeamRunState && Objects.equals(value, ((RedTeamRunState) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code CANCELLING} constant. */
        CANCELLING,
        /** The {@code COMPLETE} constant. */
        COMPLETE,
        /** The {@code INCOMPLETE} constant. */
        INCOMPLETE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLED} constant. */
        CANCELLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code CANCELLING} constant. */
        CANCELLING,
        /** The {@code COMPLETE} constant. */
        COMPLETE,
        /** The {@code INCOMPLETE} constant. */
        INCOMPLETE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
