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
public final class FlinkDeploymentAction implements ToQueryParam {
    /** The value {@code "suspend"}. */
    public static final FlinkDeploymentAction SUSPEND =
            new FlinkDeploymentAction("suspend", Value.SUSPEND);

    /** The value {@code "resume"}. */
    public static final FlinkDeploymentAction RESUME =
            new FlinkDeploymentAction("resume", Value.RESUME);

    /** The value {@code "restart"}. */
    public static final FlinkDeploymentAction RESTART =
            new FlinkDeploymentAction("restart", Value.RESTART);

    /** The value {@code "upgrade_version"}. */
    public static final FlinkDeploymentAction UPGRADE_VERSION =
            new FlinkDeploymentAction("upgrade_version", Value.UPGRADE_VERSION);

    private static final Map<String, FlinkDeploymentAction> constants =
            Map.ofEntries(
                    Map.entry("suspend", SUSPEND),
                    Map.entry("resume", RESUME),
                    Map.entry("restart", RESTART),
                    Map.entry("upgrade_version", UPGRADE_VERSION));

    private final String value;
    private final Value variant;

    private FlinkDeploymentAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown FlinkDeploymentAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FlinkDeploymentAction of(String value) {
        FlinkDeploymentAction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new FlinkDeploymentAction(value, Value._UNKNOWN);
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
                    "unknown FlinkDeploymentAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FlinkDeploymentAction
                && Objects.equals(value, ((FlinkDeploymentAction) o).value);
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
        /** The {@code SUSPEND} constant. */
        SUSPEND,
        /** The {@code RESUME} constant. */
        RESUME,
        /** The {@code RESTART} constant. */
        RESTART,
        /** The {@code UPGRADE_VERSION} constant. */
        UPGRADE_VERSION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SUSPEND} constant. */
        SUSPEND,
        /** The {@code RESUME} constant. */
        RESUME,
        /** The {@code RESTART} constant. */
        RESTART,
        /** The {@code UPGRADE_VERSION} constant. */
        UPGRADE_VERSION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
