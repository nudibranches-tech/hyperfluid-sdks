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
public final class PreviewState implements ToQueryParam {
    /** The value {@code "deploying"}. */
    public static final PreviewState DEPLOYING = new PreviewState("deploying", Value.DEPLOYING);

    /** The value {@code "ready"}. */
    public static final PreviewState READY = new PreviewState("ready", Value.READY);

    /** The value {@code "failed"}. */
    public static final PreviewState FAILED = new PreviewState("failed", Value.FAILED);

    /** The value {@code "stopped"}. */
    public static final PreviewState STOPPED = new PreviewState("stopped", Value.STOPPED);

    /** The value {@code "removed"}. */
    public static final PreviewState REMOVED = new PreviewState("removed", Value.REMOVED);

    private static final Map<String, PreviewState> constants =
            Map.ofEntries(
                    Map.entry("deploying", DEPLOYING),
                    Map.entry("ready", READY),
                    Map.entry("failed", FAILED),
                    Map.entry("stopped", STOPPED),
                    Map.entry("removed", REMOVED));

    private final String value;
    private final Value variant;

    private PreviewState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PreviewState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PreviewState of(String value) {
        PreviewState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PreviewState(value, Value._UNKNOWN);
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
                    "unknown PreviewState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PreviewState && Objects.equals(value, ((PreviewState) o).value);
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
        /** The {@code DEPLOYING} constant. */
        DEPLOYING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code REMOVED} constant. */
        REMOVED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DEPLOYING} constant. */
        DEPLOYING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code REMOVED} constant. */
        REMOVED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
