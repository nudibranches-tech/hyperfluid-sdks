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
public final class StreamConnectorActionDto implements ToQueryParam {
    /** The value {@code "pause"}. */
    public static final StreamConnectorActionDto PAUSE =
            new StreamConnectorActionDto("pause", Value.PAUSE);

    /** The value {@code "resume"}. */
    public static final StreamConnectorActionDto RESUME =
            new StreamConnectorActionDto("resume", Value.RESUME);

    /** The value {@code "stop"}. */
    public static final StreamConnectorActionDto STOP =
            new StreamConnectorActionDto("stop", Value.STOP);

    /** The value {@code "restart"}. */
    public static final StreamConnectorActionDto RESTART =
            new StreamConnectorActionDto("restart", Value.RESTART);

    /** The value {@code "resnapshot"}. */
    public static final StreamConnectorActionDto RESNAPSHOT =
            new StreamConnectorActionDto("resnapshot", Value.RESNAPSHOT);

    private static final Map<String, StreamConnectorActionDto> constants =
            Map.ofEntries(
                    Map.entry("pause", PAUSE),
                    Map.entry("resume", RESUME),
                    Map.entry("stop", STOP),
                    Map.entry("restart", RESTART),
                    Map.entry("resnapshot", RESNAPSHOT));

    private final String value;
    private final Value variant;

    private StreamConnectorActionDto(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown StreamConnectorActionDto holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static StreamConnectorActionDto of(String value) {
        StreamConnectorActionDto constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new StreamConnectorActionDto(value, Value._UNKNOWN);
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
                    "unknown StreamConnectorActionDto: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof StreamConnectorActionDto
                && Objects.equals(value, ((StreamConnectorActionDto) o).value);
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
        /** The {@code PAUSE} constant. */
        PAUSE,
        /** The {@code RESUME} constant. */
        RESUME,
        /** The {@code STOP} constant. */
        STOP,
        /** The {@code RESTART} constant. */
        RESTART,
        /** The {@code RESNAPSHOT} constant. */
        RESNAPSHOT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PAUSE} constant. */
        PAUSE,
        /** The {@code RESUME} constant. */
        RESUME,
        /** The {@code STOP} constant. */
        STOP,
        /** The {@code RESTART} constant. */
        RESTART,
        /** The {@code RESNAPSHOT} constant. */
        RESNAPSHOT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
