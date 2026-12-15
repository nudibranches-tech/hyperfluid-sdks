// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The owner's desktop session unit in the guest.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class BluewarpSessionState implements ToQueryParam {
    /** The value {@code "running"}. */
    public static final BluewarpSessionState RUNNING =
            new BluewarpSessionState("running", Value.RUNNING);

    /** The value {@code "starting"}. */
    public static final BluewarpSessionState STARTING =
            new BluewarpSessionState("starting", Value.STARTING);

    /** The value {@code "failed"}. */
    public static final BluewarpSessionState FAILED =
            new BluewarpSessionState("failed", Value.FAILED);

    private static final Map<String, BluewarpSessionState> constants =
            Map.ofEntries(
                    Map.entry("running", RUNNING),
                    Map.entry("starting", STARTING),
                    Map.entry("failed", FAILED));

    private final String value;
    private final Value variant;

    private BluewarpSessionState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown BluewarpSessionState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static BluewarpSessionState of(String value) {
        BluewarpSessionState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new BluewarpSessionState(value, Value._UNKNOWN);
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
                    "unknown BluewarpSessionState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof BluewarpSessionState
                && Objects.equals(value, ((BluewarpSessionState) o).value);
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
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code STARTING} constant. */
        STARTING,
        /** The {@code FAILED} constant. */
        FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code STARTING} constant. */
        STARTING,
        /** The {@code FAILED} constant. */
        FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
