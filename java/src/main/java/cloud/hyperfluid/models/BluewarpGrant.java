// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A capability of a Bluewarp session (Bluewarp's grant names). <code>view</code>, <code>control
 * </code> and the clipboard, file, <code>audio_out</code>, <code>audio_in</code>, <code>
 * display_resize</code> and drive grants can be given; <code>usb</code> is listed and cannot be
 * given yet.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BluewarpGrant implements ToQueryParam {
    /** The value {@code "view"}. */
    public static final BluewarpGrant VIEW = new BluewarpGrant("view", Value.VIEW);

    /** The value {@code "control"}. */
    public static final BluewarpGrant CONTROL = new BluewarpGrant("control", Value.CONTROL);

    /** The value {@code "clipboard_to_host"}. */
    public static final BluewarpGrant CLIPBOARD_TO_HOST =
            new BluewarpGrant("clipboard_to_host", Value.CLIPBOARD_TO_HOST);

    /** The value {@code "clipboard_from_host"}. */
    public static final BluewarpGrant CLIPBOARD_FROM_HOST =
            new BluewarpGrant("clipboard_from_host", Value.CLIPBOARD_FROM_HOST);

    /** The value {@code "file_to_host"}. */
    public static final BluewarpGrant FILE_TO_HOST =
            new BluewarpGrant("file_to_host", Value.FILE_TO_HOST);

    /** The value {@code "file_from_host"}. */
    public static final BluewarpGrant FILE_FROM_HOST =
            new BluewarpGrant("file_from_host", Value.FILE_FROM_HOST);

    /** The value {@code "audio_out"}. */
    public static final BluewarpGrant AUDIO_OUT = new BluewarpGrant("audio_out", Value.AUDIO_OUT);

    /** The value {@code "audio_in"}. */
    public static final BluewarpGrant AUDIO_IN = new BluewarpGrant("audio_in", Value.AUDIO_IN);

    /** The value {@code "display_resize"}. */
    public static final BluewarpGrant DISPLAY_RESIZE =
            new BluewarpGrant("display_resize", Value.DISPLAY_RESIZE);

    /** The value {@code "drive_to_host"}. */
    public static final BluewarpGrant DRIVE_TO_HOST =
            new BluewarpGrant("drive_to_host", Value.DRIVE_TO_HOST);

    /** The value {@code "drive_from_host"}. */
    public static final BluewarpGrant DRIVE_FROM_HOST =
            new BluewarpGrant("drive_from_host", Value.DRIVE_FROM_HOST);

    /** The value {@code "usb"}. */
    public static final BluewarpGrant USB = new BluewarpGrant("usb", Value.USB);

    private static final Map<String, BluewarpGrant> constants =
            Map.ofEntries(
                    Map.entry("view", VIEW),
                    Map.entry("control", CONTROL),
                    Map.entry("clipboard_to_host", CLIPBOARD_TO_HOST),
                    Map.entry("clipboard_from_host", CLIPBOARD_FROM_HOST),
                    Map.entry("file_to_host", FILE_TO_HOST),
                    Map.entry("file_from_host", FILE_FROM_HOST),
                    Map.entry("audio_out", AUDIO_OUT),
                    Map.entry("audio_in", AUDIO_IN),
                    Map.entry("display_resize", DISPLAY_RESIZE),
                    Map.entry("drive_to_host", DRIVE_TO_HOST),
                    Map.entry("drive_from_host", DRIVE_FROM_HOST),
                    Map.entry("usb", USB));

    private final String value;
    private final Value variant;

    private BluewarpGrant(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BluewarpGrant holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BluewarpGrant of(String value) {
        BluewarpGrant constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BluewarpGrant(value, Value._UNKNOWN);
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
                    "unknown BluewarpGrant: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BluewarpGrant && Objects.equals(value, ((BluewarpGrant) o).value);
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
        /** The {@code VIEW} constant. */
        VIEW,
        /** The {@code CONTROL} constant. */
        CONTROL,
        /** The {@code CLIPBOARD_TO_HOST} constant. */
        CLIPBOARD_TO_HOST,
        /** The {@code CLIPBOARD_FROM_HOST} constant. */
        CLIPBOARD_FROM_HOST,
        /** The {@code FILE_TO_HOST} constant. */
        FILE_TO_HOST,
        /** The {@code FILE_FROM_HOST} constant. */
        FILE_FROM_HOST,
        /** The {@code AUDIO_OUT} constant. */
        AUDIO_OUT,
        /** The {@code AUDIO_IN} constant. */
        AUDIO_IN,
        /** The {@code DISPLAY_RESIZE} constant. */
        DISPLAY_RESIZE,
        /** The {@code DRIVE_TO_HOST} constant. */
        DRIVE_TO_HOST,
        /** The {@code DRIVE_FROM_HOST} constant. */
        DRIVE_FROM_HOST,
        /** The {@code USB} constant. */
        USB
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code VIEW} constant. */
        VIEW,
        /** The {@code CONTROL} constant. */
        CONTROL,
        /** The {@code CLIPBOARD_TO_HOST} constant. */
        CLIPBOARD_TO_HOST,
        /** The {@code CLIPBOARD_FROM_HOST} constant. */
        CLIPBOARD_FROM_HOST,
        /** The {@code FILE_TO_HOST} constant. */
        FILE_TO_HOST,
        /** The {@code FILE_FROM_HOST} constant. */
        FILE_FROM_HOST,
        /** The {@code AUDIO_OUT} constant. */
        AUDIO_OUT,
        /** The {@code AUDIO_IN} constant. */
        AUDIO_IN,
        /** The {@code DISPLAY_RESIZE} constant. */
        DISPLAY_RESIZE,
        /** The {@code DRIVE_TO_HOST} constant. */
        DRIVE_TO_HOST,
        /** The {@code DRIVE_FROM_HOST} constant. */
        DRIVE_FROM_HOST,
        /** The {@code USB} constant. */
        USB,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
