// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Role of a normalized chat message. Opencode emits <code>user</code> / <code>assistant</code>;
 * anything else (system, tool) is collapsed to <code>assistant</code> for the MVP rendering, which
 * only distinguishes the two bubbles.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class MessageRole implements ToQueryParam {
    /** The value {@code "user"}. */
    public static final MessageRole USER = new MessageRole("user", Value.USER);

    /** The value {@code "assistant"}. */
    public static final MessageRole ASSISTANT = new MessageRole("assistant", Value.ASSISTANT);

    private static final Map<String, MessageRole> constants =
            Map.ofEntries(Map.entry("user", USER), Map.entry("assistant", ASSISTANT));

    private final String value;
    private final Value variant;

    private MessageRole(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown MessageRole holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static MessageRole of(String value) {
        MessageRole constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new MessageRole(value, Value._UNKNOWN);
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
                    "unknown MessageRole: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof MessageRole && Objects.equals(value, ((MessageRole) o).value);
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
        /** The {@code ASSISTANT} constant. */
        ASSISTANT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code USER} constant. */
        USER,
        /** The {@code ASSISTANT} constant. */
        ASSISTANT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
