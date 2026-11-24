// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a volume is not backed up, in the tenant's terms: every reason the platform has to fix is
 * <code>PausedByPlatform</code>, so no operator detail (classes, repositories) leaks.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VolumeBackupUncoveredReason implements ToQueryParam {
    /** The value {@code "NotEnabled"}. */
    public static final VolumeBackupUncoveredReason NOT_ENABLED =
            new VolumeBackupUncoveredReason("NotEnabled", Value.NOT_ENABLED);

    /** The value {@code "DatabaseVolume"}. */
    public static final VolumeBackupUncoveredReason DATABASE_VOLUME =
            new VolumeBackupUncoveredReason("DatabaseVolume", Value.DATABASE_VOLUME);

    /** The value {@code "BlockVolume"}. */
    public static final VolumeBackupUncoveredReason BLOCK_VOLUME =
            new VolumeBackupUncoveredReason("BlockVolume", Value.BLOCK_VOLUME);

    /** The value {@code "PausedByPlatform"}. */
    public static final VolumeBackupUncoveredReason PAUSED_BY_PLATFORM =
            new VolumeBackupUncoveredReason("PausedByPlatform", Value.PAUSED_BY_PLATFORM);

    /** The value {@code "BackupTargetUnavailable"}. */
    public static final VolumeBackupUncoveredReason BACKUP_TARGET_UNAVAILABLE =
            new VolumeBackupUncoveredReason(
                    "BackupTargetUnavailable", Value.BACKUP_TARGET_UNAVAILABLE);

    private static final Map<String, VolumeBackupUncoveredReason> constants =
            Map.ofEntries(
                    Map.entry("NotEnabled", NOT_ENABLED),
                    Map.entry("DatabaseVolume", DATABASE_VOLUME),
                    Map.entry("BlockVolume", BLOCK_VOLUME),
                    Map.entry("PausedByPlatform", PAUSED_BY_PLATFORM),
                    Map.entry("BackupTargetUnavailable", BACKUP_TARGET_UNAVAILABLE));

    private final String value;
    private final Value variant;

    private VolumeBackupUncoveredReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VolumeBackupUncoveredReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VolumeBackupUncoveredReason of(String value) {
        VolumeBackupUncoveredReason constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VolumeBackupUncoveredReason(value, Value._UNKNOWN);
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
                    "unknown VolumeBackupUncoveredReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VolumeBackupUncoveredReason
                && Objects.equals(value, ((VolumeBackupUncoveredReason) o).value);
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
        /** The {@code NOT_ENABLED} constant. */
        NOT_ENABLED,
        /** The {@code DATABASE_VOLUME} constant. */
        DATABASE_VOLUME,
        /** The {@code BLOCK_VOLUME} constant. */
        BLOCK_VOLUME,
        /** The {@code PAUSED_BY_PLATFORM} constant. */
        PAUSED_BY_PLATFORM,
        /** The {@code BACKUP_TARGET_UNAVAILABLE} constant. */
        BACKUP_TARGET_UNAVAILABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_ENABLED} constant. */
        NOT_ENABLED,
        /** The {@code DATABASE_VOLUME} constant. */
        DATABASE_VOLUME,
        /** The {@code BLOCK_VOLUME} constant. */
        BLOCK_VOLUME,
        /** The {@code PAUSED_BY_PLATFORM} constant. */
        PAUSED_BY_PLATFORM,
        /** The {@code BACKUP_TARGET_UNAVAILABLE} constant. */
        BACKUP_TARGET_UNAVAILABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
