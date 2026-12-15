// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The host's video encoder.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BluewarpCodecState implements ToQueryParam {
    /** The value {@code "available"}. */
    public static final BluewarpCodecState AVAILABLE =
            new BluewarpCodecState("available", Value.AVAILABLE);

    /** The value {@code "unavailable"}. */
    public static final BluewarpCodecState UNAVAILABLE =
            new BluewarpCodecState("unavailable", Value.UNAVAILABLE);

    /** The value {@code "loading"}. */
    public static final BluewarpCodecState LOADING =
            new BluewarpCodecState("loading", Value.LOADING);

    private static final Map<String, BluewarpCodecState> constants =
            Map.ofEntries(
                    Map.entry("available", AVAILABLE),
                    Map.entry("unavailable", UNAVAILABLE),
                    Map.entry("loading", LOADING));

    private final String value;
    private final Value variant;

    private BluewarpCodecState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BluewarpCodecState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BluewarpCodecState of(String value) {
        BluewarpCodecState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BluewarpCodecState(value, Value._UNKNOWN);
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
                    "unknown BluewarpCodecState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BluewarpCodecState
                && Objects.equals(value, ((BluewarpCodecState) o).value);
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
        /** The {@code AVAILABLE} constant. */
        AVAILABLE,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE,
        /** The {@code LOADING} constant. */
        LOADING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AVAILABLE} constant. */
        AVAILABLE,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE,
        /** The {@code LOADING} constant. */
        LOADING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
