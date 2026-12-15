// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What the model read the instruction as.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InstructionKind implements ToQueryParam {
    /** The value {@code "code"}. */
    public static final InstructionKind CODE = new InstructionKind("code", Value.CODE);

    /** The value {@code "spec"}. */
    public static final InstructionKind SPEC = new InstructionKind("spec", Value.SPEC);

    /** The value {@code "screen"}. */
    public static final InstructionKind SCREEN = new InstructionKind("screen", Value.SCREEN);

    /** The value {@code "question"}. */
    public static final InstructionKind QUESTION = new InstructionKind("question", Value.QUESTION);

    private static final Map<String, InstructionKind> constants =
            Map.ofEntries(
                    Map.entry("code", CODE),
                    Map.entry("spec", SPEC),
                    Map.entry("screen", SCREEN),
                    Map.entry("question", QUESTION));

    private final String value;
    private final Value variant;

    private InstructionKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InstructionKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InstructionKind of(String value) {
        InstructionKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InstructionKind(value, Value._UNKNOWN);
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
                    "unknown InstructionKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InstructionKind && Objects.equals(value, ((InstructionKind) o).value);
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
        /** The {@code CODE} constant. */
        CODE,
        /** The {@code SPEC} constant. */
        SPEC,
        /** The {@code SCREEN} constant. */
        SCREEN,
        /** The {@code QUESTION} constant. */
        QUESTION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CODE} constant. */
        CODE,
        /** The {@code SPEC} constant. */
        SPEC,
        /** The {@code SCREEN} constant. */
        SCREEN,
        /** The {@code QUESTION} constant. */
        QUESTION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
