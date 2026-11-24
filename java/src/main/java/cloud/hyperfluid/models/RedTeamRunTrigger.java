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
public final class RedTeamRunTrigger implements ToQueryParam {
    /** The value {@code "manual"}. */
    public static final RedTeamRunTrigger MANUAL = new RedTeamRunTrigger("manual", Value.MANUAL);

    /** The value {@code "schedule"}. */
    public static final RedTeamRunTrigger SCHEDULE =
            new RedTeamRunTrigger("schedule", Value.SCHEDULE);

    /** The value {@code "retest"}. */
    public static final RedTeamRunTrigger RETEST = new RedTeamRunTrigger("retest", Value.RETEST);

    /** The value {@code "api"}. */
    public static final RedTeamRunTrigger API = new RedTeamRunTrigger("api", Value.API);

    private static final Map<String, RedTeamRunTrigger> constants =
            Map.ofEntries(
                    Map.entry("manual", MANUAL),
                    Map.entry("schedule", SCHEDULE),
                    Map.entry("retest", RETEST),
                    Map.entry("api", API));

    private final String value;
    private final Value variant;

    private RedTeamRunTrigger(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RedTeamRunTrigger holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RedTeamRunTrigger of(String value) {
        RedTeamRunTrigger constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RedTeamRunTrigger(value, Value._UNKNOWN);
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
                    "unknown RedTeamRunTrigger: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RedTeamRunTrigger
                && Objects.equals(value, ((RedTeamRunTrigger) o).value);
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
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** The {@code SCHEDULE} constant. */
        SCHEDULE,
        /** The {@code RETEST} constant. */
        RETEST,
        /** The {@code API} constant. */
        API
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** The {@code SCHEDULE} constant. */
        SCHEDULE,
        /** The {@code RETEST} constant. */
        RETEST,
        /** The {@code API} constant. */
        API,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
