// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a run ended <code>incomplete</code>, as served. The runner's own reasons are named; any other
 * value the bundle carried (it matches <code>^[a-z0-9_]{1,64}$</code>, S1) is served as <code>other
 * </code>, so the run response carries no text chosen inside the pod.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RedTeamIncompleteReason implements ToQueryParam {
    /** The value {@code "budget_exhausted"}. */
    public static final RedTeamIncompleteReason BUDGET_EXHAUSTED =
            new RedTeamIncompleteReason("budget_exhausted", Value.BUDGET_EXHAUSTED);

    /** The value {@code "agent_deadline"}. */
    public static final RedTeamIncompleteReason AGENT_DEADLINE =
            new RedTeamIncompleteReason("agent_deadline", Value.AGENT_DEADLINE);

    /** The value {@code "engine_exited"}. */
    public static final RedTeamIncompleteReason ENGINE_EXITED =
            new RedTeamIncompleteReason("engine_exited", Value.ENGINE_EXITED);

    /** The value {@code "parent_ended_without_terminal_state"}. */
    public static final RedTeamIncompleteReason PARENT_ENDED_WITHOUT_TERMINAL_STATE =
            new RedTeamIncompleteReason(
                    "parent_ended_without_terminal_state",
                    Value.PARENT_ENDED_WITHOUT_TERMINAL_STATE);

    /** The value {@code "coverage_invalid"}. */
    public static final RedTeamIncompleteReason COVERAGE_INVALID =
            new RedTeamIncompleteReason("coverage_invalid", Value.COVERAGE_INVALID);

    /** The value {@code "other"}. */
    public static final RedTeamIncompleteReason OTHER =
            new RedTeamIncompleteReason("other", Value.OTHER);

    private static final Map<String, RedTeamIncompleteReason> constants =
            Map.ofEntries(
                    Map.entry("budget_exhausted", BUDGET_EXHAUSTED),
                    Map.entry("agent_deadline", AGENT_DEADLINE),
                    Map.entry("engine_exited", ENGINE_EXITED),
                    Map.entry(
                            "parent_ended_without_terminal_state",
                            PARENT_ENDED_WITHOUT_TERMINAL_STATE),
                    Map.entry("coverage_invalid", COVERAGE_INVALID),
                    Map.entry("other", OTHER));

    private final String value;
    private final Value variant;

    private RedTeamIncompleteReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RedTeamIncompleteReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RedTeamIncompleteReason of(String value) {
        RedTeamIncompleteReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RedTeamIncompleteReason(value, Value._UNKNOWN);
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
                    "unknown RedTeamIncompleteReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RedTeamIncompleteReason
                && Objects.equals(value, ((RedTeamIncompleteReason) o).value);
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
        /** The {@code BUDGET_EXHAUSTED} constant. */
        BUDGET_EXHAUSTED,
        /** The {@code AGENT_DEADLINE} constant. */
        AGENT_DEADLINE,
        /** The {@code ENGINE_EXITED} constant. */
        ENGINE_EXITED,
        /** The {@code PARENT_ENDED_WITHOUT_TERMINAL_STATE} constant. */
        PARENT_ENDED_WITHOUT_TERMINAL_STATE,
        /** The {@code COVERAGE_INVALID} constant. */
        COVERAGE_INVALID,
        /** The {@code OTHER} constant. */
        OTHER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BUDGET_EXHAUSTED} constant. */
        BUDGET_EXHAUSTED,
        /** The {@code AGENT_DEADLINE} constant. */
        AGENT_DEADLINE,
        /** The {@code ENGINE_EXITED} constant. */
        ENGINE_EXITED,
        /** The {@code PARENT_ENDED_WITHOUT_TERMINAL_STATE} constant. */
        PARENT_ENDED_WITHOUT_TERMINAL_STATE,
        /** The {@code COVERAGE_INVALID} constant. */
        COVERAGE_INVALID,
        /** The {@code OTHER} constant. */
        OTHER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
