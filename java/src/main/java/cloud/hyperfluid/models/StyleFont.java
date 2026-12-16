// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A font of the allow-list (Google Fonts, sans-serif UI faces). Absent means the system stack.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class StyleFont implements ToQueryParam {
    /** The value {@code "Inter"}. */
    public static final StyleFont INTER = new StyleFont("Inter", Value.INTER);

    /** The value {@code "Source Sans 3"}. */
    public static final StyleFont SOURCE_SANS_3 =
            new StyleFont("Source Sans 3", Value.SOURCE_SANS_3);

    /** The value {@code "Roboto"}. */
    public static final StyleFont ROBOTO = new StyleFont("Roboto", Value.ROBOTO);

    /** The value {@code "Open Sans"}. */
    public static final StyleFont OPEN_SANS = new StyleFont("Open Sans", Value.OPEN_SANS);

    /** The value {@code "Lato"}. */
    public static final StyleFont LATO = new StyleFont("Lato", Value.LATO);

    /** The value {@code "Noto Sans"}. */
    public static final StyleFont NOTO_SANS = new StyleFont("Noto Sans", Value.NOTO_SANS);

    /** The value {@code "IBM Plex Sans"}. */
    public static final StyleFont IBM_PLEX_SANS =
            new StyleFont("IBM Plex Sans", Value.IBM_PLEX_SANS);

    /** The value {@code "Work Sans"}. */
    public static final StyleFont WORK_SANS = new StyleFont("Work Sans", Value.WORK_SANS);

    /** The value {@code "Nunito Sans"}. */
    public static final StyleFont NUNITO_SANS = new StyleFont("Nunito Sans", Value.NUNITO_SANS);

    /** The value {@code "Public Sans"}. */
    public static final StyleFont PUBLIC_SANS = new StyleFont("Public Sans", Value.PUBLIC_SANS);

    /** The value {@code "Atkinson Hyperlegible"}. */
    public static final StyleFont ATKINSON_HYPERLEGIBLE =
            new StyleFont("Atkinson Hyperlegible", Value.ATKINSON_HYPERLEGIBLE);

    /** The value {@code "Fira Sans"}. */
    public static final StyleFont FIRA_SANS = new StyleFont("Fira Sans", Value.FIRA_SANS);

    /** The value {@code "Lexend"}. */
    public static final StyleFont LEXEND = new StyleFont("Lexend", Value.LEXEND);

    /** The value {@code "Montserrat"}. */
    public static final StyleFont MONTSERRAT = new StyleFont("Montserrat", Value.MONTSERRAT);

    /** The value {@code "Poppins"}. */
    public static final StyleFont POPPINS = new StyleFont("Poppins", Value.POPPINS);

    private static final Map<String, StyleFont> constants =
            Map.ofEntries(
                    Map.entry("Inter", INTER),
                    Map.entry("Source Sans 3", SOURCE_SANS_3),
                    Map.entry("Roboto", ROBOTO),
                    Map.entry("Open Sans", OPEN_SANS),
                    Map.entry("Lato", LATO),
                    Map.entry("Noto Sans", NOTO_SANS),
                    Map.entry("IBM Plex Sans", IBM_PLEX_SANS),
                    Map.entry("Work Sans", WORK_SANS),
                    Map.entry("Nunito Sans", NUNITO_SANS),
                    Map.entry("Public Sans", PUBLIC_SANS),
                    Map.entry("Atkinson Hyperlegible", ATKINSON_HYPERLEGIBLE),
                    Map.entry("Fira Sans", FIRA_SANS),
                    Map.entry("Lexend", LEXEND),
                    Map.entry("Montserrat", MONTSERRAT),
                    Map.entry("Poppins", POPPINS));

    private final String value;
    private final Value variant;

    private StyleFont(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown StyleFont holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static StyleFont of(String value) {
        StyleFont constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new StyleFont(value, Value._UNKNOWN);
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
                    "unknown StyleFont: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof StyleFont && Objects.equals(value, ((StyleFont) o).value);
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
        /** The {@code INTER} constant. */
        INTER,
        /** The {@code SOURCE_SANS_3} constant. */
        SOURCE_SANS_3,
        /** The {@code ROBOTO} constant. */
        ROBOTO,
        /** The {@code OPEN_SANS} constant. */
        OPEN_SANS,
        /** The {@code LATO} constant. */
        LATO,
        /** The {@code NOTO_SANS} constant. */
        NOTO_SANS,
        /** The {@code IBM_PLEX_SANS} constant. */
        IBM_PLEX_SANS,
        /** The {@code WORK_SANS} constant. */
        WORK_SANS,
        /** The {@code NUNITO_SANS} constant. */
        NUNITO_SANS,
        /** The {@code PUBLIC_SANS} constant. */
        PUBLIC_SANS,
        /** The {@code ATKINSON_HYPERLEGIBLE} constant. */
        ATKINSON_HYPERLEGIBLE,
        /** The {@code FIRA_SANS} constant. */
        FIRA_SANS,
        /** The {@code LEXEND} constant. */
        LEXEND,
        /** The {@code MONTSERRAT} constant. */
        MONTSERRAT,
        /** The {@code POPPINS} constant. */
        POPPINS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INTER} constant. */
        INTER,
        /** The {@code SOURCE_SANS_3} constant. */
        SOURCE_SANS_3,
        /** The {@code ROBOTO} constant. */
        ROBOTO,
        /** The {@code OPEN_SANS} constant. */
        OPEN_SANS,
        /** The {@code LATO} constant. */
        LATO,
        /** The {@code NOTO_SANS} constant. */
        NOTO_SANS,
        /** The {@code IBM_PLEX_SANS} constant. */
        IBM_PLEX_SANS,
        /** The {@code WORK_SANS} constant. */
        WORK_SANS,
        /** The {@code NUNITO_SANS} constant. */
        NUNITO_SANS,
        /** The {@code PUBLIC_SANS} constant. */
        PUBLIC_SANS,
        /** The {@code ATKINSON_HYPERLEGIBLE} constant. */
        ATKINSON_HYPERLEGIBLE,
        /** The {@code FIRA_SANS} constant. */
        FIRA_SANS,
        /** The {@code LEXEND} constant. */
        LEXEND,
        /** The {@code MONTSERRAT} constant. */
        MONTSERRAT,
        /** The {@code POPPINS} constant. */
        POPPINS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
