// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which workstation surface a recorded agent request came through.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AgentRequestKind implements ToQueryParam {
    /** The value {@code "prompt"}. */
    public static final AgentRequestKind PROMPT = new AgentRequestKind("prompt", Value.PROMPT);

    /** The value {@code "permission_reply"}. */
    public static final AgentRequestKind PERMISSION_REPLY =
            new AgentRequestKind("permission_reply", Value.PERMISSION_REPLY);

    /** The value {@code "question_reply"}. */
    public static final AgentRequestKind QUESTION_REPLY =
            new AgentRequestKind("question_reply", Value.QUESTION_REPLY);

    /** The value {@code "permission_policy_change"}. */
    public static final AgentRequestKind PERMISSION_POLICY_CHANGE =
            new AgentRequestKind("permission_policy_change", Value.PERMISSION_POLICY_CHANGE);

    /** The value {@code "inline_edit_instruction"}. */
    public static final AgentRequestKind INLINE_EDIT_INSTRUCTION =
            new AgentRequestKind("inline_edit_instruction", Value.INLINE_EDIT_INSTRUCTION);

    private static final Map<String, AgentRequestKind> constants =
            Map.ofEntries(
                    Map.entry("prompt", PROMPT),
                    Map.entry("permission_reply", PERMISSION_REPLY),
                    Map.entry("question_reply", QUESTION_REPLY),
                    Map.entry("permission_policy_change", PERMISSION_POLICY_CHANGE),
                    Map.entry("inline_edit_instruction", INLINE_EDIT_INSTRUCTION));

    private final String value;
    private final Value variant;

    private AgentRequestKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AgentRequestKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AgentRequestKind of(String value) {
        AgentRequestKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AgentRequestKind(value, Value._UNKNOWN);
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
                    "unknown AgentRequestKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AgentRequestKind && Objects.equals(value, ((AgentRequestKind) o).value);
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
        /** The {@code PROMPT} constant. */
        PROMPT,
        /** The {@code PERMISSION_REPLY} constant. */
        PERMISSION_REPLY,
        /** The {@code QUESTION_REPLY} constant. */
        QUESTION_REPLY,
        /** The {@code PERMISSION_POLICY_CHANGE} constant. */
        PERMISSION_POLICY_CHANGE,
        /** The {@code INLINE_EDIT_INSTRUCTION} constant. */
        INLINE_EDIT_INSTRUCTION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PROMPT} constant. */
        PROMPT,
        /** The {@code PERMISSION_REPLY} constant. */
        PERMISSION_REPLY,
        /** The {@code QUESTION_REPLY} constant. */
        QUESTION_REPLY,
        /** The {@code PERMISSION_POLICY_CHANGE} constant. */
        PERMISSION_POLICY_CHANGE,
        /** The {@code INLINE_EDIT_INSTRUCTION} constant. */
        INLINE_EDIT_INSTRUCTION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
