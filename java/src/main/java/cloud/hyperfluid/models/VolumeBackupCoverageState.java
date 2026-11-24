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
public final class VolumeBackupCoverageState implements ToQueryParam {
    /** The value {@code "Covered"}. */
    public static final VolumeBackupCoverageState COVERED =
            new VolumeBackupCoverageState("Covered", Value.COVERED);

    /** The value {@code "Uncovered"}. */
    public static final VolumeBackupCoverageState UNCOVERED =
            new VolumeBackupCoverageState("Uncovered", Value.UNCOVERED);

    private static final Map<String, VolumeBackupCoverageState> constants =
            Map.ofEntries(Map.entry("Covered", COVERED), Map.entry("Uncovered", UNCOVERED));

    private final String value;
    private final Value variant;

    private VolumeBackupCoverageState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VolumeBackupCoverageState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VolumeBackupCoverageState of(String value) {
        VolumeBackupCoverageState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VolumeBackupCoverageState(value, Value._UNKNOWN);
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
                    "unknown VolumeBackupCoverageState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VolumeBackupCoverageState
                && Objects.equals(value, ((VolumeBackupCoverageState) o).value);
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
        /** The {@code COVERED} constant. */
        COVERED,
        /** The {@code UNCOVERED} constant. */
        UNCOVERED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code COVERED} constant. */
        COVERED,
        /** The {@code UNCOVERED} constant. */
        UNCOVERED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
