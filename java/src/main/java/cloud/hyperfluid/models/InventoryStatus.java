// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The five states every product's own phase words fold into (<code>inventory_status</code> in the
 * database).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InventoryStatus implements ToQueryParam {
    /** The value {@code "running"}. */
    public static final InventoryStatus RUNNING = new InventoryStatus("running", Value.RUNNING);

    /** The value {@code "in_progress"}. */
    public static final InventoryStatus IN_PROGRESS =
            new InventoryStatus("in_progress", Value.IN_PROGRESS);

    /** The value {@code "failing"}. */
    public static final InventoryStatus FAILING = new InventoryStatus("failing", Value.FAILING);

    /** The value {@code "stopped"}. */
    public static final InventoryStatus STOPPED = new InventoryStatus("stopped", Value.STOPPED);

    /** The value {@code "unknown"}. */
    public static final InventoryStatus UNKNOWN = new InventoryStatus("unknown", Value.UNKNOWN);

    private static final Map<String, InventoryStatus> constants =
            Map.ofEntries(
                    Map.entry("running", RUNNING),
                    Map.entry("in_progress", IN_PROGRESS),
                    Map.entry("failing", FAILING),
                    Map.entry("stopped", STOPPED),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private InventoryStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InventoryStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InventoryStatus of(String value) {
        InventoryStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InventoryStatus(value, Value._UNKNOWN);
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
                    "unknown InventoryStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InventoryStatus && Objects.equals(value, ((InventoryStatus) o).value);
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
        /** The {@code IN_PROGRESS} constant. */
        IN_PROGRESS,
        /** The {@code FAILING} constant. */
        FAILING,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code RUNNING} constant. */
        RUNNING,
        /** The {@code IN_PROGRESS} constant. */
        IN_PROGRESS,
        /** The {@code FAILING} constant. */
        FAILING,
        /** The {@code STOPPED} constant. */
        STOPPED,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
