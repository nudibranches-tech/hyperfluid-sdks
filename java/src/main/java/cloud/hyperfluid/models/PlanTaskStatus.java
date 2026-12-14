// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class PlanTaskStatus implements ToQueryParam {
    /** The value {@code "todo"}. */
    public static final PlanTaskStatus TODO = new PlanTaskStatus("todo", Value.TODO);

    /** The value {@code "running"}. */
    public static final PlanTaskStatus RUNNING = new PlanTaskStatus("running", Value.RUNNING);

    /** The value {@code "done"}. */
    public static final PlanTaskStatus DONE = new PlanTaskStatus("done", Value.DONE);

    /** The value {@code "failed"}. */
    public static final PlanTaskStatus FAILED = new PlanTaskStatus("failed", Value.FAILED);

    /** The value {@code "cancelled"}. */
    public static final PlanTaskStatus CANCELLED = new PlanTaskStatus("cancelled", Value.CANCELLED);

    private static final Map<String, PlanTaskStatus> constants =
            Map.ofEntries(
                    Map.entry("todo", TODO),
                    Map.entry("running", RUNNING),
                    Map.entry("done", DONE),
                    Map.entry("failed", FAILED),
                    Map.entry("cancelled", CANCELLED));

    private final String value;
    private final Value variant;

    private PlanTaskStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PlanTaskStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PlanTaskStatus of(String value) {
        PlanTaskStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PlanTaskStatus(value, Value._UNKNOWN);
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
                    "unknown PlanTaskStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PlanTaskStatus && Objects.equals(value, ((PlanTaskStatus) o).value);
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
        /** The {@code TODO} constant. */
        TODO,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code DONE} constant. */
        DONE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLED} constant. */
        CANCELLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TODO} constant. */
        TODO,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code DONE} constant. */
        DONE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
