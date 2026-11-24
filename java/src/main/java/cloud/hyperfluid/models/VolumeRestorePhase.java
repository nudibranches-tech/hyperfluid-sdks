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
public final class VolumeRestorePhase implements ToQueryParam {
    /** The value {@code "Pending"}. */
    public static final VolumeRestorePhase PENDING =
            new VolumeRestorePhase("Pending", Value.PENDING);

    /** The value {@code "SafetyBackup"}. */
    public static final VolumeRestorePhase SAFETY_BACKUP =
            new VolumeRestorePhase("SafetyBackup", Value.SAFETY_BACKUP);

    /** The value {@code "Restoring"}. */
    public static final VolumeRestorePhase RESTORING =
            new VolumeRestorePhase("Restoring", Value.RESTORING);

    /** The value {@code "Database"}. */
    public static final VolumeRestorePhase DATABASE =
            new VolumeRestorePhase("Database", Value.DATABASE);

    /** The value {@code "Binding"}. */
    public static final VolumeRestorePhase BINDING =
            new VolumeRestorePhase("Binding", Value.BINDING);

    /** The value {@code "Verifying"}. */
    public static final VolumeRestorePhase VERIFYING =
            new VolumeRestorePhase("Verifying", Value.VERIFYING);

    /** The value {@code "Completed"}. */
    public static final VolumeRestorePhase COMPLETED =
            new VolumeRestorePhase("Completed", Value.COMPLETED);

    /** The value {@code "Failed"}. */
    public static final VolumeRestorePhase FAILED = new VolumeRestorePhase("Failed", Value.FAILED);

    private static final Map<String, VolumeRestorePhase> constants =
            Map.ofEntries(
                    Map.entry("Pending", PENDING),
                    Map.entry("SafetyBackup", SAFETY_BACKUP),
                    Map.entry("Restoring", RESTORING),
                    Map.entry("Database", DATABASE),
                    Map.entry("Binding", BINDING),
                    Map.entry("Verifying", VERIFYING),
                    Map.entry("Completed", COMPLETED),
                    Map.entry("Failed", FAILED));

    private final String value;
    private final Value variant;

    private VolumeRestorePhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VolumeRestorePhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VolumeRestorePhase of(String value) {
        VolumeRestorePhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VolumeRestorePhase(value, Value._UNKNOWN);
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
                    "unknown VolumeRestorePhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VolumeRestorePhase
                && Objects.equals(value, ((VolumeRestorePhase) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SAFETY_BACKUP} constant. */
        SAFETY_BACKUP,
        /** The {@code RESTORING} constant. */
        RESTORING,
        /** The {@code DATABASE} constant. */
        DATABASE,
        /** The {@code BINDING} constant. */
        BINDING,
        /** The {@code VERIFYING} constant. */
        VERIFYING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SAFETY_BACKUP} constant. */
        SAFETY_BACKUP,
        /** The {@code RESTORING} constant. */
        RESTORING,
        /** The {@code DATABASE} constant. */
        DATABASE,
        /** The {@code BINDING} constant. */
        BINDING,
        /** The {@code VERIFYING} constant. */
        VERIFYING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
