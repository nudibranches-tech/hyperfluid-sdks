// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The layer that refuses a right or a limit above the ceiling.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CeilingLayer implements ToQueryParam {
    /** The value {@code "install"}. */
    public static final CeilingLayer INSTALL = new CeilingLayer("install", Value.INSTALL);

    /** The value {@code "platform"}. */
    public static final CeilingLayer PLATFORM = new CeilingLayer("platform", Value.PLATFORM);

    private static final Map<String, CeilingLayer> constants =
            Map.ofEntries(Map.entry("install", INSTALL), Map.entry("platform", PLATFORM));

    private final String value;
    private final Value variant;

    private CeilingLayer(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CeilingLayer holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CeilingLayer of(String value) {
        CeilingLayer constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CeilingLayer(value, Value._UNKNOWN);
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
                    "unknown CeilingLayer: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CeilingLayer && Objects.equals(value, ((CeilingLayer) o).value);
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
        /** The {@code INSTALL} constant. */
        INSTALL,
        /** The {@code PLATFORM} constant. */
        PLATFORM
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INSTALL} constant. */
        INSTALL,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
