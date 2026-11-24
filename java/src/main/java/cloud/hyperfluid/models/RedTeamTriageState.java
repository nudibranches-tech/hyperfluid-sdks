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
public final class RedTeamTriageState implements ToQueryParam {
    /** The value {@code "open"}. */
    public static final RedTeamTriageState OPEN = new RedTeamTriageState("open", Value.OPEN);

    /** The value {@code "accepted_risk"}. */
    public static final RedTeamTriageState ACCEPTED_RISK =
            new RedTeamTriageState("accepted_risk", Value.ACCEPTED_RISK);

    /** The value {@code "fixed"}. */
    public static final RedTeamTriageState FIXED = new RedTeamTriageState("fixed", Value.FIXED);

    /** The value {@code "false_positive"}. */
    public static final RedTeamTriageState FALSE_POSITIVE =
            new RedTeamTriageState("false_positive", Value.FALSE_POSITIVE);

    private static final Map<String, RedTeamTriageState> constants =
            Map.ofEntries(
                    Map.entry("open", OPEN),
                    Map.entry("accepted_risk", ACCEPTED_RISK),
                    Map.entry("fixed", FIXED),
                    Map.entry("false_positive", FALSE_POSITIVE));

    private final String value;
    private final Value variant;

    private RedTeamTriageState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RedTeamTriageState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RedTeamTriageState of(String value) {
        RedTeamTriageState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RedTeamTriageState(value, Value._UNKNOWN);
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
                    "unknown RedTeamTriageState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RedTeamTriageState
                && Objects.equals(value, ((RedTeamTriageState) o).value);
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
        /** The {@code OPEN} constant. */
        OPEN,
        /** The {@code ACCEPTED_RISK} constant. */
        ACCEPTED_RISK,
        /** The {@code FIXED} constant. */
        FIXED,
        /** The {@code FALSE_POSITIVE} constant. */
        FALSE_POSITIVE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OPEN} constant. */
        OPEN,
        /** The {@code ACCEPTED_RISK} constant. */
        ACCEPTED_RISK,
        /** The {@code FIXED} constant. */
        FIXED,
        /** The {@code FALSE_POSITIVE} constant. */
        FALSE_POSITIVE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
