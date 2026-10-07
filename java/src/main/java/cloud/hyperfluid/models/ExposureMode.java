// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How a Trino catalog is surfaced through Bifrost and the unified catalog.
 *
 * <p>No <code>catalog_exposures</code> row for a catalog is equivalent to [<code>ExposureMode::All
 * </code>] — the historical "everything is visible" behavior — so only catalogs that opt into
 * curation pay the lookup.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ExposureMode implements ToQueryParam {
    /** The value {@code "all"}. */
    public static final ExposureMode ALL = new ExposureMode("all", Value.ALL);

    /** The value {@code "selected"}. */
    public static final ExposureMode SELECTED = new ExposureMode("selected", Value.SELECTED);

    private static final Map<String, ExposureMode> constants =
            Map.ofEntries(Map.entry("all", ALL), Map.entry("selected", SELECTED));

    private final String value;
    private final Value variant;

    private ExposureMode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ExposureMode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ExposureMode of(String value) {
        ExposureMode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ExposureMode(value, Value._UNKNOWN);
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
                    "unknown ExposureMode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ExposureMode && Objects.equals(value, ((ExposureMode) o).value);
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
        /** The {@code ALL} constant. */
        ALL,
        /** The {@code SELECTED} constant. */
        SELECTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ALL} constant. */
        ALL,
        /** The {@code SELECTED} constant. */
        SELECTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
