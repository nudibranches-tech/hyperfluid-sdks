// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Who wrote a triage event: a member, a run, or the platform's sweep.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RedTeamTriageActorKind implements ToQueryParam {
    /** The value {@code "user"}. */
    public static final RedTeamTriageActorKind USER =
            new RedTeamTriageActorKind("user", Value.USER);

    /** The value {@code "service_account"}. */
    public static final RedTeamTriageActorKind SERVICE_ACCOUNT =
            new RedTeamTriageActorKind("service_account", Value.SERVICE_ACCOUNT);

    /** The value {@code "run"}. */
    public static final RedTeamTriageActorKind RUN = new RedTeamTriageActorKind("run", Value.RUN);

    /** The value {@code "system"}. */
    public static final RedTeamTriageActorKind SYSTEM =
            new RedTeamTriageActorKind("system", Value.SYSTEM);

    private static final Map<String, RedTeamTriageActorKind> constants =
            Map.ofEntries(
                    Map.entry("user", USER),
                    Map.entry("service_account", SERVICE_ACCOUNT),
                    Map.entry("run", RUN),
                    Map.entry("system", SYSTEM));

    private final String value;
    private final Value variant;

    private RedTeamTriageActorKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RedTeamTriageActorKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RedTeamTriageActorKind of(String value) {
        RedTeamTriageActorKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RedTeamTriageActorKind(value, Value._UNKNOWN);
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
                    "unknown RedTeamTriageActorKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RedTeamTriageActorKind
                && Objects.equals(value, ((RedTeamTriageActorKind) o).value);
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
        /** The {@code USER} constant. */
        USER,
        /** The {@code SERVICE_ACCOUNT} constant. */
        SERVICE_ACCOUNT,
        /** The {@code RUN} constant. */
        RUN,
        /** The {@code SYSTEM} constant. */
        SYSTEM
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code USER} constant. */
        USER,
        /** The {@code SERVICE_ACCOUNT} constant. */
        SERVICE_ACCOUNT,
        /** The {@code RUN} constant. */
        RUN,
        /** The {@code SYSTEM} constant. */
        SYSTEM,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
