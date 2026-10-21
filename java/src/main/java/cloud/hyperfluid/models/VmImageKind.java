// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How a VM uses an image.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VmImageKind implements ToQueryParam {
    /** The value {@code "disk"}. */
    public static final VmImageKind DISK = new VmImageKind("disk", Value.DISK);

    /** The value {@code "installer"}. */
    public static final VmImageKind INSTALLER = new VmImageKind("installer", Value.INSTALLER);

    private static final Map<String, VmImageKind> constants =
            Map.ofEntries(Map.entry("disk", DISK), Map.entry("installer", INSTALLER));

    private final String value;
    private final Value variant;

    private VmImageKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VmImageKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VmImageKind of(String value) {
        VmImageKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VmImageKind(value, Value._UNKNOWN);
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
                    "unknown VmImageKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VmImageKind && Objects.equals(value, ((VmImageKind) o).value);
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
        /** The {@code DISK} constant. */
        DISK,
        /** The {@code INSTALLER} constant. */
        INSTALLER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DISK} constant. */
        DISK,
        /** The {@code INSTALLER} constant. */
        INSTALLER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
