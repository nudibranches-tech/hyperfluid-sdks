// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The AI that took a step for a person (UX revision 9.9 F4). The step stays the person's (D13.6):
 * this names which AI took it, so the activity reads "Builder · for Gaspard · pushed 3 files"
 * rather than the person's own click.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class EventAgent implements ToQueryParam {
    /** The value {@code "builder"}. */
    public static final EventAgent BUILDER = new EventAgent("builder", Value.BUILDER);

    /** The value {@code "assistant"}. */
    public static final EventAgent ASSISTANT = new EventAgent("assistant", Value.ASSISTANT);

    /** The value {@code "planner"}. */
    public static final EventAgent PLANNER = new EventAgent("planner", Value.PLANNER);

    private static final Map<String, EventAgent> constants =
            Map.ofEntries(
                    Map.entry("builder", BUILDER),
                    Map.entry("assistant", ASSISTANT),
                    Map.entry("planner", PLANNER));

    private final String value;
    private final Value variant;

    private EventAgent(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EventAgent holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EventAgent of(String value) {
        EventAgent constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EventAgent(value, Value._UNKNOWN);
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
                    "unknown EventAgent: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EventAgent && Objects.equals(value, ((EventAgent) o).value);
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
        /** The {@code BUILDER} constant. */
        BUILDER,
        /** The {@code ASSISTANT} constant. */
        ASSISTANT,
        /** The {@code PLANNER} constant. */
        PLANNER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BUILDER} constant. */
        BUILDER,
        /** The {@code ASSISTANT} constant. */
        ASSISTANT,
        /** The {@code PLANNER} constant. */
        PLANNER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
