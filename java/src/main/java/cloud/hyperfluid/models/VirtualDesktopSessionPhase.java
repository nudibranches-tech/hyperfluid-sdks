// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which step of a virtual desktop session a [<code>VirtualDesktopSessionLog</code>] records.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VirtualDesktopSessionPhase implements ToQueryParam {
    /** The value {@code "authorized"}. */
    public static final VirtualDesktopSessionPhase AUTHORIZED =
            new VirtualDesktopSessionPhase("authorized", Value.AUTHORIZED);

    /** The value {@code "started"}. */
    public static final VirtualDesktopSessionPhase STARTED =
            new VirtualDesktopSessionPhase("started", Value.STARTED);

    /** The value {@code "ended"}. */
    public static final VirtualDesktopSessionPhase ENDED =
            new VirtualDesktopSessionPhase("ended", Value.ENDED);

    /** The value {@code "break_glass"}. */
    public static final VirtualDesktopSessionPhase BREAK_GLASS =
            new VirtualDesktopSessionPhase("break_glass", Value.BREAK_GLASS);

    private static final Map<String, VirtualDesktopSessionPhase> constants =
            Map.ofEntries(
                    Map.entry("authorized", AUTHORIZED),
                    Map.entry("started", STARTED),
                    Map.entry("ended", ENDED),
                    Map.entry("break_glass", BREAK_GLASS));

    private final String value;
    private final Value variant;

    private VirtualDesktopSessionPhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VirtualDesktopSessionPhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VirtualDesktopSessionPhase of(String value) {
        VirtualDesktopSessionPhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VirtualDesktopSessionPhase(value, Value._UNKNOWN);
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
                    "unknown VirtualDesktopSessionPhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VirtualDesktopSessionPhase
                && Objects.equals(value, ((VirtualDesktopSessionPhase) o).value);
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
        /** The {@code AUTHORIZED} constant. */
        AUTHORIZED,
        /** The {@code STARTED} constant. */
        STARTED,
        /** The {@code ENDED} constant. */
        ENDED,
        /** The {@code BREAK_GLASS} constant. */
        BREAK_GLASS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AUTHORIZED} constant. */
        AUTHORIZED,
        /** The {@code STARTED} constant. */
        STARTED,
        /** The {@code ENDED} constant. */
        ENDED,
        /** The {@code BREAK_GLASS} constant. */
        BREAK_GLASS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
