// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The Yggdrasil UI design tokens a catalog Style may set. Declaration order is the order of <code>
 * tokens.css</code>. <code>--ygg-focus</code> and <code>--ygg-shadow</code> are not editable in S1.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class StyleToken implements ToQueryParam {
    /** The value {@code "surface"}. */
    public static final StyleToken SURFACE = new StyleToken("surface", Value.SURFACE);

    /** The value {@code "surface-muted"}. */
    public static final StyleToken SURFACE_MUTED =
            new StyleToken("surface-muted", Value.SURFACE_MUTED);

    /** The value {@code "border"}. */
    public static final StyleToken BORDER = new StyleToken("border", Value.BORDER);

    /** The value {@code "text"}. */
    public static final StyleToken TEXT = new StyleToken("text", Value.TEXT);

    /** The value {@code "text-muted"}. */
    public static final StyleToken TEXT_MUTED = new StyleToken("text-muted", Value.TEXT_MUTED);

    /** The value {@code "accent"}. */
    public static final StyleToken ACCENT = new StyleToken("accent", Value.ACCENT);

    /** The value {@code "accent-strong"}. */
    public static final StyleToken ACCENT_STRONG =
            new StyleToken("accent-strong", Value.ACCENT_STRONG);

    /** The value {@code "on-accent"}. */
    public static final StyleToken ON_ACCENT = new StyleToken("on-accent", Value.ON_ACCENT);

    /** The value {@code "success"}. */
    public static final StyleToken SUCCESS = new StyleToken("success", Value.SUCCESS);

    /** The value {@code "success-surface"}. */
    public static final StyleToken SUCCESS_SURFACE =
            new StyleToken("success-surface", Value.SUCCESS_SURFACE);

    /** The value {@code "warning"}. */
    public static final StyleToken WARNING = new StyleToken("warning", Value.WARNING);

    /** The value {@code "warning-surface"}. */
    public static final StyleToken WARNING_SURFACE =
            new StyleToken("warning-surface", Value.WARNING_SURFACE);

    /** The value {@code "danger"}. */
    public static final StyleToken DANGER = new StyleToken("danger", Value.DANGER);

    /** The value {@code "danger-surface"}. */
    public static final StyleToken DANGER_SURFACE =
            new StyleToken("danger-surface", Value.DANGER_SURFACE);

    /** The value {@code "info"}. */
    public static final StyleToken INFO = new StyleToken("info", Value.INFO);

    /** The value {@code "info-surface"}. */
    public static final StyleToken INFO_SURFACE =
            new StyleToken("info-surface", Value.INFO_SURFACE);

    private static final Map<String, StyleToken> constants =
            Map.ofEntries(
                    Map.entry("surface", SURFACE),
                    Map.entry("surface-muted", SURFACE_MUTED),
                    Map.entry("border", BORDER),
                    Map.entry("text", TEXT),
                    Map.entry("text-muted", TEXT_MUTED),
                    Map.entry("accent", ACCENT),
                    Map.entry("accent-strong", ACCENT_STRONG),
                    Map.entry("on-accent", ON_ACCENT),
                    Map.entry("success", SUCCESS),
                    Map.entry("success-surface", SUCCESS_SURFACE),
                    Map.entry("warning", WARNING),
                    Map.entry("warning-surface", WARNING_SURFACE),
                    Map.entry("danger", DANGER),
                    Map.entry("danger-surface", DANGER_SURFACE),
                    Map.entry("info", INFO),
                    Map.entry("info-surface", INFO_SURFACE));

    private final String value;
    private final Value variant;

    private StyleToken(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown StyleToken holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static StyleToken of(String value) {
        StyleToken constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new StyleToken(value, Value._UNKNOWN);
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
                    "unknown StyleToken: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof StyleToken && Objects.equals(value, ((StyleToken) o).value);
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
        /** The {@code SURFACE} constant. */
        SURFACE,
        /** The {@code SURFACE_MUTED} constant. */
        SURFACE_MUTED,
        /** The {@code BORDER} constant. */
        BORDER,
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code TEXT_MUTED} constant. */
        TEXT_MUTED,
        /** The {@code ACCENT} constant. */
        ACCENT,
        /** The {@code ACCENT_STRONG} constant. */
        ACCENT_STRONG,
        /** The {@code ON_ACCENT} constant. */
        ON_ACCENT,
        /** The {@code SUCCESS} constant. */
        SUCCESS,
        /** The {@code SUCCESS_SURFACE} constant. */
        SUCCESS_SURFACE,
        /** The {@code WARNING} constant. */
        WARNING,
        /** The {@code WARNING_SURFACE} constant. */
        WARNING_SURFACE,
        /** The {@code DANGER} constant. */
        DANGER,
        /** The {@code DANGER_SURFACE} constant. */
        DANGER_SURFACE,
        /** The {@code INFO} constant. */
        INFO,
        /** The {@code INFO_SURFACE} constant. */
        INFO_SURFACE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SURFACE} constant. */
        SURFACE,
        /** The {@code SURFACE_MUTED} constant. */
        SURFACE_MUTED,
        /** The {@code BORDER} constant. */
        BORDER,
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code TEXT_MUTED} constant. */
        TEXT_MUTED,
        /** The {@code ACCENT} constant. */
        ACCENT,
        /** The {@code ACCENT_STRONG} constant. */
        ACCENT_STRONG,
        /** The {@code ON_ACCENT} constant. */
        ON_ACCENT,
        /** The {@code SUCCESS} constant. */
        SUCCESS,
        /** The {@code SUCCESS_SURFACE} constant. */
        SUCCESS_SURFACE,
        /** The {@code WARNING} constant. */
        WARNING,
        /** The {@code WARNING_SURFACE} constant. */
        WARNING_SURFACE,
        /** The {@code DANGER} constant. */
        DANGER,
        /** The {@code DANGER_SURFACE} constant. */
        DANGER_SURFACE,
        /** The {@code INFO} constant. */
        INFO,
        /** The {@code INFO_SURFACE} constant. */
        INFO_SURFACE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
