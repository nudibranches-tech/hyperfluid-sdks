// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where what is missing gets fixed, for the person who may.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ReadinessFix implements ToQueryParam {
    /** The value {@code "settings"}. */
    public static final ReadinessFix SETTINGS = new ReadinessFix("settings", Value.SETTINGS);

    /** The value {@code "source_control"}. */
    public static final ReadinessFix SOURCE_CONTROL =
            new ReadinessFix("source_control", Value.SOURCE_CONTROL);

    private static final Map<String, ReadinessFix> constants =
            Map.ofEntries(
                    Map.entry("settings", SETTINGS), Map.entry("source_control", SOURCE_CONTROL));

    private final String value;
    private final Value variant;

    private ReadinessFix(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ReadinessFix holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ReadinessFix of(String value) {
        ReadinessFix constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ReadinessFix(value, Value._UNKNOWN);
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
                    "unknown ReadinessFix: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ReadinessFix && Objects.equals(value, ((ReadinessFix) o).value);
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
        /** The {@code SETTINGS} constant. */
        SETTINGS,
        /** The {@code SOURCE_CONTROL} constant. */
        SOURCE_CONTROL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SETTINGS} constant. */
        SETTINGS,
        /** The {@code SOURCE_CONTROL} constant. */
        SOURCE_CONTROL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
