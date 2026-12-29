// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * A family of session channels, by the name the host and the platform use (<code>
 * status.read.channels</code>, <code>status.desktop.bluewarp.channels</code>).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ChannelFamily implements ToQueryParam {
    /** The value {@code "clipboard"}. */
    public static final ChannelFamily CLIPBOARD = new ChannelFamily("clipboard", Value.CLIPBOARD);

    /** The value {@code "file"}. */
    public static final ChannelFamily FILE = new ChannelFamily("file", Value.FILE);

    /** The value {@code "audio"}. */
    public static final ChannelFamily AUDIO = new ChannelFamily("audio", Value.AUDIO);

    /** The value {@code "microphone"}. */
    public static final ChannelFamily MICROPHONE =
            new ChannelFamily("microphone", Value.MICROPHONE);

    /** The value {@code "display"}. */
    public static final ChannelFamily DISPLAY = new ChannelFamily("display", Value.DISPLAY);

    /** The value {@code "drive"}. */
    public static final ChannelFamily DRIVE = new ChannelFamily("drive", Value.DRIVE);

    private static final Map<String, ChannelFamily> constants =
            Map.ofEntries(
                    Map.entry("clipboard", CLIPBOARD),
                    Map.entry("file", FILE),
                    Map.entry("audio", AUDIO),
                    Map.entry("microphone", MICROPHONE),
                    Map.entry("display", DISPLAY),
                    Map.entry("drive", DRIVE));

    private final String value;
    private final Value variant;

    private ChannelFamily(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ChannelFamily holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ChannelFamily of(String value) {
        ChannelFamily constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ChannelFamily(value, Value._UNKNOWN);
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
                    "unknown ChannelFamily: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ChannelFamily && Objects.equals(value, ((ChannelFamily) o).value);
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
        /** The {@code CLIPBOARD} constant. */
        CLIPBOARD,
        /** The {@code FILE} constant. */
        FILE,
        /** The {@code AUDIO} constant. */
        AUDIO,
        /** The {@code MICROPHONE} constant. */
        MICROPHONE,
        /** The {@code DISPLAY} constant. */
        DISPLAY,
        /** The {@code DRIVE} constant. */
        DRIVE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CLIPBOARD} constant. */
        CLIPBOARD,
        /** The {@code FILE} constant. */
        FILE,
        /** The {@code AUDIO} constant. */
        AUDIO,
        /** The {@code MICROPHONE} constant. */
        MICROPHONE,
        /** The {@code DISPLAY} constant. */
        DISPLAY,
        /** The {@code DRIVE} constant. */
        DRIVE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
