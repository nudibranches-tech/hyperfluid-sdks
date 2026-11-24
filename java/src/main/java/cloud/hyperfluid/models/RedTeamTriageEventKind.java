// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What wrote a triage event.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RedTeamTriageEventKind implements ToQueryParam {
    /** The value {@code "triage"}. */
    public static final RedTeamTriageEventKind TRIAGE =
            new RedTeamTriageEventKind("triage", Value.TRIAGE);

    /** The value {@code "owner_validation"}. */
    public static final RedTeamTriageEventKind OWNER_VALIDATION =
            new RedTeamTriageEventKind("owner_validation", Value.OWNER_VALIDATION);

    /** The value {@code "expiry"}. */
    public static final RedTeamTriageEventKind EXPIRY =
            new RedTeamTriageEventKind("expiry", Value.EXPIRY);

    /** The value {@code "reopen"}. */
    public static final RedTeamTriageEventKind REOPEN =
            new RedTeamTriageEventKind("reopen", Value.REOPEN);

    /** The value {@code "verdict_change"}. */
    public static final RedTeamTriageEventKind VERDICT_CHANGE =
            new RedTeamTriageEventKind("verdict_change", Value.VERDICT_CHANGE);

    private static final Map<String, RedTeamTriageEventKind> constants =
            Map.ofEntries(
                    Map.entry("triage", TRIAGE),
                    Map.entry("owner_validation", OWNER_VALIDATION),
                    Map.entry("expiry", EXPIRY),
                    Map.entry("reopen", REOPEN),
                    Map.entry("verdict_change", VERDICT_CHANGE));

    private final String value;
    private final Value variant;

    private RedTeamTriageEventKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RedTeamTriageEventKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RedTeamTriageEventKind of(String value) {
        RedTeamTriageEventKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RedTeamTriageEventKind(value, Value._UNKNOWN);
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
                    "unknown RedTeamTriageEventKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RedTeamTriageEventKind
                && Objects.equals(value, ((RedTeamTriageEventKind) o).value);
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
        /** The {@code TRIAGE} constant. */
        TRIAGE,
        /** The {@code OWNER_VALIDATION} constant. */
        OWNER_VALIDATION,
        /** The {@code EXPIRY} constant. */
        EXPIRY,
        /** The {@code REOPEN} constant. */
        REOPEN,
        /** The {@code VERDICT_CHANGE} constant. */
        VERDICT_CHANGE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TRIAGE} constant. */
        TRIAGE,
        /** The {@code OWNER_VALIDATION} constant. */
        OWNER_VALIDATION,
        /** The {@code EXPIRY} constant. */
        EXPIRY,
        /** The {@code REOPEN} constant. */
        REOPEN,
        /** The {@code VERDICT_CHANGE} constant. */
        VERDICT_CHANGE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
