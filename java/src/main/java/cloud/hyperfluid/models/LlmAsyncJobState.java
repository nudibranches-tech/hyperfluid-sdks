// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * State of a job (section 4).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LlmAsyncJobState implements ToQueryParam {
    /** The value {@code "validating"}. */
    public static final LlmAsyncJobState VALIDATING =
            new LlmAsyncJobState("validating", Value.VALIDATING);

    /** The value {@code "queued"}. */
    public static final LlmAsyncJobState QUEUED = new LlmAsyncJobState("queued", Value.QUEUED);

    /** The value {@code "in_progress"}. */
    public static final LlmAsyncJobState IN_PROGRESS =
            new LlmAsyncJobState("in_progress", Value.IN_PROGRESS);

    /** The value {@code "finalizing"}. */
    public static final LlmAsyncJobState FINALIZING =
            new LlmAsyncJobState("finalizing", Value.FINALIZING);

    /** The value {@code "completed"}. */
    public static final LlmAsyncJobState COMPLETED =
            new LlmAsyncJobState("completed", Value.COMPLETED);

    /** The value {@code "failed"}. */
    public static final LlmAsyncJobState FAILED = new LlmAsyncJobState("failed", Value.FAILED);

    /** The value {@code "cancelling"}. */
    public static final LlmAsyncJobState CANCELLING =
            new LlmAsyncJobState("cancelling", Value.CANCELLING);

    /** The value {@code "cancelled"}. */
    public static final LlmAsyncJobState CANCELLED =
            new LlmAsyncJobState("cancelled", Value.CANCELLED);

    /** The value {@code "expired"}. */
    public static final LlmAsyncJobState EXPIRED = new LlmAsyncJobState("expired", Value.EXPIRED);

    private static final Map<String, LlmAsyncJobState> constants =
            Map.ofEntries(
                    Map.entry("validating", VALIDATING),
                    Map.entry("queued", QUEUED),
                    Map.entry("in_progress", IN_PROGRESS),
                    Map.entry("finalizing", FINALIZING),
                    Map.entry("completed", COMPLETED),
                    Map.entry("failed", FAILED),
                    Map.entry("cancelling", CANCELLING),
                    Map.entry("cancelled", CANCELLED),
                    Map.entry("expired", EXPIRED));

    private final String value;
    private final Value variant;

    private LlmAsyncJobState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LlmAsyncJobState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LlmAsyncJobState of(String value) {
        LlmAsyncJobState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LlmAsyncJobState(value, Value._UNKNOWN);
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
                    "unknown LlmAsyncJobState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LlmAsyncJobState && Objects.equals(value, ((LlmAsyncJobState) o).value);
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
        /** The {@code VALIDATING} constant. */
        VALIDATING,
        /** The {@code QUEUED} constant. */
        QUEUED,
        /** The {@code IN_PROGRESS} constant. */
        IN_PROGRESS,
        /** The {@code FINALIZING} constant. */
        FINALIZING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLING} constant. */
        CANCELLING,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code EXPIRED} constant. */
        EXPIRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code VALIDATING} constant. */
        VALIDATING,
        /** The {@code QUEUED} constant. */
        QUEUED,
        /** The {@code IN_PROGRESS} constant. */
        IN_PROGRESS,
        /** The {@code FINALIZING} constant. */
        FINALIZING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLING} constant. */
        CANCELLING,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
