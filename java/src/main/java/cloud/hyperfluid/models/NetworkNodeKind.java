// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class NetworkNodeKind implements ToQueryParam {
    /** The value {@code "resource"}. */
    public static final NetworkNodeKind RESOURCE = new NetworkNodeKind("resource", Value.RESOURCE);

    /** The value {@code "external"}. */
    public static final NetworkNodeKind EXTERNAL = new NetworkNodeKind("external", Value.EXTERNAL);

    /** The value {@code "gateway"}. */
    public static final NetworkNodeKind GATEWAY = new NetworkNodeKind("gateway", Value.GATEWAY);

    /** The value {@code "platform"}. */
    public static final NetworkNodeKind PLATFORM = new NetworkNodeKind("platform", Value.PLATFORM);

    /** The value {@code "restricted"}. */
    public static final NetworkNodeKind RESTRICTED =
            new NetworkNodeKind("restricted", Value.RESTRICTED);

    private static final Map<String, NetworkNodeKind> constants =
            Map.ofEntries(
                    Map.entry("resource", RESOURCE),
                    Map.entry("external", EXTERNAL),
                    Map.entry("gateway", GATEWAY),
                    Map.entry("platform", PLATFORM),
                    Map.entry("restricted", RESTRICTED));

    private final String value;
    private final Value variant;

    private NetworkNodeKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown NetworkNodeKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static NetworkNodeKind of(String value) {
        NetworkNodeKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new NetworkNodeKind(value, Value._UNKNOWN);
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
                    "unknown NetworkNodeKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof NetworkNodeKind && Objects.equals(value, ((NetworkNodeKind) o).value);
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
        /** The {@code RESOURCE} constant. */
        RESOURCE,
        /** The {@code EXTERNAL} constant. */
        EXTERNAL,
        /** The {@code GATEWAY} constant. */
        GATEWAY,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code RESTRICTED} constant. */
        RESTRICTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code RESOURCE} constant. */
        RESOURCE,
        /** The {@code EXTERNAL} constant. */
        EXTERNAL,
        /** The {@code GATEWAY} constant. */
        GATEWAY,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code RESTRICTED} constant. */
        RESTRICTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
