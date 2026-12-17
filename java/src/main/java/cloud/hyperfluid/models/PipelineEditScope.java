// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What an edit can change on a pipeline.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PipelineEditScope implements ToQueryParam {
    /** The value {@code "full"}. */
    public static final PipelineEditScope FULL = new PipelineEditScope("full", Value.FULL);

    /** The value {@code "schedule_only"}. */
    public static final PipelineEditScope SCHEDULE_ONLY =
            new PipelineEditScope("schedule_only", Value.SCHEDULE_ONLY);

    private static final Map<String, PipelineEditScope> constants =
            Map.ofEntries(Map.entry("full", FULL), Map.entry("schedule_only", SCHEDULE_ONLY));

    private final String value;
    private final Value variant;

    private PipelineEditScope(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PipelineEditScope holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PipelineEditScope of(String value) {
        PipelineEditScope constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PipelineEditScope(value, Value._UNKNOWN);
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
                    "unknown PipelineEditScope: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PipelineEditScope
                && Objects.equals(value, ((PipelineEditScope) o).value);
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
        /** The {@code FULL} constant. */
        FULL,
        /** The {@code SCHEDULE_ONLY} constant. */
        SCHEDULE_ONLY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FULL} constant. */
        FULL,
        /** The {@code SCHEDULE_ONLY} constant. */
        SCHEDULE_ONLY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
