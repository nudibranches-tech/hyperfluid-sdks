// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The kind of file read.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class IntakeFormat implements ToQueryParam {
    /** The value {@code "csv"}. */
    public static final IntakeFormat CSV = new IntakeFormat("csv", Value.CSV);

    /** The value {@code "xlsx"}. */
    public static final IntakeFormat XLSX = new IntakeFormat("xlsx", Value.XLSX);

    private static final Map<String, IntakeFormat> constants =
            Map.ofEntries(Map.entry("csv", CSV), Map.entry("xlsx", XLSX));

    private final String value;
    private final Value variant;

    private IntakeFormat(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown IntakeFormat holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static IntakeFormat of(String value) {
        IntakeFormat constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new IntakeFormat(value, Value._UNKNOWN);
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
                    "unknown IntakeFormat: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof IntakeFormat && Objects.equals(value, ((IntakeFormat) o).value);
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
        /** The {@code CSV} constant. */
        CSV,
        /** The {@code XLSX} constant. */
        XLSX
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CSV} constant. */
        CSV,
        /** The {@code XLSX} constant. */
        XLSX,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
