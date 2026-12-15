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
public final class YggRunStatus implements ToQueryParam {
    /** The value {@code "queued"}. */
    public static final YggRunStatus QUEUED = new YggRunStatus("queued", Value.QUEUED);

    /** The value {@code "starting"}. */
    public static final YggRunStatus STARTING = new YggRunStatus("starting", Value.STARTING);

    /** The value {@code "running"}. */
    public static final YggRunStatus RUNNING = new YggRunStatus("running", Value.RUNNING);

    /** The value {@code "succeeded"}. */
    public static final YggRunStatus SUCCEEDED = new YggRunStatus("succeeded", Value.SUCCEEDED);

    /** The value {@code "failed"}. */
    public static final YggRunStatus FAILED = new YggRunStatus("failed", Value.FAILED);

    /** The value {@code "cancelled"}. */
    public static final YggRunStatus CANCELLED = new YggRunStatus("cancelled", Value.CANCELLED);

    /** The value {@code "taken_over"}. */
    public static final YggRunStatus TAKEN_OVER = new YggRunStatus("taken_over", Value.TAKEN_OVER);

    private static final Map<String, YggRunStatus> constants =
            Map.ofEntries(
                    Map.entry("queued", QUEUED),
                    Map.entry("starting", STARTING),
                    Map.entry("running", RUNNING),
                    Map.entry("succeeded", SUCCEEDED),
                    Map.entry("failed", FAILED),
                    Map.entry("cancelled", CANCELLED),
                    Map.entry("taken_over", TAKEN_OVER));

    private final String value;
    private final Value variant;

    private YggRunStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown YggRunStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static YggRunStatus of(String value) {
        YggRunStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new YggRunStatus(value, Value._UNKNOWN);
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
                    "unknown YggRunStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof YggRunStatus && Objects.equals(value, ((YggRunStatus) o).value);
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
        /** The {@code QUEUED} constant. */
        QUEUED,
        /** The {@code STARTING} constant. */
        STARTING,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code TAKEN_OVER} constant. */
        TAKEN_OVER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code QUEUED} constant. */
        QUEUED,
        /** The {@code STARTING} constant. */
        STARTING,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code TAKEN_OVER} constant. */
        TAKEN_OVER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
