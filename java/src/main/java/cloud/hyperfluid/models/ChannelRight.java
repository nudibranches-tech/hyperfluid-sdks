// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A right an organization may allow: a grant name of Bluewarp's token. Every right is signable
 * today.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ChannelRight implements ToQueryParam {
    /** The value {@code "clipboard_to_host"}. */
    public static final ChannelRight CLIPBOARD_TO_HOST =
            new ChannelRight("clipboard_to_host", Value.CLIPBOARD_TO_HOST);

    /** The value {@code "clipboard_from_host"}. */
    public static final ChannelRight CLIPBOARD_FROM_HOST =
            new ChannelRight("clipboard_from_host", Value.CLIPBOARD_FROM_HOST);

    /** The value {@code "file_to_host"}. */
    public static final ChannelRight FILE_TO_HOST =
            new ChannelRight("file_to_host", Value.FILE_TO_HOST);

    /** The value {@code "file_from_host"}. */
    public static final ChannelRight FILE_FROM_HOST =
            new ChannelRight("file_from_host", Value.FILE_FROM_HOST);

    /** The value {@code "audio_out"}. */
    public static final ChannelRight AUDIO_OUT = new ChannelRight("audio_out", Value.AUDIO_OUT);

    /** The value {@code "audio_in"}. */
    public static final ChannelRight AUDIO_IN = new ChannelRight("audio_in", Value.AUDIO_IN);

    /** The value {@code "display_resize"}. */
    public static final ChannelRight DISPLAY_RESIZE =
            new ChannelRight("display_resize", Value.DISPLAY_RESIZE);

    /** The value {@code "drive_to_host"}. */
    public static final ChannelRight DRIVE_TO_HOST =
            new ChannelRight("drive_to_host", Value.DRIVE_TO_HOST);

    /** The value {@code "drive_from_host"}. */
    public static final ChannelRight DRIVE_FROM_HOST =
            new ChannelRight("drive_from_host", Value.DRIVE_FROM_HOST);

    private static final Map<String, ChannelRight> constants =
            Map.ofEntries(
                    Map.entry("clipboard_to_host", CLIPBOARD_TO_HOST),
                    Map.entry("clipboard_from_host", CLIPBOARD_FROM_HOST),
                    Map.entry("file_to_host", FILE_TO_HOST),
                    Map.entry("file_from_host", FILE_FROM_HOST),
                    Map.entry("audio_out", AUDIO_OUT),
                    Map.entry("audio_in", AUDIO_IN),
                    Map.entry("display_resize", DISPLAY_RESIZE),
                    Map.entry("drive_to_host", DRIVE_TO_HOST),
                    Map.entry("drive_from_host", DRIVE_FROM_HOST));

    private final String value;
    private final Value variant;

    private ChannelRight(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ChannelRight holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ChannelRight of(String value) {
        ChannelRight constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ChannelRight(value, Value._UNKNOWN);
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
                    "unknown ChannelRight: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ChannelRight && Objects.equals(value, ((ChannelRight) o).value);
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
        DRIVE_FROM_HOST
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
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
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
