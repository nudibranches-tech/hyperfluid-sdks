// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The file format, as the API names it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ImportFileFormat implements ToQueryParam {
    /** The value {@code "csv"}. */
    public static final ImportFileFormat CSV = new ImportFileFormat("csv", Value.CSV);

    /** The value {@code "xlsx"}. */
    public static final ImportFileFormat XLSX = new ImportFileFormat("xlsx", Value.XLSX);

    /** The value {@code "xlsb"}. */
    public static final ImportFileFormat XLSB = new ImportFileFormat("xlsb", Value.XLSB);

    /** The value {@code "xls"}. */
    public static final ImportFileFormat XLS = new ImportFileFormat("xls", Value.XLS);

    /** The value {@code "ods"}. */
    public static final ImportFileFormat ODS = new ImportFileFormat("ods", Value.ODS);

    private static final Map<String, ImportFileFormat> constants =
            Map.ofEntries(
                    Map.entry("csv", CSV),
                    Map.entry("xlsx", XLSX),
                    Map.entry("xlsb", XLSB),
                    Map.entry("xls", XLS),
                    Map.entry("ods", ODS));

    private final String value;
    private final Value variant;

    private ImportFileFormat(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ImportFileFormat holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ImportFileFormat of(String value) {
        ImportFileFormat constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ImportFileFormat(value, Value._UNKNOWN);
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
                    "unknown ImportFileFormat: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ImportFileFormat && Objects.equals(value, ((ImportFileFormat) o).value);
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
        XLSX,
        /** The {@code XLSB} constant. */
        XLSB,
        /** The {@code XLS} constant. */
        XLS,
        /** The {@code ODS} constant. */
        ODS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CSV} constant. */
        CSV,
        /** The {@code XLSX} constant. */
        XLSX,
        /** The {@code XLSB} constant. */
        XLSB,
        /** The {@code XLS} constant. */
        XLS,
        /** The {@code ODS} constant. */
        ODS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
