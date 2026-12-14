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
public final class BuildStatus implements ToQueryParam {
    /** The value {@code "queued"}. */
    public static final BuildStatus QUEUED = new BuildStatus("queued", Value.QUEUED);

    /** The value {@code "waiting"}. */
    public static final BuildStatus WAITING = new BuildStatus("waiting", Value.WAITING);

    /** The value {@code "running"}. */
    public static final BuildStatus RUNNING = new BuildStatus("running", Value.RUNNING);

    /** The value {@code "succeeded"}. */
    public static final BuildStatus SUCCEEDED = new BuildStatus("succeeded", Value.SUCCEEDED);

    /** The value {@code "failed"}. */
    public static final BuildStatus FAILED = new BuildStatus("failed", Value.FAILED);

    private static final Map<String, BuildStatus> constants =
            Map.ofEntries(
                    Map.entry("queued", QUEUED),
                    Map.entry("waiting", WAITING),
                    Map.entry("running", RUNNING),
                    Map.entry("succeeded", SUCCEEDED),
                    Map.entry("failed", FAILED));

    private final String value;
    private final Value variant;

    private BuildStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BuildStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BuildStatus of(String value) {
        BuildStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BuildStatus(value, Value._UNKNOWN);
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
                    "unknown BuildStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BuildStatus && Objects.equals(value, ((BuildStatus) o).value);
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
        /** The {@code WAITING} constant. */
        WAITING,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code QUEUED} constant. */
        QUEUED,
        /** The {@code WAITING} constant. */
        WAITING,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
