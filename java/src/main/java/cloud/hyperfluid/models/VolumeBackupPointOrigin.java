// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a restore point exists.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VolumeBackupPointOrigin implements ToQueryParam {
    /** The value {@code "Scheduled"}. */
    public static final VolumeBackupPointOrigin SCHEDULED =
            new VolumeBackupPointOrigin("Scheduled", Value.SCHEDULED);

    /** The value {@code "Manual"}. */
    public static final VolumeBackupPointOrigin MANUAL =
            new VolumeBackupPointOrigin("Manual", Value.MANUAL);

    /** The value {@code "PreRestore"}. */
    public static final VolumeBackupPointOrigin PRE_RESTORE =
            new VolumeBackupPointOrigin("PreRestore", Value.PRE_RESTORE);

    /** The value {@code "Final"}. */
    public static final VolumeBackupPointOrigin FINAL =
            new VolumeBackupPointOrigin("Final", Value.FINAL);

    /** The value {@code "PreUpdate"}. */
    public static final VolumeBackupPointOrigin PRE_UPDATE =
            new VolumeBackupPointOrigin("PreUpdate", Value.PRE_UPDATE);

    /** The value {@code "Stopped"}. */
    public static final VolumeBackupPointOrigin STOPPED =
            new VolumeBackupPointOrigin("Stopped", Value.STOPPED);

    private static final Map<String, VolumeBackupPointOrigin> constants =
            Map.ofEntries(
                    Map.entry("Scheduled", SCHEDULED),
                    Map.entry("Manual", MANUAL),
                    Map.entry("PreRestore", PRE_RESTORE),
                    Map.entry("Final", FINAL),
                    Map.entry("PreUpdate", PRE_UPDATE),
                    Map.entry("Stopped", STOPPED));

    private final String value;
    private final Value variant;

    private VolumeBackupPointOrigin(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VolumeBackupPointOrigin holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VolumeBackupPointOrigin of(String value) {
        VolumeBackupPointOrigin constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VolumeBackupPointOrigin(value, Value._UNKNOWN);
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
                    "unknown VolumeBackupPointOrigin: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VolumeBackupPointOrigin
                && Objects.equals(value, ((VolumeBackupPointOrigin) o).value);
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
        /** The {@code SCHEDULED} constant. */
        SCHEDULED,
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** The {@code PRE_RESTORE} constant. */
        PRE_RESTORE,
        /** The {@code FINAL} constant. */
        FINAL,
        /** The {@code PRE_UPDATE} constant. */
        PRE_UPDATE,
        /** The {@code STOPPED} constant. */
        STOPPED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SCHEDULED} constant. */
        SCHEDULED,
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** The {@code PRE_RESTORE} constant. */
        PRE_RESTORE,
        /** The {@code FINAL} constant. */
        FINAL,
        /** The {@code PRE_UPDATE} constant. */
        PRE_UPDATE,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
