// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where an instruction stands, as its row says.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InstructionRowState implements ToQueryParam {
    /** The value {@code "reading"}. */
    public static final InstructionRowState READING =
            new InstructionRowState("reading", Value.READING);

    /** The value {@code "building"}. */
    public static final InstructionRowState BUILDING =
            new InstructionRowState("building", Value.BUILDING);

    /** The value {@code "proposed"}. */
    public static final InstructionRowState PROPOSED =
            new InstructionRowState("proposed", Value.PROPOSED);

    /** The value {@code "needs_choice"}. */
    public static final InstructionRowState NEEDS_CHOICE =
            new InstructionRowState("needs_choice", Value.NEEDS_CHOICE);

    /** The value {@code "failed"}. */
    public static final InstructionRowState FAILED =
            new InstructionRowState("failed", Value.FAILED);

    /** The value {@code "answered"}. */
    public static final InstructionRowState ANSWERED =
            new InstructionRowState("answered", Value.ANSWERED);

    private static final Map<String, InstructionRowState> constants =
            Map.ofEntries(
                    Map.entry("reading", READING),
                    Map.entry("building", BUILDING),
                    Map.entry("proposed", PROPOSED),
                    Map.entry("needs_choice", NEEDS_CHOICE),
                    Map.entry("failed", FAILED),
                    Map.entry("answered", ANSWERED));

    private final String value;
    private final Value variant;

    private InstructionRowState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InstructionRowState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InstructionRowState of(String value) {
        InstructionRowState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InstructionRowState(value, Value._UNKNOWN);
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
                    "unknown InstructionRowState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InstructionRowState
                && Objects.equals(value, ((InstructionRowState) o).value);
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
        /** The {@code BUILDING} constant. */
        BUILDING,
        /** The {@code PROPOSED} constant. */
        PROPOSED,
        /** The {@code NEEDS_CHOICE} constant. */
        NEEDS_CHOICE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code ANSWERED} constant. */
        ANSWERED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code READING} constant. */
        READING,
        /** The {@code BUILDING} constant. */
        BUILDING,
        /** The {@code PROPOSED} constant. */
        PROPOSED,
        /** The {@code NEEDS_CHOICE} constant. */
        NEEDS_CHOICE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code ANSWERED} constant. */
        ANSWERED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
