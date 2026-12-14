// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a run is, in the words the Change shows: Preparing workspace, Starting assistant, Writing
 * code, then pushing what it wrote.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RunStage implements ToQueryParam {
    /** The value {@code "preparing_workspace"}. */
    public static final RunStage PREPARING_WORKSPACE =
            new RunStage("preparing_workspace", Value.PREPARING_WORKSPACE);

    /** The value {@code "starting_assistant"}. */
    public static final RunStage STARTING_ASSISTANT =
            new RunStage("starting_assistant", Value.STARTING_ASSISTANT);

    /** The value {@code "writing_code"}. */
    public static final RunStage WRITING_CODE = new RunStage("writing_code", Value.WRITING_CODE);

    /** The value {@code "pushing"}. */
    public static final RunStage PUSHING = new RunStage("pushing", Value.PUSHING);

    private static final Map<String, RunStage> constants =
            Map.ofEntries(
                    Map.entry("preparing_workspace", PREPARING_WORKSPACE),
                    Map.entry("starting_assistant", STARTING_ASSISTANT),
                    Map.entry("writing_code", WRITING_CODE),
                    Map.entry("pushing", PUSHING));

    private final String value;
    private final Value variant;

    private RunStage(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RunStage holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RunStage of(String value) {
        RunStage constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RunStage(value, Value._UNKNOWN);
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
                    "unknown RunStage: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RunStage && Objects.equals(value, ((RunStage) o).value);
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
        /** The {@code PREPARING_WORKSPACE} constant. */
        PREPARING_WORKSPACE,
        /** The {@code STARTING_ASSISTANT} constant. */
        STARTING_ASSISTANT,
        /** The {@code WRITING_CODE} constant. */
        WRITING_CODE,
        /** The {@code PUSHING} constant. */
        PUSHING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PREPARING_WORKSPACE} constant. */
        PREPARING_WORKSPACE,
        /** The {@code STARTING_ASSISTANT} constant. */
        STARTING_ASSISTANT,
        /** The {@code WRITING_CODE} constant. */
        WRITING_CODE,
        /** The {@code PUSHING} constant. */
        PUSHING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
