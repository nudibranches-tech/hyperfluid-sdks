// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Phase of the ModelServing lifecycle.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ModelServingPhase implements ToQueryParam {
    /** The value {@code "Pending"}. */
    public static final ModelServingPhase PENDING = new ModelServingPhase("Pending", Value.PENDING);

    /** The value {@code "Provisioning"}. */
    public static final ModelServingPhase PROVISIONING =
            new ModelServingPhase("Provisioning", Value.PROVISIONING);

    /** The value {@code "Ready"}. */
    public static final ModelServingPhase READY = new ModelServingPhase("Ready", Value.READY);

    /** The value {@code "Failed"}. */
    public static final ModelServingPhase FAILED = new ModelServingPhase("Failed", Value.FAILED);

    /** The value {@code "Terminating"}. */
    public static final ModelServingPhase TERMINATING =
            new ModelServingPhase("Terminating", Value.TERMINATING);

    /** The value {@code "Disabled"}. */
    public static final ModelServingPhase DISABLED =
            new ModelServingPhase("Disabled", Value.DISABLED);

    private static final Map<String, ModelServingPhase> constants =
            Map.ofEntries(
                    Map.entry("Pending", PENDING),
                    Map.entry("Provisioning", PROVISIONING),
                    Map.entry("Ready", READY),
                    Map.entry("Failed", FAILED),
                    Map.entry("Terminating", TERMINATING),
                    Map.entry("Disabled", DISABLED));

    private final String value;
    private final Value variant;

    private ModelServingPhase(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ModelServingPhase holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ModelServingPhase of(String value) {
        ModelServingPhase constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ModelServingPhase(value, Value._UNKNOWN);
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
                    "unknown ModelServingPhase: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ModelServingPhase
                && Objects.equals(value, ((ModelServingPhase) o).value);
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
        /** The {@code READY} constant. */
        READY,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code TERMINATING} constant. */
        TERMINATING,
        /** The {@code DISABLED} constant. */
        DISABLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code PROVISIONING} constant. */
        PROVISIONING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code TERMINATING} constant. */
        TERMINATING,
        /** The {@code DISABLED} constant. */
        DISABLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
