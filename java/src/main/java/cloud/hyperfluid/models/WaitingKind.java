// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why no runner took a Build's image job yet, read from the forge's runners (<code>ForgejoRunner
 * </code>).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class WaitingKind implements ToQueryParam {
    /** The value {@code "no_runner"}. */
    public static final WaitingKind NO_RUNNER = new WaitingKind("no_runner", Value.NO_RUNNER);

    /** The value {@code "runner_unschedulable"}. */
    public static final WaitingKind RUNNER_UNSCHEDULABLE =
            new WaitingKind("runner_unschedulable", Value.RUNNER_UNSCHEDULABLE);

    /** The value {@code "runner_offline"}. */
    public static final WaitingKind RUNNER_OFFLINE =
            new WaitingKind("runner_offline", Value.RUNNER_OFFLINE);

    /** The value {@code "queued"}. */
    public static final WaitingKind QUEUED = new WaitingKind("queued", Value.QUEUED);

    /** The value {@code "unknown"}. */
    public static final WaitingKind UNKNOWN = new WaitingKind("unknown", Value.UNKNOWN);

    private static final Map<String, WaitingKind> constants =
            Map.ofEntries(
                    Map.entry("no_runner", NO_RUNNER),
                    Map.entry("runner_unschedulable", RUNNER_UNSCHEDULABLE),
                    Map.entry("runner_offline", RUNNER_OFFLINE),
                    Map.entry("queued", QUEUED),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private WaitingKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown WaitingKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static WaitingKind of(String value) {
        WaitingKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new WaitingKind(value, Value._UNKNOWN);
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
                    "unknown WaitingKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof WaitingKind && Objects.equals(value, ((WaitingKind) o).value);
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
        /** The {@code NO_RUNNER} constant. */
        NO_RUNNER,
        /** The {@code RUNNER_UNSCHEDULABLE} constant. */
        RUNNER_UNSCHEDULABLE,
        /** The {@code RUNNER_OFFLINE} constant. */
        RUNNER_OFFLINE,
        /** The {@code QUEUED} constant. */
        QUEUED,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NO_RUNNER} constant. */
        NO_RUNNER,
        /** The {@code RUNNER_UNSCHEDULABLE} constant. */
        RUNNER_UNSCHEDULABLE,
        /** The {@code RUNNER_OFFLINE} constant. */
        RUNNER_OFFLINE,
        /** The {@code QUEUED} constant. */
        QUEUED,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
