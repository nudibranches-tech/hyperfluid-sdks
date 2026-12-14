// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where an instruction stands.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InstructionState implements ToQueryParam {
    /** The value {@code "reading"}. */
    public static final InstructionState READING = new InstructionState("reading", Value.READING);

    /** The value {@code "needs_choice"}. */
    public static final InstructionState NEEDS_CHOICE =
            new InstructionState("needs_choice", Value.NEEDS_CHOICE);

    /** The value {@code "proposed"}. */
    public static final InstructionState PROPOSED =
            new InstructionState("proposed", Value.PROPOSED);

    /** The value {@code "kept"}. */
    public static final InstructionState KEPT = new InstructionState("kept", Value.KEPT);

    /** The value {@code "dropped"}. */
    public static final InstructionState DROPPED = new InstructionState("dropped", Value.DROPPED);

    /** The value {@code "working"}. */
    public static final InstructionState WORKING = new InstructionState("working", Value.WORKING);

    /** The value {@code "done"}. */
    public static final InstructionState DONE = new InstructionState("done", Value.DONE);

    /** The value {@code "failed"}. */
    public static final InstructionState FAILED = new InstructionState("failed", Value.FAILED);

    /** The value {@code "stopped"}. */
    public static final InstructionState STOPPED = new InstructionState("stopped", Value.STOPPED);

    /** The value {@code "answered"}. */
    public static final InstructionState ANSWERED =
            new InstructionState("answered", Value.ANSWERED);

    private static final Map<String, InstructionState> constants =
            Map.ofEntries(
                    Map.entry("reading", READING),
                    Map.entry("needs_choice", NEEDS_CHOICE),
                    Map.entry("proposed", PROPOSED),
                    Map.entry("kept", KEPT),
                    Map.entry("dropped", DROPPED),
                    Map.entry("working", WORKING),
                    Map.entry("done", DONE),
                    Map.entry("failed", FAILED),
                    Map.entry("stopped", STOPPED),
                    Map.entry("answered", ANSWERED));

    private final String value;
    private final Value variant;

    private InstructionState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InstructionState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InstructionState of(String value) {
        InstructionState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InstructionState(value, Value._UNKNOWN);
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
                    "unknown InstructionState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InstructionState && Objects.equals(value, ((InstructionState) o).value);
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
        /** The {@code READING} constant. */
        READING,
        /** The {@code NEEDS_CHOICE} constant. */
        NEEDS_CHOICE,
        /** The {@code PROPOSED} constant. */
        PROPOSED,
        /** The {@code KEPT} constant. */
        KEPT,
        /** The {@code DROPPED} constant. */
        DROPPED,
        /** The {@code WORKING} constant. */
        WORKING,
        /** The {@code DONE} constant. */
        DONE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code ANSWERED} constant. */
        ANSWERED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code READING} constant. */
        READING,
        /** The {@code NEEDS_CHOICE} constant. */
        NEEDS_CHOICE,
        /** The {@code PROPOSED} constant. */
        PROPOSED,
        /** The {@code KEPT} constant. */
        KEPT,
        /** The {@code DROPPED} constant. */
        DROPPED,
        /** The {@code WORKING} constant. */
        WORKING,
        /** The {@code DONE} constant. */
        DONE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code ANSWERED} constant. */
        ANSWERED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
