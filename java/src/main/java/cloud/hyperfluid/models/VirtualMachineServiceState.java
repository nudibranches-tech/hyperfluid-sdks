// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Whether a virtual machine's address is published and enforced.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VirtualMachineServiceState implements ToQueryParam {
    /** The value {@code "NotRequired"}. */
    public static final VirtualMachineServiceState NOT_REQUIRED =
            new VirtualMachineServiceState("NotRequired", Value.NOT_REQUIRED);

    /** The value {@code "Pending"}. */
    public static final VirtualMachineServiceState PENDING =
            new VirtualMachineServiceState("Pending", Value.PENDING);

    /** The value {@code "Ready"}. */
    public static final VirtualMachineServiceState READY =
            new VirtualMachineServiceState("Ready", Value.READY);

    /** The value {@code "NameConflict"}. */
    public static final VirtualMachineServiceState NAME_CONFLICT =
            new VirtualMachineServiceState("NameConflict", Value.NAME_CONFLICT);

    /** The value {@code "InvalidName"}. */
    public static final VirtualMachineServiceState INVALID_NAME =
            new VirtualMachineServiceState("InvalidName", Value.INVALID_NAME);

    /** The value {@code "ApplyFailed"}. */
    public static final VirtualMachineServiceState APPLY_FAILED =
            new VirtualMachineServiceState("ApplyFailed", Value.APPLY_FAILED);

    private static final Map<String, VirtualMachineServiceState> constants =
            Map.ofEntries(
                    Map.entry("NotRequired", NOT_REQUIRED),
                    Map.entry("Pending", PENDING),
                    Map.entry("Ready", READY),
                    Map.entry("NameConflict", NAME_CONFLICT),
                    Map.entry("InvalidName", INVALID_NAME),
                    Map.entry("ApplyFailed", APPLY_FAILED));

    private final String value;
    private final Value variant;

    private VirtualMachineServiceState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VirtualMachineServiceState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VirtualMachineServiceState of(String value) {
        VirtualMachineServiceState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VirtualMachineServiceState(value, Value._UNKNOWN);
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
                    "unknown VirtualMachineServiceState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VirtualMachineServiceState
                && Objects.equals(value, ((VirtualMachineServiceState) o).value);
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
        /** The {@code NOT_REQUIRED} constant. */
        NOT_REQUIRED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code NAME_CONFLICT} constant. */
        NAME_CONFLICT,
        /** The {@code INVALID_NAME} constant. */
        INVALID_NAME,
        /** The {@code APPLY_FAILED} constant. */
        APPLY_FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_REQUIRED} constant. */
        NOT_REQUIRED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code NAME_CONFLICT} constant. */
        NAME_CONFLICT,
        /** The {@code INVALID_NAME} constant. */
        INVALID_NAME,
        /** The {@code APPLY_FAILED} constant. */
        APPLY_FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
