// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What the operator last reported of an <code>HfVolume</code>'s phase, as the console serves it: a
 * closed list, so the generated TypeScript type is an exhaustive union. The operator's open phase
 * enum folds a phase this build does not know into <code>Pending</code> before it reaches the wire.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class HfVolumePhase implements ToQueryParam {
    /** The value {@code "Pending"}. */
    public static final HfVolumePhase PENDING = new HfVolumePhase("Pending", Value.PENDING);

    /** The value {@code "Provisioning"}. */
    public static final HfVolumePhase PROVISIONING =
            new HfVolumePhase("Provisioning", Value.PROVISIONING);

    /** The value {@code "Available"}. */
    public static final HfVolumePhase AVAILABLE = new HfVolumePhase("Available", Value.AVAILABLE);

    /** The value {@code "Attached"}. */
    public static final HfVolumePhase ATTACHED = new HfVolumePhase("Attached", Value.ATTACHED);

    /** The value {@code "Lost"}. */
    public static final HfVolumePhase LOST = new HfVolumePhase("Lost", Value.LOST);

    /** The value {@code "Failed"}. */
    public static final HfVolumePhase FAILED = new HfVolumePhase("Failed", Value.FAILED);

    /** The value {@code "Deleting"}. */
    public static final HfVolumePhase DELETING = new HfVolumePhase("Deleting", Value.DELETING);

    private static final Map<String, HfVolumePhase> constants =
            Map.ofEntries(
                    Map.entry("Pending", PENDING),
                    Map.entry("Provisioning", PROVISIONING),
                    Map.entry("Available", AVAILABLE),
                    Map.entry("Attached", ATTACHED),
                    Map.entry("Lost", LOST),
                    Map.entry("Failed", FAILED),
                    Map.entry("Deleting", DELETING));

    private final String value;
    private final Value variant;

    private HfVolumePhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown HfVolumePhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static HfVolumePhase of(String value) {
        HfVolumePhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new HfVolumePhase(value, Value._UNKNOWN);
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
                    "unknown HfVolumePhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof HfVolumePhase && Objects.equals(value, ((HfVolumePhase) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code PROVISIONING} constant. */
        PROVISIONING,
        /** The {@code AVAILABLE} constant. */
        AVAILABLE,
        /** The {@code ATTACHED} constant. */
        ATTACHED,
        /** The {@code LOST} constant. */
        LOST,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code DELETING} constant. */
        DELETING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code PROVISIONING} constant. */
        PROVISIONING,
        /** The {@code AVAILABLE} constant. */
        AVAILABLE,
        /** The {@code ATTACHED} constant. */
        ATTACHED,
        /** The {@code LOST} constant. */
        LOST,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code DELETING} constant. */
        DELETING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
