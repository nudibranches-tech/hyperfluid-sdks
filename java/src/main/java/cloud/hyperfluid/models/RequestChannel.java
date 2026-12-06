// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How a request reached the API (ADR-0077 cycle 2, B10).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RequestChannel implements ToQueryParam {
    /** The value {@code "console"}. */
    public static final RequestChannel CONSOLE = new RequestChannel("console", Value.CONSOLE);

    /** The value {@code "cli"}. */
    public static final RequestChannel CLI = new RequestChannel("cli", Value.CLI);

    /** The value {@code "link"}. */
    public static final RequestChannel LINK = new RequestChannel("link", Value.LINK);

    private static final Map<String, RequestChannel> constants =
            Map.ofEntries(
                    Map.entry("console", CONSOLE), Map.entry("cli", CLI), Map.entry("link", LINK));

    private final String value;
    private final Value variant;

    private RequestChannel(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RequestChannel holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RequestChannel of(String value) {
        RequestChannel constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RequestChannel(value, Value._UNKNOWN);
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
                    "unknown RequestChannel: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RequestChannel && Objects.equals(value, ((RequestChannel) o).value);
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
        /** The {@code CONSOLE} constant. */
        CONSOLE,
        /** The {@code CLI} constant. */
        CLI,
        /** The {@code LINK} constant. */
        LINK
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONSOLE} constant. */
        CONSOLE,
        /** The {@code CLI} constant. */
        CLI,
        /** The {@code LINK} constant. */
        LINK,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
