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
public final class VolumeBackupPointPhase implements ToQueryParam {
    /** The value {@code "Pending"}. */
    public static final VolumeBackupPointPhase PENDING =
            new VolumeBackupPointPhase("Pending", Value.PENDING);

    /** The value {@code "Snapshotting"}. */
    public static final VolumeBackupPointPhase SNAPSHOTTING =
            new VolumeBackupPointPhase("Snapshotting", Value.SNAPSHOTTING);

    /** The value {@code "Uploading"}. */
    public static final VolumeBackupPointPhase UPLOADING =
            new VolumeBackupPointPhase("Uploading", Value.UPLOADING);

    /** The value {@code "Completed"}. */
    public static final VolumeBackupPointPhase COMPLETED =
            new VolumeBackupPointPhase("Completed", Value.COMPLETED);

    /** The value {@code "Failed"}. */
    public static final VolumeBackupPointPhase FAILED =
            new VolumeBackupPointPhase("Failed", Value.FAILED);

    /** The value {@code "Expired"}. */
    public static final VolumeBackupPointPhase EXPIRED =
            new VolumeBackupPointPhase("Expired", Value.EXPIRED);

    private static final Map<String, VolumeBackupPointPhase> constants =
            Map.ofEntries(
                    Map.entry("Pending", PENDING),
                    Map.entry("Snapshotting", SNAPSHOTTING),
                    Map.entry("Uploading", UPLOADING),
                    Map.entry("Completed", COMPLETED),
                    Map.entry("Failed", FAILED),
                    Map.entry("Expired", EXPIRED));

    private final String value;
    private final Value variant;

    private VolumeBackupPointPhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VolumeBackupPointPhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VolumeBackupPointPhase of(String value) {
        VolumeBackupPointPhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VolumeBackupPointPhase(value, Value._UNKNOWN);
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
                    "unknown VolumeBackupPointPhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VolumeBackupPointPhase
                && Objects.equals(value, ((VolumeBackupPointPhase) o).value);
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
        /** The {@code SNAPSHOTTING} constant. */
        SNAPSHOTTING,
        /** The {@code UPLOADING} constant. */
        UPLOADING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code EXPIRED} constant. */
        EXPIRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SNAPSHOTTING} constant. */
        SNAPSHOTTING,
        /** The {@code UPLOADING} constant. */
        UPLOADING,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
