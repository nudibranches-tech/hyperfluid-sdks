// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Whether an installer VM still has its installation media.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InstallMedia implements ToQueryParam {
    /** The value {@code "Attached"}. */
    public static final InstallMedia ATTACHED = new InstallMedia("Attached", Value.ATTACHED);

    /** The value {@code "Removed"}. */
    public static final InstallMedia REMOVED = new InstallMedia("Removed", Value.REMOVED);

    private static final Map<String, InstallMedia> constants =
            Map.ofEntries(Map.entry("Attached", ATTACHED), Map.entry("Removed", REMOVED));

    private final String value;
    private final Value variant;

    private InstallMedia(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InstallMedia holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InstallMedia of(String value) {
        InstallMedia constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InstallMedia(value, Value._UNKNOWN);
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
                    "unknown InstallMedia: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InstallMedia && Objects.equals(value, ((InstallMedia) o).value);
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
        /** The {@code ATTACHED} constant. */
        ATTACHED,
        /** The {@code REMOVED} constant. */
        REMOVED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ATTACHED} constant. */
        ATTACHED,
        /** The {@code REMOVED} constant. */
        REMOVED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
