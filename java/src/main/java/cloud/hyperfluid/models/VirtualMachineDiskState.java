// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Where one attachment stands. Closed on the wire: the operator's status carries an open state, and
 * a state this console does not know reads as <code>Waiting</code> (not settled) rather than
 * failing the decode of the VM.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VirtualMachineDiskState implements ToQueryParam {
    /** The value {@code "Waiting"}. */
    public static final VirtualMachineDiskState WAITING =
            new VirtualMachineDiskState("Waiting", Value.WAITING);

    /** The value {@code "Refused"}. */
    public static final VirtualMachineDiskState REFUSED =
            new VirtualMachineDiskState("Refused", Value.REFUSED);

    /** The value {@code "Failed"}. */
    public static final VirtualMachineDiskState FAILED =
            new VirtualMachineDiskState("Failed", Value.FAILED);

    /** The value {@code "PendingStart"}. */
    public static final VirtualMachineDiskState PENDING_START =
            new VirtualMachineDiskState("PendingStart", Value.PENDING_START);

    /** The value {@code "Attaching"}. */
    public static final VirtualMachineDiskState ATTACHING =
            new VirtualMachineDiskState("Attaching", Value.ATTACHING);

    /** The value {@code "Attached"}. */
    public static final VirtualMachineDiskState ATTACHED =
            new VirtualMachineDiskState("Attached", Value.ATTACHED);

    /** The value {@code "PendingRestart"}. */
    public static final VirtualMachineDiskState PENDING_RESTART =
            new VirtualMachineDiskState("PendingRestart", Value.PENDING_RESTART);

    /** The value {@code "Detaching"}. */
    public static final VirtualMachineDiskState DETACHING =
            new VirtualMachineDiskState("Detaching", Value.DETACHING);

    private static final Map<String, VirtualMachineDiskState> constants =
            Map.ofEntries(
                    Map.entry("Waiting", WAITING),
                    Map.entry("Refused", REFUSED),
                    Map.entry("Failed", FAILED),
                    Map.entry("PendingStart", PENDING_START),
                    Map.entry("Attaching", ATTACHING),
                    Map.entry("Attached", ATTACHED),
                    Map.entry("PendingRestart", PENDING_RESTART),
                    Map.entry("Detaching", DETACHING));

    private final String value;
    private final Value variant;

    private VirtualMachineDiskState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VirtualMachineDiskState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VirtualMachineDiskState of(String value) {
        VirtualMachineDiskState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VirtualMachineDiskState(value, Value._UNKNOWN);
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
                    "unknown VirtualMachineDiskState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VirtualMachineDiskState
                && Objects.equals(value, ((VirtualMachineDiskState) o).value);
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
        /** The {@code WAITING} constant. */
        WAITING,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code PENDING_START} constant. */
        PENDING_START,
        /** The {@code ATTACHING} constant. */
        ATTACHING,
        /** The {@code ATTACHED} constant. */
        ATTACHED,
        /** The {@code PENDING_RESTART} constant. */
        PENDING_RESTART,
        /** The {@code DETACHING} constant. */
        DETACHING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code WAITING} constant. */
        WAITING,
        /** The {@code REFUSED} constant. */
        REFUSED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code PENDING_START} constant. */
        PENDING_START,
        /** The {@code ATTACHING} constant. */
        ATTACHING,
        /** The {@code ATTACHED} constant. */
        ATTACHED,
        /** The {@code PENDING_RESTART} constant. */
        PENDING_RESTART,
        /** The {@code DETACHING} constant. */
        DETACHING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
