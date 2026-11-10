// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * An access mode a StorageClass's driver serves, Kubernetes spelling on the wire.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VolumeAccessMode implements ToQueryParam {
    /** The value {@code "ReadWriteOnce"}. */
    public static final VolumeAccessMode READ_WRITE_ONCE =
            new VolumeAccessMode("ReadWriteOnce", Value.READ_WRITE_ONCE);

    /** The value {@code "ReadWriteOncePod"}. */
    public static final VolumeAccessMode READ_WRITE_ONCE_POD =
            new VolumeAccessMode("ReadWriteOncePod", Value.READ_WRITE_ONCE_POD);

    /** The value {@code "ReadWriteMany"}. */
    public static final VolumeAccessMode READ_WRITE_MANY =
            new VolumeAccessMode("ReadWriteMany", Value.READ_WRITE_MANY);

    /** The value {@code "ReadOnlyMany"}. */
    public static final VolumeAccessMode READ_ONLY_MANY =
            new VolumeAccessMode("ReadOnlyMany", Value.READ_ONLY_MANY);

    private static final Map<String, VolumeAccessMode> constants =
            Map.ofEntries(
                    Map.entry("ReadWriteOnce", READ_WRITE_ONCE),
                    Map.entry("ReadWriteOncePod", READ_WRITE_ONCE_POD),
                    Map.entry("ReadWriteMany", READ_WRITE_MANY),
                    Map.entry("ReadOnlyMany", READ_ONLY_MANY));

    private final String value;
    private final Value variant;

    private VolumeAccessMode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VolumeAccessMode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VolumeAccessMode of(String value) {
        VolumeAccessMode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VolumeAccessMode(value, Value._UNKNOWN);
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
                    "unknown VolumeAccessMode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VolumeAccessMode && Objects.equals(value, ((VolumeAccessMode) o).value);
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
        /** The {@code READ_WRITE_ONCE} constant. */
        READ_WRITE_ONCE,
        /** The {@code READ_WRITE_ONCE_POD} constant. */
        READ_WRITE_ONCE_POD,
        /** The {@code READ_WRITE_MANY} constant. */
        READ_WRITE_MANY,
        /** The {@code READ_ONLY_MANY} constant. */
        READ_ONLY_MANY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code READ_WRITE_ONCE} constant. */
        READ_WRITE_ONCE,
        /** The {@code READ_WRITE_ONCE_POD} constant. */
        READ_WRITE_ONCE_POD,
        /** The {@code READ_WRITE_MANY} constant. */
        READ_WRITE_MANY,
        /** The {@code READ_ONLY_MANY} constant. */
        READ_ONLY_MANY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
