// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where a Preview stands for the person looking at it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PreviewPower implements ToQueryParam {
    /** The value {@code "starting"}. */
    public static final PreviewPower STARTING = new PreviewPower("starting", Value.STARTING);

    /** The value {@code "running"}. */
    public static final PreviewPower RUNNING = new PreviewPower("running", Value.RUNNING);

    /** The value {@code "degraded"}. */
    public static final PreviewPower DEGRADED = new PreviewPower("degraded", Value.DEGRADED);

    /** The value {@code "asleep"}. */
    public static final PreviewPower ASLEEP = new PreviewPower("asleep", Value.ASLEEP);

    /** The value {@code "stopped"}. */
    public static final PreviewPower STOPPED = new PreviewPower("stopped", Value.STOPPED);

    /** The value {@code "failed"}. */
    public static final PreviewPower FAILED = new PreviewPower("failed", Value.FAILED);

    /** The value {@code "removed"}. */
    public static final PreviewPower REMOVED = new PreviewPower("removed", Value.REMOVED);

    /** The value {@code "unknown"}. */
    public static final PreviewPower UNKNOWN = new PreviewPower("unknown", Value.UNKNOWN);

    private static final Map<String, PreviewPower> constants =
            Map.ofEntries(
                    Map.entry("starting", STARTING),
                    Map.entry("running", RUNNING),
                    Map.entry("degraded", DEGRADED),
                    Map.entry("asleep", ASLEEP),
                    Map.entry("stopped", STOPPED),
                    Map.entry("failed", FAILED),
                    Map.entry("removed", REMOVED),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private PreviewPower(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PreviewPower holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PreviewPower of(String value) {
        PreviewPower constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PreviewPower(value, Value._UNKNOWN);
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
                    "unknown PreviewPower: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PreviewPower && Objects.equals(value, ((PreviewPower) o).value);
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
        /** The {@code STARTING} constant. */
        STARTING,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code DEGRADED} constant. */
        DEGRADED,
        /** The {@code ASLEEP} constant. */
        ASLEEP,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code REMOVED} constant. */
        REMOVED,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code STARTING} constant. */
        STARTING,
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code DEGRADED} constant. */
        DEGRADED,
        /** The {@code ASLEEP} constant. */
        ASLEEP,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code REMOVED} constant. */
        REMOVED,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
