// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Who wrote a [<code>PlatformUplinkEventLog</code>].
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PlatformUplinkActorKind implements ToQueryParam {
    /** The value {@code "platform_admin"}. */
    public static final PlatformUplinkActorKind PLATFORM_ADMIN =
            new PlatformUplinkActorKind("platform_admin", Value.PLATFORM_ADMIN);

    /** The value {@code "uplink"}. */
    public static final PlatformUplinkActorKind UPLINK =
            new PlatformUplinkActorKind("uplink", Value.UPLINK);

    /** The value {@code "console"}. */
    public static final PlatformUplinkActorKind CONSOLE =
            new PlatformUplinkActorKind("console", Value.CONSOLE);

    private static final Map<String, PlatformUplinkActorKind> constants =
            Map.ofEntries(
                    Map.entry("platform_admin", PLATFORM_ADMIN),
                    Map.entry("uplink", UPLINK),
                    Map.entry("console", CONSOLE));

    private final String value;
    private final Value variant;

    private PlatformUplinkActorKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PlatformUplinkActorKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PlatformUplinkActorKind of(String value) {
        PlatformUplinkActorKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PlatformUplinkActorKind(value, Value._UNKNOWN);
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
                    "unknown PlatformUplinkActorKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PlatformUplinkActorKind
                && Objects.equals(value, ((PlatformUplinkActorKind) o).value);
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
        /** The {@code PLATFORM_ADMIN} constant. */
        PLATFORM_ADMIN,
        /** The {@code UPLINK} constant. */
        UPLINK,
        /** The {@code CONSOLE} constant. */
        CONSOLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PLATFORM_ADMIN} constant. */
        PLATFORM_ADMIN,
        /** The {@code UPLINK} constant. */
        UPLINK,
        /** The {@code CONSOLE} constant. */
        CONSOLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
