// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What happened to the run.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LogInvestigationAction implements ToQueryParam {
    /** The value {@code "created"}. */
    public static final LogInvestigationAction CREATED =
            new LogInvestigationAction("created", Value.CREATED);

    /** The value {@code "stopped"}. */
    public static final LogInvestigationAction STOPPED =
            new LogInvestigationAction("stopped", Value.STOPPED);

    /** The value {@code "finished"}. */
    public static final LogInvestigationAction FINISHED =
            new LogInvestigationAction("finished", Value.FINISHED);

    /** The value {@code "deleted"}. */
    public static final LogInvestigationAction DELETED =
            new LogInvestigationAction("deleted", Value.DELETED);

    /** The value {@code "purged"}. */
    public static final LogInvestigationAction PURGED =
            new LogInvestigationAction("purged", Value.PURGED);

    /** The value {@code "model_call"}. */
    public static final LogInvestigationAction MODEL_CALL =
            new LogInvestigationAction("model_call", Value.MODEL_CALL);

    private static final Map<String, LogInvestigationAction> constants =
            Map.ofEntries(
                    Map.entry("created", CREATED),
                    Map.entry("stopped", STOPPED),
                    Map.entry("finished", FINISHED),
                    Map.entry("deleted", DELETED),
                    Map.entry("purged", PURGED),
                    Map.entry("model_call", MODEL_CALL));

    private final String value;
    private final Value variant;

    private LogInvestigationAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LogInvestigationAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LogInvestigationAction of(String value) {
        LogInvestigationAction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LogInvestigationAction(value, Value._UNKNOWN);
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
                    "unknown LogInvestigationAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LogInvestigationAction
                && Objects.equals(value, ((LogInvestigationAction) o).value);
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
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code FINISHED} constant. */
        FINISHED,
        /** The {@code DELETED} constant. */
        DELETED,
        /** The {@code PURGED} constant. */
        PURGED,
        /** The {@code MODEL_CALL} constant. */
        MODEL_CALL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code FINISHED} constant. */
        FINISHED,
        /** The {@code DELETED} constant. */
        DELETED,
        /** The {@code PURGED} constant. */
        PURGED,
        /** The {@code MODEL_CALL} constant. */
        MODEL_CALL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
