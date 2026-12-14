// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a final backup stands.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BackupState implements ToQueryParam {
    /** The value {@code "not_started"}. */
    public static final BackupState NOT_STARTED = new BackupState("not_started", Value.NOT_STARTED);

    /** The value {@code "running"}. */
    public static final BackupState RUNNING = new BackupState("running", Value.RUNNING);

    /** The value {@code "completed"}. */
    public static final BackupState COMPLETED = new BackupState("completed", Value.COMPLETED);

    /** The value {@code "failed"}. */
    public static final BackupState FAILED = new BackupState("failed", Value.FAILED);

    private static final Map<String, BackupState> constants =
            Map.ofEntries(
                    Map.entry("not_started", NOT_STARTED),
                    Map.entry("running", RUNNING),
                    Map.entry("completed", COMPLETED),
                    Map.entry("failed", FAILED));

    private final String value;
    private final Value variant;

    private BackupState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BackupState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BackupState of(String value) {
        BackupState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BackupState(value, Value._UNKNOWN);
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
                    "unknown BackupState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BackupState && Objects.equals(value, ((BackupState) o).value);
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
        /** The {@code NOT_STARTED} constant. */
        NOT_STARTED,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_STARTED} constant. */
        NOT_STARTED,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
