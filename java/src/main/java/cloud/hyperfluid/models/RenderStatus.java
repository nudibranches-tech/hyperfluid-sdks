// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * How one screen-state at one width came out.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RenderStatus implements ToQueryParam {
    /** The value {@code "captured"}. */
    public static final RenderStatus CAPTURED = new RenderStatus("captured", Value.CAPTURED);

    /** The value {@code "not_captured"}. */
    public static final RenderStatus NOT_CAPTURED =
            new RenderStatus("not_captured", Value.NOT_CAPTURED);

    /** The value {@code "not_applicable"}. */
    public static final RenderStatus NOT_APPLICABLE =
            new RenderStatus("not_applicable", Value.NOT_APPLICABLE);

    /** The value {@code "failed"}. */
    public static final RenderStatus FAILED = new RenderStatus("failed", Value.FAILED);

    private static final Map<String, RenderStatus> constants =
            Map.ofEntries(
                    Map.entry("captured", CAPTURED),
                    Map.entry("not_captured", NOT_CAPTURED),
                    Map.entry("not_applicable", NOT_APPLICABLE),
                    Map.entry("failed", FAILED));

    private final String value;
    private final Value variant;

    private RenderStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RenderStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RenderStatus of(String value) {
        RenderStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RenderStatus(value, Value._UNKNOWN);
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
                    "unknown RenderStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RenderStatus && Objects.equals(value, ((RenderStatus) o).value);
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
        /** The {@code CAPTURED} constant. */
        CAPTURED,
        /** The {@code NOT_CAPTURED} constant. */
        NOT_CAPTURED,
        /** The {@code NOT_APPLICABLE} constant. */
        NOT_APPLICABLE,
        /** The {@code FAILED} constant. */
        FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CAPTURED} constant. */
        CAPTURED,
        /** The {@code NOT_CAPTURED} constant. */
        NOT_CAPTURED,
        /** The {@code NOT_APPLICABLE} constant. */
        NOT_APPLICABLE,
        /** The {@code FAILED} constant. */
        FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
